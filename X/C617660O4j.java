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
import com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionUIConfig;
import com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardModuleName;
import com.bytedance.android.livesdk.livecommerce.promotion.card.utils.UIConfigHelper;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O4j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C617660O4j extends LinearLayout {
    public final TextView a;
    public final View b;
    public final TextView c;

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

    public C617660O4j(Context context) {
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car6.inf7.w.ECSalePointView", "com_bytedance_android_livesdk_livecommerce_promotion_cardV2_info_widget_ECSalePointView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(ECCarouselData data, C0OIG c0oig) {
        IPromotionUIConfig.Style styleLIZ;
        IPromotionUIConfig.Design design;
        Intrinsics.checkNotNullParameter(data, "data");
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
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int iColor = PluginResourcesKt.color(context, R.color.__res_0x7f0619a5);
            eCColorUtils.getClass();
            this.c.setTextColor(ECColorUtils.LIZ(color, iColor));
        } else {
            this.c.setVisibility(8);
        }
        if (c0oig != null && (styleLIZ = c0oig.LIZ(PromotionCardModuleName.InfoAreaSalePointModule)) != null && (design = styleLIZ.getDesign()) != null) {
            UIConfigHelper.LIZJ(this.a, design);
            UIConfigHelper.LIZJ(this.c, design);
        }
    }
}
