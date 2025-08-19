package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.host.poi.view.tempo.widget.WidgetUtils;
import com.bytedance.locallife.poi.experiment.PoiTempo2JsonConfig;
import com.bytedance.locallife.tempo2.view.text.TempoTextViewV2;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yr3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1877740yr3 extends LinearLayout {
    public final TextView a;
    public final TextView b;
    public final View c;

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
                CatcherTrace.reportThrowable(e, "c.b.lo.hos.p.v.tem1.com3.PoiAddressCommonView", "com_bytedance_locallife_host_poi_view_tempo_component_PoiAddressCommonView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1877740yr3(float f, Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new LinearLayout.LayoutParams(-1, -2));
        TextView textView = new TextView(context);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxLines(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new LinearLayout.LayoutParams(-2, -2));
        this.a = textView;
        addView(textView);
        TextView textView2 = new TextView(context);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setMaxLines(1);
        textView2.setVisibility(8);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = WidgetUtils.LIZIZ(2, context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, layoutParams);
        this.b = textView2;
        addView(textView2);
        if (PoiTempo2JsonConfig.LIZ()) {
            TempoTextViewV2 tempoTextViewV2 = new TempoTextViewV2(context);
            tempoTextViewV2.setTextColor(ViewCompat.MEASURED_STATE_MASK);
            tempoTextViewV2.setFontScale(f);
            tempoTextViewV2.setMaxLines(1);
            tempoTextViewV2.setTextOverFlow("ellipsis");
            this.c = tempoTextViewV2;
        } else {
            TextView textView3 = new TextView(context);
            textView3.setTextSize(0, WidgetUtils.LIZ(11.0f, context));
            textView3.setTextColor(ViewCompat.MEASURED_STATE_MASK);
            textView3.setMaxLines(1);
            textView3.setEllipsize(TextUtils.TruncateAt.END);
            this.c = textView3;
        }
        View view = this.c;
        view.setVisibility(8);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.topMargin = WidgetUtils.LIZIZ(2, context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
        addView(this.c);
    }
}
