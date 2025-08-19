package X;

import android.content.Context;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0409, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0409 extends LinearLayout {
    public static final int d = C357840Dtj.LIZIZ(12);
    public ImageView a;
    public TextView b;
    public ImageView c;

    public final ImageView getLeftImage() {
        return this.a;
    }

    public final ImageView getRightImage() {
        return this.c;
    }

    public final TextView getTextView() {
        return this.b;
    }

    public final void setLeftImage(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.a = imageView;
    }

    public final void setRightImage(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.c = imageView;
    }

    public final void setTextView(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.b = textView;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.rec2.w.StoreRecommendBannerNoticeView", "com_bytedance_android_shopping_store_recommend_widget_StoreRecommendBannerNoticeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnonymousClass0409(Context context) {
        super(context);
        int iLIZIZ = C357840Dtj.LIZIZ(44);
        int iLIZIZ2 = C357840Dtj.LIZIZ(8);
        Intrinsics.checkNotNullParameter(context, "context");
        setGravity(17);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new LinearLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(iLIZIZ, iLIZIZ2);
        imageView.setImageResource(R.drawable.__res_0x7f081afc);
        imageView.setAdjustViewBounds(true);
        addView(imageView, layoutParams);
        this.a = imageView;
        TextView textView = new TextView(context);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setTextColor(-15329245);
        textView.setTextSize(2, 15.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        int i = d;
        layoutParams2.leftMargin = i;
        layoutParams2.rightMargin = i;
        addView(textView, layoutParams2);
        this.b = textView;
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleX(-1.0f);
        imageView2.setImageResource(R.drawable.__res_0x7f081afc);
        imageView2.setAdjustViewBounds(true);
        addView(imageView2, new LinearLayout.LayoutParams(iLIZIZ, iLIZIZ2));
        this.c = imageView2;
    }
}
