package X;

import Y.ACListenerS19S0200000_6;
import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.impl.debugtool.DebugMode;
import com.bytedance.android.ec.core.widget.RoundedFrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B4x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C286560B4x extends RoundedFrameLayout {
    public final Function0<DebugMode> a;
    public final Lazy b;

    public C286560B4x() {
        throw null;
    }

    public final Function0<DebugMode> getDebugMode() {
        return this.a;
    }

    private final TextView getTheView() {
        return (TextView) this.b.getValue();
    }

    @Override // com.bytedance.android.ec.core.widget.RoundedFrameLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.deb1.VisitListItemView", "com_bytedance_android_ec_common_impl_debugtool_VisitListItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(C286490B4q jsonDisplayVO) {
        Intrinsics.checkNotNullParameter(jsonDisplayVO, "jsonDisplayVO");
        if (jsonDisplayVO.LIZLLL) {
            setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#66999999"));
        } else {
            setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#cc999999"));
        }
        TextView theView = getTheView();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(new SimpleDateFormat("MM-dd HH:mm:ss", Locale.CHINA).format(new Date(jsonDisplayVO.LIZIZ)));
        sb.append(" -> ");
        sb.append(jsonDisplayVO.LIZJ);
        theView.setText(StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS19S0200000_6(this, jsonDisplayVO, 3));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C286560B4x(Context context, Function0 function0) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = function0;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(context, 1));
        setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#cc999999"));
        setRadius(DimensUtilKt.getDp(8));
        setPadding(DimensUtilKt.getDp(5), DimensUtilKt.getDp(10), DimensUtilKt.getDp(5), DimensUtilKt.getDp(10));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(DimensUtilKt.getDp(8), DimensUtilKt.getDp(8), DimensUtilKt.getDp(8), DimensUtilKt.getDp(8));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        TextView theView = getTheView();
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        addView(theView, layoutParams2);
    }
}
