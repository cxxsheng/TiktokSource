package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.newdetail.component.AssignComponentByGecko;
import com.ss.android.ugc.aweme.newdetail.component.PoiTempoView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

@AssignComponentByGecko(bundle = "merchant/template", channel = "poi_detail_dito_dsl")
/* renamed from: X.0zaY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1905950zaY extends PoiTempoView {
    @Override // com.ss.android.ugc.aweme.newdetail.component.PoiTempoView, com.ss.android.ugc.aweme.newdetail.component.DitoTempoView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() {
        super.onCreate();
        if (!LJJJLL() && C3222016r.LIZ == 1) {
            ImageView imageView = new ImageView(getContext());
            LightenImageRequestBuilder lightenImageRequestBuilderLIZ = new C787680UoN("poi_mall_skeleton.jpg", true).LIZ().LIZ();
            lightenImageRequestBuilderLIZ.actualImageScaleType(ScaleType.FIT_XY);
            lightenImageRequestBuilderLIZ.intoImageView(imageView);
            lightenImageRequestBuilderLIZ.display();
            addView(imageView, new ViewGroup.LayoutParams(-1, DimensUtilKt.LIZ(118)));
        }
    }

    @Override // com.ss.android.ugc.aweme.newdetail.component.PoiTempoView, com.ss.android.ugc.aweme.newdetail.component.DitoTempoView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.PoiDetailTempoView", "com_ss_android_ugc_aweme_newdetail_component_PoiDetailTempoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1905950zaY(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
