package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.ui.ec.widget.tools.UnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05E1, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05E1 implements C0DOV {
    public static final /* synthetic */ int c = 0;
    public final InterfaceC1392405Qh a;
    public ImageView b;

    @Override // X.C0DOW
    public final void onDestroy() {
    }

    @Override // X.C0DOW
    public final void onInit() {
    }

    @Override // X.C0DOW
    public final void onLoad() {
    }

    @Override // X.C0DOW
    public final void onUnload() {
    }

    public C05E1(C342740DOz c342740DOz) {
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
            imageView.setImageResource(R.drawable.__res_0x7f081a14);
            imageView.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 4601));
            this.b = imageView;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(UnitExtensionKt.dp2px(28), UnitExtensionKt.dp2px(28));
        layoutParams.gravity = 51;
        layoutParams.topMargin = UnitExtensionKt.dp2px(52);
        layoutParams.leftMargin = UnitExtensionKt.dp2px(12);
        parent.addView(imageView, layoutParams);
    }
}
