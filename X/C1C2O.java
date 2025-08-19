package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.guard.GuardWrap;
import com.tt.miniapp.guard.GuardWrapBuilder;

/* renamed from: X.1C2O, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C2O {
    public final GuardWrap LIZ;

    public C1C2O(C1C2P c1c2p, ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        try {
            this.LIZ = new GuardWrapBuilder(apiInvokeInfo.getJsonParams().toJson()).data();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.cp.apt.api.min15.ha.abs93", "<i", "java/lang/Exception", ProfileManager.VERSION);
            c1c2p.handleInnerException(e);
        }
    }
}
