package X;

import Y.ACListenerS40S0100000_2;
import Y.AObjectS282S0100000_9;
import Y.AObjectS349S0200000_9;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.view.widget.AVAutoRTLImageView;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0GsM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C433430GsM extends Scene {
    public final Function0<Unit> a;
    public final C692300Qyv<Pair<Float, Float>> b;
    public final C689040Qtf<Boolean> c;

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        super.onActivityCreated(bundle);
        View viewRequireViewById = requireViewById(R.id.lj2);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        AVAutoRTLImageView aVAutoRTLImageView = (AVAutoRTLImageView) viewRequireViewById;
        ViewGroup.LayoutParams layoutParams = aVAutoRTLImageView.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 9, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        this.b.observe(this, new AObjectS282S0100000_9(aVAutoRTLImageView, 1));
        this.c.observe(this, new AObjectS349S0200000_9(aVAutoRTLImageView, this, 0));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(aVAutoRTLImageView, new ACListenerS40S0100000_2(this, 3368));
        C05U6.LIZ(aVAutoRTLImageView);
    }

    public C433430GsM(Function0<Unit> exitRecord, C692300Qyv<Pair<Float, Float>> closeAlphaAnim, C689040Qtf<Boolean> enableTopMarginEvent) {
        Intrinsics.checkNotNullParameter(exitRecord, "exitRecord");
        Intrinsics.checkNotNullParameter(closeAlphaAnim, "closeAlphaAnim");
        Intrinsics.checkNotNullParameter(enableTopMarginEvent, "enableTopMarginEvent");
        this.a = exitRecord;
        this.b = closeAlphaAnim;
        this.c = enableTopMarginEvent;
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e61, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
