package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.host.poi.view.tempo.widget.WidgetUtils;
import com.bytedance.locallife.poi.experiment.PoiTempo2JsonConfig;
import com.bytedance.locallife.tempo2.view.text.TempoTextViewV2;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yr4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1877750yr4 extends LinearLayout {
    public final View a;
    public final View b;
    public final View c;
    public final View d;
    public final View e;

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
                CatcherTrace.reportThrowable(e, "c.b.lo.hos.p.v.tem1.com3.PoiHotelAddressMixedView", "com_bytedance_locallife_host_poi_view_tempo_component_PoiHotelAddressMixedView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1877750yr4(float f, Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new LinearLayout.LayoutParams(-1, -2));
        boolean zLIZ = PoiTempo2JsonConfig.LIZ();
        if (zLIZ) {
            TempoTextViewV2 tempoTextViewV2 = new TempoTextViewV2(context);
            tempoTextViewV2.setMaxLines(1);
            tempoTextViewV2.setFontSize(11.0f);
            tempoTextViewV2.setFontScale(f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(tempoTextViewV2, new LinearLayout.LayoutParams(-2, -2));
            this.a = tempoTextViewV2;
        } else {
            TextView textView = new TextView(context);
            textView.setMaxLines(1);
            textView.setTextSize(0, WidgetUtils.LJI(11.0f));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new LinearLayout.LayoutParams(-2, -2));
            this.a = textView;
        }
        addView(this.a);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = WidgetUtils.LIZIZ(2, context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
        addView(linearLayout);
        if (zLIZ) {
            TempoTextViewV2 tempoTextViewV22 = new TempoTextViewV2(context);
            tempoTextViewV22.setFontSize(11.0f);
            tempoTextViewV22.setFontScale(f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(tempoTextViewV22, new LinearLayout.LayoutParams(-2, -2));
            this.b = tempoTextViewV22;
        } else {
            TextView textView2 = new TextView(context);
            textView2.setTextSize(0, WidgetUtils.LJI(11.0f));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, new LinearLayout.LayoutParams(-2, -2));
            this.b = textView2;
        }
        linearLayout.addView(this.b);
        View view = new View(context);
        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1F161823"));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams((int) WidgetUtils.LIZ(0.5f, context), WidgetUtils.LIZIZ(10, context));
        layoutParams2.leftMargin = WidgetUtils.LIZIZ(6, context);
        layoutParams2.rightMargin = WidgetUtils.LIZIZ(6, context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
        this.c = view;
        linearLayout.addView(view);
        if (zLIZ) {
            TempoTextViewV2 tempoTextViewV23 = new TempoTextViewV2(context);
            tempoTextViewV23.setFontSize(11.0f);
            tempoTextViewV23.setFontScale(f);
            tempoTextViewV23.setVisibility(8);
            tempoTextViewV23.setMaxLines(1);
            tempoTextViewV23.setTextOverFlow("ellipsis");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(tempoTextViewV23, new LinearLayout.LayoutParams(-2, -2));
            this.d = tempoTextViewV23;
        } else {
            TextView textView3 = new TextView(context);
            textView3.setTextSize(0, WidgetUtils.LJI(11.0f));
            textView3.setVisibility(8);
            textView3.setMaxLines(1);
            textView3.setEllipsize(TextUtils.TruncateAt.END);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView3, new LinearLayout.LayoutParams(-2, -2));
            this.d = textView3;
        }
        linearLayout.addView(this.d);
        if (zLIZ) {
            TempoTextViewV2 tempoTextViewV24 = new TempoTextViewV2(context);
            tempoTextViewV24.setFontSize(11.0f);
            tempoTextViewV24.setFontScale(f);
            tempoTextViewV24.setVisibility(8);
            tempoTextViewV24.setMaxLines(1);
            tempoTextViewV24.setTextOverFlow("ellipsis");
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams3.topMargin = WidgetUtils.LIZIZ(2, context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(tempoTextViewV24, layoutParams3);
            this.e = tempoTextViewV24;
        } else {
            TextView textView4 = new TextView(context);
            textView4.setTextSize(0, WidgetUtils.LJI(11.0f));
            textView4.setVisibility(8);
            textView4.setMaxLines(1);
            textView4.setEllipsize(TextUtils.TruncateAt.END);
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams4.topMargin = WidgetUtils.LIZIZ(2, context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView4, layoutParams4);
            this.e = textView4;
        }
        addView(this.e);
    }
}
