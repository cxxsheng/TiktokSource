package X;

import Y.ACListenerS40S0100000_2;
import Y.AUListenerS0S0112000_4;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08nc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2266508nc extends FrameLayout {
    public final DuxImageView a;
    public final DuxTextView b;
    public final Paint c;
    public int d;
    public final Lazy e;
    public ValueAnimator f;
    public ValueAnimator g;
    public final FrameLayout h;

    public final DuxImageView getImgView() {
        return this.a;
    }

    public final FrameLayout getRootFrameLayout() {
        return this.h;
    }

    public final DuxTextView getTextView() {
        return this.b;
    }

    public final ArgbEvaluator getArgbEvaluator() {
        return (ArgbEvaluator) this.e.getValue();
    }

    public final boolean LIZ() {
        if (getContext() != null && this.a.getDrawable() != null) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.g;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
    }

    public final void setLayoutMinWidth(int i) {
        this.h.setMinimumWidth(i);
    }

    public final void setOnClick(Function0<Unit> function0) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS40S0100000_2(function0, 3087));
    }

    public final void setText(String str) {
        DuxTextView duxTextView = this.b;
        if (str == null) {
            str = "0";
        }
        duxTextView.setText(str);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.v.PorterDuffAnimView", "com_ss_android_ugc_aweme_longervideo_landscape_view_PorterDuffAnimView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2266508nc(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.c = paint;
        this.d = -1;
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(699));
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d230a, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.liz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.text);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.p66);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.h = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        paint.setAntiAlias(true);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public final void LIZLLL(float f, float f2) {
        ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
        layoutParams.width = (int) f;
        layoutParams.height = (int) f2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, layoutParams);
    }

    public final void LIZIZ(int i, boolean z) {
        boolean z2;
        if (this.a.getDrawable() == null) {
            return;
        }
        if (z) {
            int i2 = this.d;
            if (i == -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (LIZ()) {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setDuration(200L);
                valueAnimatorOfFloat.setInterpolator(new C1383460lzp());
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS0S0112000_4(i2, i, this, z2, 1));
                this.f = valueAnimatorOfFloat;
                valueAnimatorOfFloat.start();
            }
        } else {
            DrawableCompat.setTint(this.a.getDrawable(), i);
        }
        this.d = i;
    }

    public static void LJ(C2266508nc c2266508nc, int i, int i2) {
        c2266508nc.b.setPadding(i, i2, 0, 0);
    }

    public static void LIZJ(C2266508nc c2266508nc, int i, RectF roundRect, int i2) {
        float fApplyDimension;
        if ((i2 & 2) != 0) {
            float f = 24;
            roundRect = new RectF(TypedValue.applyDimension(1, 12.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, 10.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        float fApplyDimension2 = 0.0f;
        if ((i2 & 4) != 0) {
            fApplyDimension = TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        } else {
            fApplyDimension = 0.0f;
        }
        if ((i2 & 8) != 0) {
            fApplyDimension2 = TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        }
        Intrinsics.checkNotNullParameter(roundRect, "roundRect");
        Bitmap bitmapCopy = BitmapFactory.decodeResource(c2266508nc.getContext().getResources(), i).copy(Bitmap.Config.ARGB_8888, true);
        new Canvas(bitmapCopy).drawRoundRect(roundRect, fApplyDimension, fApplyDimension2, c2266508nc.c);
        BitmapDrawable bitmapDrawable = new BitmapDrawable(c2266508nc.getContext().getResources(), bitmapCopy);
        DrawableCompat.setTint(bitmapDrawable, -1);
        c2266508nc.a.setImageDrawable(bitmapDrawable);
    }
}
