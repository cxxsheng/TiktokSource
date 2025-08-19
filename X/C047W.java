package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.047W, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C047W extends LinearLayout {
    public static final int d = C357840Dtj.LIZIZ(2);
    public static final float e = DimensUtilKt.getDpFloat(7);
    public static final float f = DimensUtilKt.getDpFloat(5);
    public boolean a;
    public final ImageView b;
    public final ImageView c;

    public final boolean getAscending() {
        return this.a;
    }

    public final ImageView LIZ(boolean z) {
        ImageView imageView = new ImageView(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new LinearLayout.LayoutParams((int) e, (int) f));
        imageView.setAdjustViewBounds(true);
        imageView.setImageResource(R.drawable.__res_0x7f081a89);
        if (!z) {
            imageView.setScaleY(-1.0f);
        }
        return imageView;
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
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.wi.sho1.w.OrderIndicatorView", "com_bytedance_android_window_shop_widget_OrderIndicatorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C047W(Context context, boolean z) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = z;
        setOrientation(1);
        ImageView imageViewLIZ = LIZ(true);
        this.b = imageViewLIZ;
        addView(imageViewLIZ);
        ViewGroup.LayoutParams layoutParams = imageViewLIZ.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = d;
        ImageView imageViewLIZ2 = LIZ(false);
        this.c = imageViewLIZ2;
        addView(imageViewLIZ2);
        LIZIZ(this.a, true);
    }

    public final void LIZIZ(boolean z, boolean z2) {
        this.a = z;
        if (z2) {
            this.b.setColorFilter(-5197644);
            this.c.setColorFilter(-5197644);
        } else if (z) {
            this.b.setColorFilter(-58295);
            this.c.setColorFilter(-5197644);
        } else {
            this.b.setColorFilter(-5197644);
            this.c.setColorFilter(-58295);
        }
    }
}
