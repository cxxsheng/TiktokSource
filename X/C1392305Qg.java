package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Qg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1392305Qg implements C0DOV {
    public static final /* synthetic */ int d = 0;
    public final InterfaceC1392405Qh a;
    public ImageView b;
    public final C1392505Qi c = new C0DP7() { // from class: X.05Qi
        @Override // X.C0DP7
        public final void LIZIZ(int i) {
        }

        @Override // X.C0DP7
        public final void LIZ() {
            if (this.LIZ.a.getFirstVisibleItemPosition() > 10) {
                ImageView imageView = this.LIZ.b;
                if (imageView != null) {
                    C0DU9.LJII(imageView, true);
                    return;
                }
                return;
            }
            ImageView imageView2 = this.LIZ.b;
            if (imageView2 == null) {
                return;
            }
            C0DU9.LJII(imageView2, false);
        }
    };

    @Override // X.C0DOW
    public final void onLoad() {
    }

    @Override // X.C0DOW
    public final void onUnload() {
    }

    @Override // X.C0DOW
    public final void onDestroy() {
        this.a.ei(this.c);
    }

    @Override // X.C0DOW
    public final void onInit() {
        this.a.di(this.c);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.05Qi] */
    public C1392305Qg(C342740DOz c342740DOz) {
        this.a = c342740DOz;
    }

    @Override // X.C0DOV
    public final void LIZ(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ImageView imageView = this.b;
        if (imageView == null) {
            imageView = new ImageView(context);
            imageView.setImageResource(R.drawable.__res_0x7f081221);
            imageView.setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 4600));
            this.b = imageView;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C357840Dtj.LIZIZ(40), C357840Dtj.LIZIZ(40));
        layoutParams.gravity = 85;
        layoutParams.bottomMargin = C357840Dtj.LIZIZ(124);
        layoutParams.rightMargin = C357840Dtj.LIZIZ(20);
        parent.addView(imageView, layoutParams);
    }
}
