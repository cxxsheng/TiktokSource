package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.host.poi.view.tempo.widget.WidgetUtils;
import com.bytedance.locallife.poi.experiment.PoiTempo2JsonConfig;
import com.bytedance.locallife.tempo2.view.text.TempoTextViewV2;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yry, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1878310yry extends LinearLayout {
    public final SmartImageView a;
    public final View b;
    public final SmartImageView c;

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
                CatcherTrace.reportThrowable(e, "c.b.lo.hos.p.v.tem1.com3.IPRankView", "com_bytedance_locallife_host_poi_view_tempo_component_IPRankView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1878310yry(float f, Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.LayoutParams(-2, WidgetUtils.LIZIZ(20, context)));
        setOrientation(0);
        setGravity(16);
        SmartImageView smartImageView = new SmartImageView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, new LinearLayout.LayoutParams(-1, -2));
        smartImageView.setAdjustViewBounds(true);
        this.a = smartImageView;
        addView(smartImageView);
        if (PoiTempo2JsonConfig.LIZ()) {
            TempoTextViewV2 tempoTextViewV2 = new TempoTextViewV2(context);
            tempoTextViewV2.setFontScale(f);
            tempoTextViewV2.setFontSize(11.0f);
            tempoTextViewV2.setTextColor(ViewCompat.MEASURED_STATE_MASK);
            this.b = tempoTextViewV2;
        } else {
            TextView textView = new TextView(context);
            textView.setTextSize(0, WidgetUtils.LJI(11.0f));
            textView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
            this.b = textView;
        }
        View view = this.b;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = WidgetUtils.LIZIZ(2, context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        addView(this.b);
        SmartImageView smartImageView2 = new SmartImageView(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.rightMargin = WidgetUtils.LIZIZ(2, context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView2, layoutParams2);
        smartImageView2.setAdjustViewBounds(true);
        this.c = smartImageView2;
        addView(smartImageView2);
    }
}
