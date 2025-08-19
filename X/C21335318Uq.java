package X;

import androidx.fragment.app.Fragment;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.TopViewShowNotifyAB;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.SplashStateMachine;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.common.SplashSDKManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Uq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21335318Uq {
    public final InterfaceC21335518Us LIZ;
    public C18UK LIZIZ;
    public final RunnableC21335418Ur LIZJ;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.18Ur] */
    public C21335318Uq(InterfaceC21335518Us timeoutListener) {
        Intrinsics.checkNotNullParameter(timeoutListener, "timeoutListener");
        this.LIZ = timeoutListener;
        this.LIZIZ = new C18UK(SplashStateMachine.SplashState.IDLE);
        this.LIZJ = new Runnable() { // from class: X.18Ur
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SplashAdLogger.STATE.e("SSM:SplashLifecycle", "splash lifecycle timeout !!!");
                this.a.LIZ.LIZ();
            }
        };
    }

    public static void LIZ(boolean z) {
        Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
        C03HC.LIZ().LJ.setValue(new C1270060j2v(z));
    }

    public final void LIZIZ(int i, Fragment fragment) {
        C1673750tY2.LIZ(fragment, false);
        C1673740tY1 c1673740tY1LIZ = C08OV.LIZ(fragment, 2);
        if (c1673740tY1LIZ != null) {
            c1673740tY1LIZ.f3616m.setValue(Integer.valueOf(i));
        }
        AwemeSplashInfo awemeSplashInfoLJIILLIIL = CommonAdDataBaseUtils.LJIILLIIL(this.LIZIZ.LJI);
        if (awemeSplashInfoLJIILLIIL != null) {
            awemeSplashInfoLJIILLIIL.setStartShow(true);
        }
        AwemeSplashInfo awemeSplashInfoLJIILLIIL2 = CommonAdDataBaseUtils.LJIILLIIL(this.LIZIZ.LJI);
        if (awemeSplashInfoLJIILLIIL2 != null) {
            awemeSplashInfoLJIILLIIL2.setEnd(true);
        }
        AwemeSplashInfo awemeSplashInfoLJIILLIIL3 = CommonAdDataBaseUtils.LJIILLIIL(this.LIZIZ.LJI);
        if (awemeSplashInfoLJIILLIIL3 != null) {
            awemeSplashInfoLJIILLIIL3.setShown(true);
        }
        C215293197g.LIZIZ.LIZIZ(false);
        this.LIZIZ.getClass();
        SplashAdServices.LIZ().LJFF();
    }

    public final void LIZJ(Fragment fragment, Aweme aweme) {
        AwemeSplashInfo awemeSplashInfoLJIILLIIL = CommonAdDataBaseUtils.LJIILLIIL(this.LIZIZ.LJI);
        if (awemeSplashInfoLJIILLIIL != null) {
            awemeSplashInfoLJIILLIIL.setStartShow(true);
        }
        SplashAdServices.LIZ().LJFF();
        C1673750tY2.LIZ(fragment, true);
        C215293197g.LIZIZ.LIZIZ(true);
        this.LIZIZ.getClass();
        if (((Boolean) TopViewShowNotifyAB.LIZ.getValue()).booleanValue()) {
            if (!CommonAdDataBaseUtils.LJJJIL(aweme)) {
                C1279030jHO c1279030jHO = SplashSDKManager.LIZJ;
                C777590UVm.LIZ.LIZ.LIZLLL().LJFF();
                return;
            }
            return;
        }
        InterfaceC21335718Uu interfaceC21335718Uu = this.LIZIZ.LIZJ;
        if (interfaceC21335718Uu == null) {
            return;
        }
        interfaceC21335718Uu.LJFF();
    }
}
