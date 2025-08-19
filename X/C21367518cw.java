package X;

import Y.ARunnableS54S1100000_44;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.18cw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21367518cw extends LinearLayout {
    public final Paint a;
    public Bitmap b;
    public RectF c;
    public Path d;
    public boolean e;
    public boolean f;

    public float getInset() {
        return 0.0f;
    }

    public View getOutWindowView() {
        return null;
    }

    public float getRadius() {
        return 0.0f;
    }

    public C21367518cw(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        new LinkedHashMap();
        super(context);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(-1728053248);
        this.a = paint;
    }

    public final void LIZIZ(Rect paddingRect) {
        Intrinsics.checkNotNullParameter(paddingRect, "paddingRect");
        setWillNotDraw(false);
        setGravity(17);
        setPadding(paddingRect.left, paddingRect.top, paddingRect.right, paddingRect.bottom);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Path path;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.e && (path = this.d) != null) {
            canvas.clipPath(path);
        }
        super.draw(canvas);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.e) {
            Bitmap bitmap = this.b;
            RectF rectF = this.c;
            if (bitmap != null && rectF != null) {
                canvas.drawBitmap(bitmap, (Rect) null, rectF, (Paint) null);
                return;
            }
            return;
        }
        if (!this.f) {
            return;
        }
        Paint paint = this.a;
        float inset = getInset();
        RectF rectF2 = new RectF(inset, inset, getWidth() - inset, getHeight() - inset);
        float radius = getRadius();
        canvas.drawRoundRect(rectF2, radius, radius, paint);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.goo.NormalShopRoundButton", "com_ss_android_ad_splash_goods_NormalShopRoundButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setBackground(C21342218Xh backgroundImageInfo) {
        Intrinsics.checkNotNullParameter(backgroundImageInfo, "backgroundImageInfo");
        String strLJIILLIIL = C21342318Xi.LJIILLIIL(backgroundImageInfo);
        if (strLJIILLIIL != null && strLJIILLIIL.length() != 0) {
            setBackground((Drawable) null);
            this.e = true;
            TimonTransmit.android_view_View_post(this, new ARunnableS54S1100000_44(this, strLJIILLIIL, 0));
        }
    }

    public final void LIZ(C21370618dR liveInfo, LinearLayout contentLinearView) {
        boolean z;
        Intrinsics.checkNotNullParameter(liveInfo, "liveInfo");
        Intrinsics.checkNotNullParameter(contentLinearView, "contentLinearView");
        if (liveInfo.LIZ.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            TextView textView = new TextView(getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new LinearLayout.LayoutParams(-2, -2));
            textView.setTextSize(1, 16.0f);
            textView.setMaxLines(1);
            textView.setTypeface(Typeface.DEFAULT_BOLD);
            String strRelease = liveInfo.LIZ;
            if (strRelease.length() > 12) {
                StringBuilder sb = StringBuilderCache.get();
                String strSubstring = strRelease.substring(0, 11);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                sb.append(strSubstring);
                sb.append("...");
                strRelease = StringBuilderCache.release(sb);
            }
            textView.setText(strRelease);
            if (liveInfo.LIZIZ.length() > 0) {
                textView.setTextColor(C21342318Xi.LJIIL(-1, liveInfo.LIZIZ));
            }
            if (C21346118Yu.LIZIZ(liveInfo.LJ)) {
                LinearLayout linearLayout = new LinearLayout(getContext());
                linearLayout.setOrientation(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-2, -2));
                linearLayout.setGravity(16);
                contentLinearView.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(C0X7D.LIZLLL(20, this), C0X7D.LIZLLL(20, this));
                layoutParams.setMarginEnd(C0X7D.LIZLLL(4, this));
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "context");
                ImageView imageViewLIZJ = C21367018cr.LIZJ(context, liveInfo.LJ, layoutParams, null);
                if (imageViewLIZJ != null) {
                    C2198208cb.LIZ(imageViewLIZJ, linearLayout);
                }
                linearLayout.addView(textView);
            } else {
                contentLinearView.addView(textView);
            }
        }
        if (liveInfo.LIZJ.length() > 0) {
            TextView textView2 = new TextView(getContext());
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.setMargins(0, C0X7D.LIZLLL(4, textView2), 0, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, layoutParams2);
            textView2.setTextSize(1, 16.0f);
            textView2.setMaxLines(1);
            textView2.setText(liveInfo.LIZJ);
            if (liveInfo.LIZLLL.length() > 0) {
                textView2.setTextColor(C21342318Xi.LJIIL(-1, liveInfo.LIZLLL));
            }
            contentLinearView.addView(textView2);
        }
    }
}
