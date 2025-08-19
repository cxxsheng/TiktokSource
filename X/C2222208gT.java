package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08gT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2222208gT extends RelativeLayout {
    public final C21348218Zp a;
    public final ImageView b;
    public final Paint c;
    public final Paint d;

    public final ImageView getOptimizedImageView() {
        return this.b;
    }

    public final C21348218Zp getOptimizedImageViewWrapper() {
        return this.a;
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
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.but.OptimizedButtonView", "com_ss_android_ad_splash_core_button_OptimizedButtonView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float strokeWidth = this.d.getStrokeWidth();
        Paint paint = this.c;
        RectF rectF = new RectF(strokeWidth, strokeWidth, getWidth() - strokeWidth, getHeight() - strokeWidth);
        float fLIZIZ = C0X7D.LIZIZ(100.0f, this);
        canvas.drawRoundRect(rectF, fLIZIZ, fLIZIZ, paint);
        if (strokeWidth > 0.0f) {
            Paint paint2 = this.d;
            float f = strokeWidth / 2;
            RectF rectF2 = new RectF(f, f, getWidth() - f, getHeight() - f);
            float fLIZIZ2 = C0X7D.LIZIZ(100.0f, this);
            canvas.drawRoundRect(rectF2, fLIZIZ2, fLIZIZ2, paint2);
        }
    }

    public C2222208gT(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        new LinkedHashMap();
        super(context);
        setWillNotDraw(false);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext()");
        C21348218Zp c21348218Zp = new C21348218Zp(context2);
        ImageView imageViewLIZ = c21348218Zp.LIZ(null);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(C0X7D.LIZLLL(58, imageViewLIZ), C0X7D.LIZLLL(58, imageViewLIZ));
        layoutParams.setMargins(C0X7D.LIZLLL(21, imageViewLIZ), 0, 0, 0);
        layoutParams.addRule(15);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageViewLIZ, layoutParams);
        imageViewLIZ.setScaleType(ImageView.ScaleType.CENTER_CROP);
        imageViewLIZ.setId(R.id.ytd);
        SceneContextHookUtil.setViewInvokePoint(imageViewLIZ, "com.ss.android.ad.splash.core.button.OptimizedButtonView.<init>()");
        addView(imageViewLIZ);
        this.b = imageViewLIZ;
        this.a = c21348218Zp;
        Paint paint = new Paint(1);
        paint.setColor(-1728053248);
        paint.setStyle(Paint.Style.FILL);
        paint.setAlpha(153);
        this.c = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(1308622847);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(C0X7D.LIZIZ(1.5f, this));
        this.d = paint2;
    }

    public final void LIZ(String firstText, String secondText) {
        Intrinsics.checkNotNullParameter(firstText, "firstText");
        Intrinsics.checkNotNullParameter(secondText, "secondText");
        setMinimumHeight((int) C0X7D.LIZIZ(86.0f, this));
        setMinimumWidth((int) C0X7D.LIZIZ(100.0f, this));
        LinearLayout linearLayout = new LinearLayout(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(C0X7D.LIZLLL(8, linearLayout), 0, C0X7D.LIZLLL(38, linearLayout), 0);
        layoutParams.addRule(1, R.id.ytd);
        layoutParams.addRule(15);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new LinearLayout.LayoutParams(-2, -2));
        textView.setTextSize(1, 20.0f);
        textView.setTextColor(-1);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setSingleLine(true);
        textView.setText(firstText);
        linearLayout.addView(textView);
        TextView textView2 = new TextView(getContext());
        textView2.setTextSize(1, 14.0f);
        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#B2FFFFFF"));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMargins(0, 0, C0X7D.LIZLLL(2, textView2), 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, layoutParams2);
        textView2.setText(secondText);
        textView2.setSingleLine(true);
        linearLayout.addView(textView2);
        addView(linearLayout);
    }
}
