package X;

import Y.ACListenerS40S0100000_2;
import Y.AObjectS282S0100000_9;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.view.widget.AVAutoRTLImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0GsO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C433450GsO extends Scene {
    public final C689040Qtf<Boolean> a;
    public final Function1<View, Unit> b;
    public AVAutoRTLImageView c;

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        super.onActivityCreated(bundle);
        AVAutoRTLImageView aVAutoRTLImageView = (AVAutoRTLImageView) requireViewById(R.id.ljs);
        this.c = aVAutoRTLImageView;
        ViewGroup.LayoutParams layoutParams = null;
        if (aVAutoRTLImageView != null) {
            layoutParams = aVAutoRTLImageView.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 9, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        C689040Qtf<Boolean> c689040Qtf = this.a;
        if (c689040Qtf != null) {
            c689040Qtf.observe(this, new AObjectS282S0100000_9(this, 62));
        }
        AVAutoRTLImageView aVAutoRTLImageView2 = this.c;
        if (aVAutoRTLImageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(aVAutoRTLImageView2, new ACListenerS40S0100000_2(this, 4438));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C433450GsO(ObjectContainer diContainer, C689040Qtf<Boolean> c689040Qtf, Function1<? super View, Unit> exitLoading) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(exitLoading, "exitLoading");
        this.a = c689040Qtf;
        this.b = exitLoading;
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0228, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
