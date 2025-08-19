package X;

import Y.AContinuationS59S0110000_19;
import android.content.Context;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.account.TTAccountInit;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* renamed from: X.0VSa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C802170VSa extends AbstractC802420VSz {
    public final TransmitHandler d;

    @Override // X.AbstractC802420VSz
    public final void LIZ(InterfaceC802200VSd interfaceC802200VSd) {
        super.LIZ(interfaceC802200VSd);
        LIZJ();
        LJ(true);
    }

    @Override // X.AbstractC802420VSz
    public final void LIZLLL(InterfaceC802200VSd interfaceC802200VSd) {
        super.LIZLLL(interfaceC802200VSd);
        LIZJ();
        LJ(false);
    }

    public C802170VSa(Context context) {
        super(context);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AwemeToutiaoContentSync_<init>_mMainHandler");
        this.d = transmitHandler;
    }

    public final void LJ(final boolean z) {
        User userLIZJ = C800460VLl.LIZJ();
        if (userLIZJ != null) {
            userLIZJ.setIsSyncToutiao(z ? 1 : 0);
            C800460VLl.LIZ().updateCurUser(userLIZJ, "toutiao_sync_switch");
        }
        C0VMS.LJ(z ? 1 : 0);
        Task.callInBackground(new Callable() { // from class: X.0VSE
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String str;
                boolean z2 = z;
                C1440650nU4 c1440650nU4 = new C1440650nU4(C0VT7.LIZ("/aweme/v1/user/set/settings/"));
                HashMap map = new HashMap();
                if (z2) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                map.put("value", str);
                map.put("field", "sync_to_toutiao");
                try {
                    return TTAccountInit.getConfig().LIZ().LJ(c1440650nU4.LJ(), 0, new ArrayList(), map).LIZJ;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.n.ies1.ne.use83", "lam14usset25", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
                    return "";
                }
            }
        }).continueWith(new AContinuationS59S0110000_19(z, new C802180VSb(this), 1));
    }
}
