package X;

import Y.ACListenerS40S0100000_2;
import android.animation.ObjectAnimator;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.gold.newgold.SearchNewGoldTaskViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.056s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C13415056s implements InterfaceC1166590gM2 {
    public static final float LIZJ = C938603ev.LIZ(-36);
    public final View LIZ;
    public final SearchNewGoldTaskViewModel LIZIZ;

    @Override // X.InterfaceC1166590gM2
    public final void LIZ(int i) {
    }

    @Override // X.InterfaceC1166590gM2
    public final void onFinish() {
    }

    @Override // X.InterfaceC1166590gM2
    public final View getRootView() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1166590gM2
    public final void LIZIZ(Integer num) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.q_g_res_0x7f0a7213), new ACListenerS40S0100000_2(this, 2280));
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LIZ, "TranslationY", LIZJ, 0.0f);
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.start();
    }

    public C13415056s(View goldView, SearchNewGoldTaskViewModel goldTaskVm) {
        Intrinsics.checkNotNullParameter(goldView, "goldView");
        Intrinsics.checkNotNullParameter(goldTaskVm, "goldTaskVm");
        this.LIZ = goldView;
        this.LIZIZ = goldTaskVm;
    }
}
