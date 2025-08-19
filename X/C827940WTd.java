package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0WTd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C827940WTd extends FrameLayout {
    public static final float e = TypedValue.applyDimension(1, 34, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    public static final float f = TypedValue.applyDimension(1, 46, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    public static final float g = TypedValue.applyDimension(1, (float) 1.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    public static final float h = TypedValue.applyDimension(1, 118, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    public final LinearLayoutCompat a;
    public final List<View> b;
    public View c;
    public boolean d;

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        LIZIZ();
    }

    private final int getScreenWidth() {
        return UIUtils.getScreenWidth(getContext());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        Animation animation;
        super.onDetachedFromWindow();
        View view = this.c;
        if (view != null && (animation = view.getAnimation()) != null) {
            animation.cancel();
        }
        View view2 = this.c;
        if (view2 != null) {
            view2.setAnimation(null);
        }
    }

    public final void LIZIZ() {
        Animation animation;
        if (!this.d) {
            return;
        }
        View view = this.c;
        if (view != null && (animation = view.getAnimation()) != null) {
            if (!animation.hasStarted() || animation.hasEnded()) {
                animation.start();
                return;
            }
            return;
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(-h, getScreenWidth(), 0.0f, 0.0f);
        translateAnimation.setDuration(1000L);
        translateAnimation.setRepeatCount(-1);
        translateAnimation.setRepeatMode(1);
        translateAnimation.setInterpolator(new LinearInterpolator());
        View view2 = this.c;
        if (view2 != null) {
            view2.setAnimation(translateAnimation);
        }
        translateAnimation.start();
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
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.edi.new4.pic9.v.RecommendCoverSkeletonView", "com_ss_android_ugc_aweme_shortvideo_edit_newcover_pick_view_RecommendCoverSkeletonView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C827940WTd(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        int i = 0;
        this.b = new ArrayList();
        LinearLayoutCompat linearLayoutCompat = new LinearLayoutCompat(context);
        linearLayoutCompat.setOrientation(0);
        linearLayoutCompat.setDividerDrawable(context.getDrawable(R.drawable.__res_0x7f085902));
        linearLayoutCompat.setShowDividers(2);
        this.a = linearLayoutCompat;
        do {
            View view = new View(getContext());
            view.setBackground(view.getContext().getDrawable(R.drawable.__res_0x7f0816cd));
            ((ArrayList) this.b).add(i, view);
            this.a.addView(view, new ViewGroup.LayoutParams((int) e, (int) f));
            i++;
        } while (i < 3);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 16;
        addView(this.a, layoutParams);
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0WTg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C827940WTd c827940WTd = this.a;
                c827940WTd.getClass();
                View frameLayout = new FrameLayout(c827940WTd.getContext());
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setGradientType(0);
                gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
                gradientDrawable.setColors(new int[]{0, 352321535, 0});
                frameLayout.setBackground(gradientDrawable);
                int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 120, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                int i2 = (int) C827940WTd.f;
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iRoundToInt, i2);
                layoutParams2.gravity = 16;
                c827940WTd.addView(frameLayout, layoutParams2);
                c827940WTd.c = frameLayout;
                C827940WTd c827940WTd2 = this.a;
                c827940WTd2.getClass();
                View view2 = new View(c827940WTd2.getContext());
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(c827940WTd2.a, iArr);
                int i3 = (int) C827940WTd.h;
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i3, i2, Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                canvas.drawColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161616"));
                Paint paint = new Paint();
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                View view3 = (View) CollectionsKt___CollectionsKt.getOrNull(c827940WTd2.b, 0);
                if (view3 != null) {
                    Rect rectLIZ = C827940WTd.LIZ(view3, iArr);
                    View view4 = (View) CollectionsKt___CollectionsKt.getOrNull(c827940WTd2.b, 1);
                    if (view4 != null) {
                        Rect rectLIZ2 = C827940WTd.LIZ(view4, iArr);
                        View view5 = (View) CollectionsKt___CollectionsKt.getOrNull(c827940WTd2.b, 2);
                        if (view5 != null) {
                            Rect rectLIZ3 = C827940WTd.LIZ(view5, iArr);
                            float f2 = 4;
                            canvas.drawRoundRect(new RectF(rectLIZ), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), paint);
                            canvas.drawRoundRect(new RectF(rectLIZ2), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), paint);
                            canvas.drawRoundRect(new RectF(rectLIZ3), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), paint);
                            view2.setBackground(new BitmapDrawable(c827940WTd2.getResources(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
                            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(i3, i2);
                            layoutParams3.gravity = 16;
                            c827940WTd2.addView(view2, layoutParams3);
                        }
                    }
                }
                C827940WTd c827940WTd3 = this.a;
                c827940WTd3.d = true;
                c827940WTd3.LIZIZ();
            }
        });
    }

    public static Rect LIZ(View view, int[] iArr) {
        int[] iArr2 = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr2);
        int i = iArr2[0] - iArr[0];
        int i2 = iArr2[1] - iArr[1];
        return new Rect(i, i2, view.getWidth() + i, view.getHeight() + i2);
    }
}
