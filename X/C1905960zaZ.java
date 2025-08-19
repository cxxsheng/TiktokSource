package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.locallife.host.tempo.view.AssignComponentByGecko;
import com.bytedance.locallife.host.tempo.view.PoiTempoView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

@AssignComponentByGecko(bundle = "merchant/template", channel = "poi_detail_dito_dsl")
/* renamed from: X.0zaZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1905960zaZ extends PoiTempoView {
    @Override // com.bytedance.locallife.host.tempo.view.PoiTempoView, com.bytedance.locallife.host.tempo.view.DitoTempoView, com.bytedance.locallife.dito.core.BaseDitoView
    public final void onCreate() throws JSONException {
        super.onCreate();
        if (!((Boolean) this.D.getValue()).booleanValue() && C3222016r.LIZ == 1) {
            ImageView imageView = new ImageView(getContext());
            LightenImageRequestBuilder lightenImageRequestBuilderLIZ = new C787680UoN("poi_mall_skeleton.jpg", true).LIZ().LIZ();
            lightenImageRequestBuilderLIZ.actualImageScaleType(ScaleType.FIT_XY);
            lightenImageRequestBuilderLIZ.intoImageView(imageView);
            lightenImageRequestBuilderLIZ.display();
            addView(imageView, new ViewGroup.LayoutParams(-1, C1906080zal.LIZIZ(118)));
        }
    }

    @Override // com.bytedance.locallife.host.tempo.view.PoiTempoView, com.bytedance.locallife.host.tempo.view.DitoTempoView, com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.hos.tem1.v.PoiDetailTempoView", "com_bytedance_locallife_host_tempo_view_PoiDetailTempoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1905960zaZ(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
