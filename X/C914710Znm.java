package X;

import Y.ACListenerS80S0100000_43;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableString;
import android.text.style.ReplacementSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.text.SimpleDateFormat;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Znm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C914710Znm extends ConstraintLayout {
    public Map<Integer, View> a;
    public String b;
    public int c;
    public Disposable d;
    public InterfaceC914730Zno e;
    public final View f;

    public final InterfaceC914730Zno getListener() {
        return this.e;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final void setListener(InterfaceC914730Zno interfaceC914730Zno) {
        this.e = interfaceC914730Zno;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C914710Znm(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.b = "";
        this.c = -1;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3cfe, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.f = viewInflate;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(D1(R.id._25f_res_0x7f0abd00), new ACListenerS80S0100000_43(this, 20));
    }

    public final View D1(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.pk.flexactivity.ActTitleInfoView", "com_bytedance_android_live_revlink_impl_pk_flexactivity_ActTitleInfoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void E1(long j) {
        String string;
        SimpleDateFormat simpleDateFormat = C946800adX.LIZ;
        int i = (int) j;
        StringBuilder sb = new StringBuilder();
        if (i <= 0) {
            string = "";
        } else {
            long j2 = i / 3600;
            long j3 = i - (3600 * j2);
            long j4 = 60;
            long j5 = j3 / j4;
            long j6 = j3 - (j4 * j5);
            if (j2 < 10) {
                sb.append("0");
            }
            sb.append(j2);
            sb.append(Constants.COLON_SEPARATOR);
            if (j5 < 10) {
                sb.append("0");
            }
            sb.append(j5);
            sb.append(Constants.COLON_SEPARATOR);
            if (j6 < 10) {
                sb.append("0");
            }
            sb.append(j6);
            string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        }
        SpannableString spannableString = new SpannableString(string);
        final int iLJ = C1621630sBy.LJ(R.color.__res_0x7f061f2f);
        final int iLJ2 = C1621630sBy.LJ(R.color.__res_0x7f062186);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ReplacementSpan(iLJ, iLJ2) { // from class: X.048j
            public final int a;
            public final int b;

            {
                this.a = iLJ;
                this.b = iLJ2;
            }

            @Override // android.text.style.ReplacementSpan
            public final int getSize(Paint paint, CharSequence charSequence, int i2, int i3, Paint.FontMetricsInt fontMetricsInt) {
                Intrinsics.checkNotNullParameter(paint, "paint");
                return (int) (paint.measureText(charSequence, i2, i3) + 14);
            }

            @Override // android.text.style.ReplacementSpan
            public final void draw(Canvas canvas, CharSequence text, int i2, int i3, float f, int i4, int i5, int i6, Paint paint) {
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                Intrinsics.checkNotNullParameter(text, "text");
                Intrinsics.checkNotNullParameter(paint, "paint");
                int color = paint.getColor();
                paint.setColor(this.a);
                canvas.drawRoundRect(new RectF(f + 3, i4 + 1, f + ((int) (paint.measureText(text, i2, i3) + 8)), i6 - 1), 2.0f, 2.0f, paint);
                paint.setColor(this.b);
                canvas.drawText(text, i2, i3, f + 7, i5, paint);
                paint.setColor(color);
            }
        }, 0, 2, 33);
        final int iLJ3 = C1621630sBy.LJ(R.color.__res_0x7f061f2f);
        final int iLJ4 = C1621630sBy.LJ(R.color.__res_0x7f062186);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ReplacementSpan(iLJ3, iLJ4) { // from class: X.048j
            public final int a;
            public final int b;

            {
                this.a = iLJ3;
                this.b = iLJ4;
            }

            @Override // android.text.style.ReplacementSpan
            public final int getSize(Paint paint, CharSequence charSequence, int i2, int i3, Paint.FontMetricsInt fontMetricsInt) {
                Intrinsics.checkNotNullParameter(paint, "paint");
                return (int) (paint.measureText(charSequence, i2, i3) + 14);
            }

            @Override // android.text.style.ReplacementSpan
            public final void draw(Canvas canvas, CharSequence text, int i2, int i3, float f, int i4, int i5, int i6, Paint paint) {
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                Intrinsics.checkNotNullParameter(text, "text");
                Intrinsics.checkNotNullParameter(paint, "paint");
                int color = paint.getColor();
                paint.setColor(this.a);
                canvas.drawRoundRect(new RectF(f + 3, i4 + 1, f + ((int) (paint.measureText(text, i2, i3) + 8)), i6 - 1), 2.0f, 2.0f, paint);
                paint.setColor(this.b);
                canvas.drawText(text, i2, i3, f + 7, i5, paint);
                paint.setColor(color);
            }
        }, 3, 5, 33);
        final int iLJ5 = C1621630sBy.LJ(R.color.__res_0x7f061f2f);
        final int iLJ6 = C1621630sBy.LJ(R.color.__res_0x7f062186);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ReplacementSpan(iLJ5, iLJ6) { // from class: X.048j
            public final int a;
            public final int b;

            {
                this.a = iLJ5;
                this.b = iLJ6;
            }

            @Override // android.text.style.ReplacementSpan
            public final int getSize(Paint paint, CharSequence charSequence, int i2, int i3, Paint.FontMetricsInt fontMetricsInt) {
                Intrinsics.checkNotNullParameter(paint, "paint");
                return (int) (paint.measureText(charSequence, i2, i3) + 14);
            }

            @Override // android.text.style.ReplacementSpan
            public final void draw(Canvas canvas, CharSequence text, int i2, int i3, float f, int i4, int i5, int i6, Paint paint) {
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                Intrinsics.checkNotNullParameter(text, "text");
                Intrinsics.checkNotNullParameter(paint, "paint");
                int color = paint.getColor();
                paint.setColor(this.a);
                canvas.drawRoundRect(new RectF(f + 3, i4 + 1, f + ((int) (paint.measureText(text, i2, i3) + 8)), i6 - 1), 2.0f, 2.0f, paint);
                paint.setColor(this.b);
                canvas.drawText(text, i2, i3, f + 7, i5, paint);
                paint.setColor(color);
            }
        }, 6, string.length(), 33);
        ((TextView) D1(R.id.w4t)).setText(spannableString);
    }
}
