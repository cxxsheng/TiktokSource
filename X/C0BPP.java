package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.model.response.ECCarouselData;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BPP, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BPP extends LinearLayout {
    public final TextView a;
    public final View b;
    public final TextView c;
    public boolean d;

    private final View getLine() {
        View view = new View(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(UtilityKotlinExtentionsKt.LIZJ(Double.valueOf(0.5d)), UtilityKotlinExtentionsKt.LIZJ(8));
        layoutParams.leftMargin = UtilityKotlinExtentionsKt.LIZJ(3);
        layoutParams.rightMargin = UtilityKotlinExtentionsKt.LIZJ(Double.valueOf(3.5d));
        layoutParams.gravity = 16;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        view.setBackgroundColor(PluginResourcesKt.color(context, R.color.__res_0x7f0619cb));
        view.setVisibility(8);
        return view;
    }

    public static TextView LIZIZ(Context context) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, 12.0f);
        textView.setTextColor(PluginResourcesKt.color(context, R.color.__res_0x7f0619a5));
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxLines(1);
        return textView;
    }

    public C0BPP(Context context) {
        super(context);
        setOrientation(0);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        TextView textViewLIZIZ = LIZIZ(context2);
        this.a = textViewLIZIZ;
        View line = getLine();
        this.b = line;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        TextView textViewLIZIZ2 = LIZIZ(context3);
        this.c = textViewLIZIZ2;
        addView(textViewLIZIZ);
        addView(line);
        addView(textViewLIZIZ2);
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car.w.ECSalePointView", "com_bytedance_android_livesdk_livecommerce_promotion_card_widget_ECSalePointView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(ECCarouselData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.d) {
            TextView textView = this.a;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setTextColor(PluginResourcesKt.color(context, R.color.__res_0x7f061a4f));
            TextView textView2 = this.c;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            textView2.setTextColor(PluginResourcesKt.color(context2, R.color.__res_0x7f061a4f));
            View view = this.b;
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            view.setBackgroundColor(PluginResourcesKt.color(context3, R.color.__res_0x7f061a28));
        } else {
            TextView textView3 = this.a;
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            textView3.setTextColor(PluginResourcesKt.color(context4, R.color.__res_0x7f0619a5));
            TextView textView4 = this.c;
            Context context5 = getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            textView4.setTextColor(PluginResourcesKt.color(context5, R.color.__res_0x7f0619a5));
            View view2 = this.b;
            Context context6 = getContext();
            Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
            view2.setBackgroundColor(PluginResourcesKt.color(context6, R.color.__res_0x7f0619cb));
        }
        String before = data.getBefore();
        if (!StringUtilKt.isNotNullOrEmpty(before)) {
            before = null;
        }
        if (before != null) {
            this.a.setVisibility(0);
            this.a.setText(before);
        } else {
            this.a.setVisibility(8);
        }
        if (StringUtilKt.isNotNullOrEmpty(data.getBefore()) && StringUtilKt.isNotNullOrEmpty(data.getContent())) {
            this.b.setVisibility(0);
        } else {
            this.b.setVisibility(8);
        }
        String content = data.getContent();
        if (StringUtilKt.isNotNullOrEmpty(content) && content != null) {
            this.c.setVisibility(0);
            this.c.setText(content);
            ECColorUtils eCColorUtils = ECColorUtils.INSTANCE;
            String color = data.getColor();
            eCColorUtils.getClass();
            Integer numLIZIZ = ECColorUtils.LIZIZ(color);
            if (numLIZIZ != null) {
                this.c.setTextColor(numLIZIZ.intValue());
                return;
            }
            return;
        }
        this.c.setVisibility(8);
    }
}
