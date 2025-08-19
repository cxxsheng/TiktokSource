package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.locallife.poi.experiment.PoiBigFontExperiment;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Ge, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1111304Ge extends LinearLayout {
    public final View a;
    public final ImageView b;
    public final DuxTextView c;
    public final int d;
    public boolean e;

    public final void LIZ() {
        boolean zLIZ = PoiBigFontExperiment.LIZ();
        if (this.e) {
            if (zLIZ) {
                ImageView rankIcon = this.b;
                Intrinsics.checkNotNullExpressionValue(rankIcon, "rankIcon");
                C1111104Gc.LIZ(14, 14, rankIcon);
            } else {
                ImageView imageView = this.b;
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                int i = this.d;
                layoutParams.width = i;
                layoutParams.height = i;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
            }
        }
        DuxTextView updateSupportFontScale$lambda$1 = this.c;
        if (this.e) {
            if (zLIZ) {
                Intrinsics.checkNotNullExpressionValue(updateSupportFontScale$lambda$1, "updateSupportFontScale$lambda$1");
                C1111104Gc.LIZJ(updateSupportFontScale$lambda$1, 11.0f);
            } else {
                updateSupportFontScale$lambda$1.setTextSize(2, 11.0f);
            }
        } else {
            updateSupportFontScale$lambda$1.setTextSize(1, 11.0f);
        }
        requestLayout();
    }

    public final void setSupportFontScale(boolean z) {
        this.e = z;
        LIZ();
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
                CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.com3.PoiRankView", "com_bytedance_locallife_poi_newdetail_component_PoiRankView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1111304Ge(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2d54, this);
        this.a = viewInflate;
        this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.t8e);
        this.c = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.t8h);
        this.d = (int) UIUtils.sp2px(context, 14.0f);
        this.e = true;
        setMinimumHeight((int) UIUtils.dip2Px(context, 20.0f));
        setOrientation(0);
        setBackgroundResource(R.drawable.__res_0x7f084cc1);
        LIZ();
    }
}
