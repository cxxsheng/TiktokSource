package X;

import O.O;
import android.animation.AnimatorSet;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchMidPageFontModeExp;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0gWx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1173360gWx extends ConstraintLayout {
    public static final int j = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int k = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int l = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public final C1173400gX1 a;
    public final int[] b;
    public final View c;
    public final DuxImageView d;
    public final LottieAnimationView e;
    public final FrameLayout f;
    public final TextView g;
    public final Lazy h;
    public final Lazy i;

    public final C1173400gX1 getConfig() {
        return this.a;
    }

    private final AnimatorSet getAnimateIn() {
        return (AnimatorSet) this.h.getValue();
    }

    private final AnimatorSet getAnimateOut() {
        return (AnimatorSet) this.i.getValue();
    }

    public final void setIconVisible(boolean z) {
        int i;
        DuxImageView duxImageView = this.d;
        if (duxImageView != null) {
            if (z) {
                i = 0;
            } else {
                i = 4;
            }
            duxImageView.setVisibility(i);
        }
    }

    public final void setLottieVisible(boolean z) {
        int i;
        LottieAnimationView lottieAnimationView = this.e;
        if (lottieAnimationView != null) {
            if (z) {
                i = 0;
            } else {
                i = 4;
            }
            lottieAnimationView.setVisibility(i);
        }
    }

    public final void D1(boolean z) {
        if (getAnimateIn().isStarted()) {
            getAnimateIn().end();
        }
        if (getVisibility() != 4 && !getAnimateOut().isStarted()) {
            if (z) {
                getAnimateOut().start();
            } else {
                this.c.setVisibility(4);
            }
        }
    }

    public final void E1(boolean z) {
        if (getAnimateOut().isStarted()) {
            getAnimateOut().end();
        }
        if (getVisibility() != 0 && !getAnimateIn().isStarted()) {
            if (z) {
                getAnimateIn().start();
            } else {
                this.c.setVisibility(0);
            }
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.voi.ent.ima103", "com_ss_android_ugc_aweme_search_voice_entrance_ImageTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setColorfulBg(boolean z) {
        if (z) {
            C1173400gX1 c1173400gX1 = this.a;
            int i = c1173400gX1.LIZ;
            int[] bgMask = this.b;
            int i2 = l;
            int i3 = c1173400gX1.LIZJ;
            int i4 = k;
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            Intrinsics.checkNotNullParameter(bgMask, "bgMask");
            C1167730gNs c1167730gNs = new C1167730gNs();
            c1167730gNs.LJFF[0] = i;
            c1167730gNs.LJI = bgMask;
            c1167730gNs.LJII = 0;
            c1167730gNs.LIZ = i2;
            c1167730gNs.LIZIZ = i3;
            c1167730gNs.LIZJ = i4;
            c1167730gNs.LIZLLL = 0;
            c1167730gNs.LJ = iRoundToInt;
            C04AS c04asLIZ = c1167730gNs.LIZ();
            setLayerType(1, null);
            ViewCompat.setBackground(this, c04asLIZ);
            return;
        }
        C1173400gX1 c1173400gX12 = this.a;
        C1167720gNr.LIZ(this, c1173400gX12.LIZ, l, c1173400gX12.LIZJ, k, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1173360gWx(FragmentActivity context, AttributeSet attributeSet, int i) {
        String str;
        String str2;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        if (!C0Z8X.LIZ(getContext())) {
            str = "#FFFFFF";
        } else {
            str = "#393B44";
        }
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(C0Z8X.LIZ(getContext()) ? "#FFFFFF" : "#161823");
        this.a = new C1173400gX1(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1F000000"));
        this.b = new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0A10DDFF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0AFA80F2"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0AFF284E")};
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d313c, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.c = viewInflate;
        DuxImageView duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.iv_icon);
        this.d = duxImageView;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.n_w_res_0x7f0a5f43);
        this.e = lottieAnimationView;
        this.f = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.i0i);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_title);
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1067));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1068));
        int i2 = k;
        setPadding(i2, i2, i2, i2);
        setColorfulBg(false);
        if (duxImageView != null) {
            duxImageView.setImageResource(R.drawable.__res_0x7f085601);
            Drawable drawable = duxImageView.getDrawable();
            if (drawable != null) {
                DrawableCompat.setTint(drawable, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2);
            }
        }
        if (C0Z8X.LIZ(getContext())) {
            str2 = "voice/search_entrance_dynamic_dark.json";
        } else {
            str2 = "voice/search_entrance_dynamic_light.json";
        }
        if (lottieAnimationView != null) {
            try {
                lottieAnimationView.setAnimation(str2);
                lottieAnimationView.setRepeatCount(-1);
                lottieAnimationView.playAnimation();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.voi.ent.ima103", "inlotic", "java/lang/Exception", ProfileManager.VERSION);
                C1170050gRc.LIZIZ(O.C("load ", str2, " lottie error"), e);
            }
        }
        setIconVisible(false);
        setLottieVisible(true);
        TextView textView = this.g;
        if (textView != null) {
            textView.setTextColor(this.a.LIZIZ);
        }
        if (SearchMidPageFontModeExp.LIZ()) {
            int i3 = C2218608ft.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
            if (i3 != 1) {
                if (i3 == 2) {
                    TextView textView2 = this.g;
                    if (textView2 != null) {
                        AnonymousClass0852.LIZIZ(textView2, 15, FeedFontMode.SCALE_130.getValue());
                    }
                    FrameLayout frameLayout = this.f;
                    if (frameLayout != null) {
                        float value = FeedFontMode.SCALE_115.getValue();
                        frameLayout.getLayoutParams().width = MathKt__MathJVMKt.roundToInt(r1.width * value);
                    }
                    LottieAnimationView lottieAnimationView2 = this.e;
                    if (lottieAnimationView2 != null) {
                        AnonymousClass0852.LIZ(FeedFontMode.SCALE_115.getValue(), lottieAnimationView2);
                    }
                    DuxImageView duxImageView2 = this.d;
                    if (duxImageView2 != null) {
                        AnonymousClass0852.LIZ(FeedFontMode.SCALE_115.getValue(), duxImageView2);
                        return;
                    }
                    return;
                }
                return;
            }
            TextView textView3 = this.g;
            if (textView3 == null) {
                return;
            }
            AnonymousClass0852.LIZIZ(textView3, 15, FeedFontMode.SCALE_115.getValue());
        }
    }
}
