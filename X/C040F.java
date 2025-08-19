package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.host.poi.view.tempo.widget.WidgetUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.040F, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C040F extends LinearLayout {
    public final SmartImageView a;
    public final TextView b;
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
                CatcherTrace.reportThrowable(e, "c.b.lo.hos.p.v.tem1.com3.HonorTagView", "com_bytedance_locallife_host_poi_view_tempo_component_HonorTagView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C040F(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(0);
        setGravity(16);
        setPadding(WidgetUtils.LIZIZ(4, context), 0, WidgetUtils.LIZIZ(4, context), 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new LinearLayout.LayoutParams(-2, WidgetUtils.LIZIZ(20, context)));
        SmartImageView smartImageView = new SmartImageView(context);
        smartImageView.setAdjustViewBounds(true);
        smartImageView.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, new LinearLayout.LayoutParams(-1, -2));
        this.a = smartImageView;
        addView(smartImageView);
        TextView textView = new TextView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new LinearLayout.LayoutParams(-2, -2));
        textView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        this.b = textView;
        addView(textView);
        SmartImageView smartImageView2 = new SmartImageView(context);
        smartImageView2.setAdjustViewBounds(true);
        smartImageView2.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView2, new LinearLayout.LayoutParams(-1, -2));
        this.c = smartImageView2;
        addView(smartImageView2);
    }
}
