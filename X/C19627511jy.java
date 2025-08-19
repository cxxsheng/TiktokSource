package X;

import android.content.Context;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.betadownload.NewBetaDownloadCommonEffect;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sve_core.Store;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS564S0200000_39;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11jy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19627511jy extends NewBetaDownloadCommonEffect implements C12BW {
    public final /* synthetic */ C0X5B f;

    @Override // X.C12BW
    public final void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.f.autoDispose(disposable);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19627511jy(Store store) {
        super(store);
        Intrinsics.checkNotNullParameter(store, "store");
        this.f = new C0X5B();
    }

    @Override // X.InterfaceC19675411rh
    public final void LIZ(InterfaceC19618211iT action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof C19627711k0) {
            try {
                C19627711k0 c19627711k0 = (C19627711k0) action;
                LJ(c19627711k0.LIZ, new ALambdaS564S0200000_39(this, c19627711k0, 18));
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.com3.con31.betadownload.NewBetaDownloadEffect", "rec1act", "java/lang/Exception", ProfileManager.VERSION);
                GameCPLogger.LIZIZ("NewBetaDownloadEffect", e.toString());
                return;
            }
        }
        if (action instanceof C19627611jz) {
            try {
                C19627611jz c19627611jz = (C19627611jz) action;
                LJ(c19627611jz.LIZ, new ALambdaS564S0200000_39(c19627611jz, this, 19));
                return;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.g.bu.gam2.com3.con31.betadownload.NewBetaDownloadEffect", "rec1act", "java/lang/Exception", ProfileManager.VERSION);
                GameCPLogger.LIZIZ("NewBetaDownloadEffect", e2.toString());
                return;
            }
        }
        if (action instanceof C19627811k1) {
            try {
                C19627811k1 c19627811k1 = (C19627811k1) action;
                LJ(c19627811k1.LIZ, new ALambdaS564S0200000_39(this, c19627811k1, 17));
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.a.g.bu.gam2.com3.con31.betadownload.NewBetaDownloadEffect", "rec1act", "java/lang/Exception", ProfileManager.VERSION);
                GameCPLogger.LIZIZ("NewBetaDownloadEffect", e3.toString());
            }
        }
    }

    public final void LJII(Context context, String str, boolean z, String str2, String str3, int i, int i2, String str4, int i3) {
        Map<String, String> mapLJFF = LJFF();
        mapLJFF.put("show_reverved_info", String.valueOf(z));
        mapLJFF.put("reserved_status", str2);
        if (str3 == null) {
            str3 = "";
        }
        mapLJFF.put("plan_id", str3);
        mapLJFF.put("test_plan_open_type", String.valueOf(i));
        mapLJFF.put("test_qualification_type", String.valueOf(i2));
        if (str4 == null) {
            str4 = "";
        }
        mapLJFF.put("activation_code", str4);
        mapLJFF.put("beta_game_stage", String.valueOf(i3));
        C19640611m5.LIZLLL(context, str, mapLJFF);
    }
}
