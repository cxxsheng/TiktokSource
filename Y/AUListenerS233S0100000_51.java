package Y;

import X.C1HDX;
import X.C1HE4;
import X.C1HEL;
import X.C2294091Ek8;
import X.C2352301Gvp;
import X.C2353341GxV;
import X.C2354921H0d;
import X.C2358461HDt;
import X.C2358471HDu;
import X.C2358481HDv;
import X.C2358511HDy;
import X.C2359411HHk;
import X.InterfaceC2348861GqH;
import X.InterfaceC2354961H0h;
import X.InterfaceC2358501HDx;
import X.InterfaceC2359391HHi;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.ImageButton;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.livesdk.audiencerecord.BacktrackServiceImp;
import com.bytedance.bdp.appbase.base.utils.AnimUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiEditDialog;
import com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiUtil;
import com.ss.android.ugc.aweme.specact.mesentra.PullExtendLayout;
import com.ss.android.ugc.aweme.specact.mesentra.PullExtendRelativeLayout;
import com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGeneralGesture;
import com.ss.android.ugc.aweme.views.BottomSheetNestedLayout;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public class AUListenerS233S0100000_51 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$t) {
            case 0:
                onAnimationUpdate$0(this, valueAnimator);
                break;
            case 1:
                onAnimationUpdate$1(this, valueAnimator);
                break;
            case 2:
                onAnimationUpdate$2(this, valueAnimator);
                break;
            case 3:
                onAnimationUpdate$3(this, valueAnimator);
                break;
            case 4:
                onAnimationUpdate$4(this, valueAnimator);
                break;
            case 5:
                onAnimationUpdate$5(this, valueAnimator);
                break;
            case 6:
                onAnimationUpdate$6(this, valueAnimator);
                break;
            case 7:
                onAnimationUpdate$7(this, valueAnimator);
                break;
            case 8:
                onAnimationUpdate$8(this, valueAnimator);
                break;
            case 9:
                onAnimationUpdate$9(this, valueAnimator);
                break;
            case 10:
                onAnimationUpdate$10(this, valueAnimator);
                break;
            case 11:
                onAnimationUpdate$11(this, valueAnimator);
                break;
            case 12:
                onAnimationUpdate$12(this, valueAnimator);
                break;
            case 13:
                onAnimationUpdate$13(this, valueAnimator);
                break;
            case 14:
                onAnimationUpdate$14(this, valueAnimator);
                break;
            case 15:
                onAnimationUpdate$15(this, valueAnimator);
                break;
            case 16:
                onAnimationUpdate$16(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onAnimationUpdate$17(this, valueAnimator);
                break;
            case 18:
                onAnimationUpdate$18(this, valueAnimator);
                break;
            case 19:
                onAnimationUpdate$19(this, valueAnimator);
                break;
        }
    }

    public AUListenerS233S0100000_51(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onAnimationUpdate$1(AUListenerS233S0100000_51 aUListenerS233S0100000_51, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        C2294091Ek8 c2294091Ek8 = ((BacktrackServiceImp) aUListenerS233S0100000_51.l0).c;
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        c2294091Ek8.LJ(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$10(AUListenerS233S0100000_51 aUListenerS233S0100000_51, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Function1<Float, Unit> translationYUpdateListener = ((BottomSheetNestedLayout) aUListenerS233S0100000_51.l0).getTranslationYUpdateListener();
        if (translationYUpdateListener != null) {
            translationYUpdateListener.invoke(Float.valueOf(((BottomSheetNestedLayout) aUListenerS233S0100000_51.l0).getTranslationY()));
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS233S0100000_51 aUListenerS233S0100000_51, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((AnimUtils.AnimListener) aUListenerS233S0100000_51.l0).onUpdate(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$0(AUListenerS233S0100000_51 aUListenerS233S0100000_51, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        C2359411HHk c2359411HHk = (C2359411HHk) aUListenerS233S0100000_51.l0;
        Iterator<InterfaceC2359391HHi> it2 = c2359411HHk.LJIL.iterator();
        while (it2.hasNext()) {
            it2.next().onTransitionChanged(c2359411HHk.LJJ, fFloatValue);
        }
    }

    public static final void onAnimationUpdate$17(AUListenerS233S0100000_51 aUListenerS233S0100000_51, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        VerticalViewPager verticalViewPager = ((C2353341GxV) aUListenerS233S0100000_51.l0).LIZ;
        if (verticalViewPager.v1) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) animatedValue).intValue();
            verticalViewPager.LIZIZ((iIntValue - r2.LJIIIIZZ) * ((C2353341GxV) aUListenerS233S0100000_51.l0).LIZIZ);
        }
        C2353341GxV c2353341GxV = (C2353341GxV) aUListenerS233S0100000_51.l0;
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
        c2353341GxV.LJIIIIZZ = ((Integer) animatedValue2).intValue();
    }

    public static final void onAnimationUpdate$18(AUListenerS233S0100000_51 aUListenerS233S0100000_51, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        VerticalViewPager verticalViewPager = ((C2353341GxV) aUListenerS233S0100000_51.l0).LIZ;
        if (verticalViewPager.v1) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) animatedValue).intValue();
            verticalViewPager.LIZIZ((iIntValue - r2.LJIIIIZZ) * ((C2353341GxV) aUListenerS233S0100000_51.l0).LIZIZ);
        }
        C2353341GxV c2353341GxV = (C2353341GxV) aUListenerS233S0100000_51.l0;
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
        c2353341GxV.LJIIIIZZ = ((Integer) animatedValue2).intValue();
    }

    public static final void onAnimationUpdate$19(AUListenerS233S0100000_51 aUListenerS233S0100000_51, ValueAnimator valueAnimator) {
        C2352301Gvp c2352301Gvp = (C2352301Gvp) aUListenerS233S0100000_51.l0;
        c2352301Gvp.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        if (c2352301Gvp.LIZIZ != 0) {
            c2352301Gvp.LIZJ.setAlpha(1.0f - ((1.0f - fFloatValue) / 0.5f));
        }
    }

    public static final void onAnimationUpdate$7(AUListenerS233S0100000_51 aUListenerS233S0100000_51, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((Float) animatedValue).floatValue();
        InfiniGeneralGesture infiniGeneralGesture = (InfiniGeneralGesture) aUListenerS233S0100000_51.l0;
        InfiniGeneralGesture.Listener listener = infiniGeneralGesture.LIZLLL;
        infiniGeneralGesture.getClass();
        Intrinsics.checkNotNull(null);
        listener.LIZLLL(null);
    }

    public static final void onAnimationUpdate$8(AUListenerS233S0100000_51 aUListenerS233S0100000_51, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((Float) animatedValue).floatValue();
        InfiniGeneralGesture infiniGeneralGesture = (InfiniGeneralGesture) aUListenerS233S0100000_51.l0;
        InfiniGeneralGesture.Listener listener = infiniGeneralGesture.LIZLLL;
        infiniGeneralGesture.getClass();
        Intrinsics.checkNotNull(null);
        listener.LIZLLL(null);
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 Y.AUListenerS233S0100000_51) */
    public static final synchronized void onAnimationUpdate$11(AUListenerS233S0100000_51 aUListenerS233S0100000_51, ValueAnimator valueAnimator) {
        C2358471HDu c2358471HDu;
        synchronized (aUListenerS233S0100000_51) {
            C2358461HDt c2358461HDt = (C2358461HDt) aUListenerS233S0100000_51.l0;
            InterfaceC2358501HDx interfaceC2358501HDx = c2358461HDt.u1;
            if (interfaceC2358501HDx != null) {
                ((C1HDX) interfaceC2358501HDx).LIZIZ(valueAnimator.getAnimatedFraction(), c2358461HDt.S);
            }
            C2358481HDv c2358481HDv = ((C2358461HDt) aUListenerS233S0100000_51.l0).p1;
            if (c2358481HDv != null && (c2358471HDu = c2358481HDv.LJFF) != null) {
                c2358471HDu.a = ((Float) valueAnimator.getAnimatedValue("left")).floatValue();
                ((C2358461HDt) aUListenerS233S0100000_51.l0).p1.LJFF.b = ((Float) valueAnimator.getAnimatedValue("top")).floatValue();
                ((C2358461HDt) aUListenerS233S0100000_51.l0).p1.LJFF.c = ((Float) valueAnimator.getAnimatedValue("width")).floatValue();
                ((C2358461HDt) aUListenerS233S0100000_51.l0).p1.LJFF.d = ((Float) valueAnimator.getAnimatedValue("height")).floatValue();
            }
            ((C2358461HDt) aUListenerS233S0100000_51.l0).invalidate();
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 Y.AUListenerS233S0100000_51) */
    public static final synchronized void onAnimationUpdate$12(AUListenerS233S0100000_51 aUListenerS233S0100000_51, ValueAnimator valueAnimator) {
        C2358471HDu c2358471HDu;
        synchronized (aUListenerS233S0100000_51) {
            C2358481HDv c2358481HDv = ((C2358461HDt) aUListenerS233S0100000_51.l0).p1;
            if (c2358481HDv != null && (c2358471HDu = c2358481HDv.LJFF) != null) {
                c2358471HDu.a = ((Float) valueAnimator.getAnimatedValue("left")).floatValue();
                ((C2358461HDt) aUListenerS233S0100000_51.l0).p1.LJFF.b = ((Float) valueAnimator.getAnimatedValue("top")).floatValue();
                ((C2358461HDt) aUListenerS233S0100000_51.l0).p1.LJFF.c = ((Float) valueAnimator.getAnimatedValue("width")).floatValue();
                ((C2358461HDt) aUListenerS233S0100000_51.l0).p1.LJFF.d = ((Float) valueAnimator.getAnimatedValue("height")).floatValue();
                ((C2358461HDt) aUListenerS233S0100000_51.l0).p1.LIZJ = ((Float) valueAnimator.getAnimatedValue("scale")).floatValue();
            }
            ((C2358461HDt) aUListenerS233S0100000_51.l0).invalidate();
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 Y.AUListenerS233S0100000_51) */
    public static final synchronized void onAnimationUpdate$14(AUListenerS233S0100000_51 aUListenerS233S0100000_51, ValueAnimator valueAnimator) {
        synchronized (aUListenerS233S0100000_51) {
            C2358511HDy c2358511HDy = (C2358511HDy) aUListenerS233S0100000_51.l0;
            C1HEL c1hel = c2358511HDy.u1;
            if (c1hel != null) {
                C1HE4 c1he4 = (C1HE4) c1hel;
                c1he4.LIZIZ(valueAnimator.getAnimatedFraction(), c2358511HDy.S);
            }
            ((C2358511HDy) aUListenerS233S0100000_51.l0).p1.LJFF.a = ((Float) valueAnimator.getAnimatedValue("left")).floatValue();
            ((C2358511HDy) aUListenerS233S0100000_51.l0).p1.LJFF.b = ((Float) valueAnimator.getAnimatedValue("top")).floatValue();
            ((C2358511HDy) aUListenerS233S0100000_51.l0).p1.LJFF.c = ((Float) valueAnimator.getAnimatedValue("width")).floatValue();
            ((C2358511HDy) aUListenerS233S0100000_51.l0).p1.LJFF.d = ((Float) valueAnimator.getAnimatedValue("height")).floatValue();
            ((C2358511HDy) aUListenerS233S0100000_51.l0).invalidate();
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 Y.AUListenerS233S0100000_51) */
    public static final synchronized void onAnimationUpdate$15(AUListenerS233S0100000_51 aUListenerS233S0100000_51, ValueAnimator valueAnimator) {
        synchronized (aUListenerS233S0100000_51) {
            ((C2358511HDy) aUListenerS233S0100000_51.l0).p1.LJFF.a = ((Float) valueAnimator.getAnimatedValue("left")).floatValue();
            ((C2358511HDy) aUListenerS233S0100000_51.l0).p1.LJFF.b = ((Float) valueAnimator.getAnimatedValue("top")).floatValue();
            ((C2358511HDy) aUListenerS233S0100000_51.l0).p1.LJFF.c = ((Float) valueAnimator.getAnimatedValue("width")).floatValue();
            ((C2358511HDy) aUListenerS233S0100000_51.l0).p1.LJFF.d = ((Float) valueAnimator.getAnimatedValue("height")).floatValue();
            ((C2358511HDy) aUListenerS233S0100000_51.l0).p1.LIZJ = ((Float) valueAnimator.getAnimatedValue("scale")).floatValue();
            ((C2358511HDy) aUListenerS233S0100000_51.l0).invalidate();
        }
    }

    public static final void onAnimationUpdate$3(AUListenerS233S0100000_51 aUListenerS233S0100000_51, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((DanmuEmojiEditDialog) aUListenerS233S0100000_51.l0).editSendBtn;
        if (view != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            IMViewExtKt.LJIIIZ(view, ((Integer) animatedValue).intValue());
        }
        int i = DanmuEmojiUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finishBtn width: ");
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
        sb.append(((Integer) animatedValue2).intValue());
        DanmuEmojiUtil.LJIIL(StringBuilderCache.release(sb));
    }

    public static final void onAnimationUpdate$4(AUListenerS233S0100000_51 aUListenerS233S0100000_51, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ImageButton imageButton = ((DanmuEmojiEditDialog) aUListenerS233S0100000_51.l0).danmuRandomIV;
        if (imageButton != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            IMViewExtKt.LJIIIIZZ(imageButton, ((Integer) animatedValue).intValue());
        }
        int i = DanmuEmojiUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRightMargin: ");
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
        sb.append(((Integer) animatedValue2).intValue());
        DanmuEmojiUtil.LJIIL(StringBuilderCache.release(sb));
    }

    public static final void onAnimationUpdate$5(AUListenerS233S0100000_51 aUListenerS233S0100000_51, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        int scrollYValue = ((PullExtendLayout) aUListenerS233S0100000_51.l0).getScrollYValue();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = scrollYValue - ((Integer) animatedValue).intValue();
        PullExtendLayout pullExtendLayout = (PullExtendLayout) aUListenerS233S0100000_51.l0;
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
        pullExtendLayout.scrollTo(0, ((Integer) animatedValue2).intValue());
        PullExtendLayout pullExtendLayout2 = (PullExtendLayout) aUListenerS233S0100000_51.l0;
        InterfaceC2348861GqH interfaceC2348861GqH = pullExtendLayout2.d;
        if (interfaceC2348861GqH != null) {
            interfaceC2348861GqH.LJIILJJIL(iIntValue / ((PullExtendLayout) aUListenerS233S0100000_51.l0).p, pullExtendLayout2.getScrollYValue());
        }
    }

    public static final void onAnimationUpdate$6(AUListenerS233S0100000_51 aUListenerS233S0100000_51, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        int scrollYValue = ((PullExtendRelativeLayout) aUListenerS233S0100000_51.l0).getScrollYValue();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = scrollYValue - ((Integer) animatedValue).intValue();
        PullExtendRelativeLayout pullExtendRelativeLayout = (PullExtendRelativeLayout) aUListenerS233S0100000_51.l0;
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
        pullExtendRelativeLayout.scrollTo(0, ((Integer) animatedValue2).intValue());
        PullExtendRelativeLayout pullExtendRelativeLayout2 = (PullExtendRelativeLayout) aUListenerS233S0100000_51.l0;
        InterfaceC2348861GqH interfaceC2348861GqH = pullExtendRelativeLayout2.d;
        if (interfaceC2348861GqH != null) {
            interfaceC2348861GqH.LJIILJJIL(iIntValue / ((PullExtendRelativeLayout) aUListenerS233S0100000_51.l0).p, pullExtendRelativeLayout2.getScrollYValue());
        }
    }

    public static final void onAnimationUpdate$9(AUListenerS233S0100000_51 aUListenerS233S0100000_51, ValueAnimator it) {
        float translationX;
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            translationX = ((C2354921H0d) aUListenerS233S0100000_51.l0).LIZ.getTranslationX() / ((C2354921H0d) aUListenerS233S0100000_51.l0).LIZ.getWidth();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.v.swi.SwipeDismissController$cancel$1", "onAnimationUpdate", "java/lang/Exception", ProfileManager.VERSION);
            translationX = 1.0f;
        }
        List<InterfaceC2354961H0h> dragCallbacks = ((C2354921H0d) aUListenerS233S0100000_51.l0).LIZ.getDragCallbacks();
        C2354921H0d c2354921H0d = (C2354921H0d) aUListenerS233S0100000_51.l0;
        Iterator<T> it2 = dragCallbacks.iterator();
        while (it2.hasNext()) {
            ((InterfaceC2354961H0h) it2.next()).LIZJ(c2354921H0d.LIZ, translationX);
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 Y.AUListenerS233S0100000_51) */
    public static final synchronized void onAnimationUpdate$13(AUListenerS233S0100000_51 aUListenerS233S0100000_51, ValueAnimator valueAnimator) {
        synchronized (aUListenerS233S0100000_51) {
            C2358461HDt c2358461HDt = (C2358461HDt) aUListenerS233S0100000_51.l0;
            InterfaceC2358501HDx interfaceC2358501HDx = c2358461HDt.u1;
            if (interfaceC2358501HDx != null) {
                C1HDX c1hdx = (C1HDX) interfaceC2358501HDx;
                c1hdx.LIZIZ(valueAnimator.getAnimatedFraction(), c2358461HDt.S);
            }
            C2358481HDv c2358481HDv = ((C2358461HDt) aUListenerS233S0100000_51.l0).p1;
            if (c2358481HDv != null && c2358481HDv.LJFF != null) {
                c2358481HDv.LIZJ = ((Float) valueAnimator.getAnimatedValue("scale")).floatValue();
                ((C2358461HDt) aUListenerS233S0100000_51.l0).p1.LJFF.a = ((Float) valueAnimator.getAnimatedValue("left")).floatValue();
                ((C2358461HDt) aUListenerS233S0100000_51.l0).p1.LJFF.b = ((Float) valueAnimator.getAnimatedValue("top")).floatValue();
                ((C2358461HDt) aUListenerS233S0100000_51.l0).p1.LJFF.c = ((Float) valueAnimator.getAnimatedValue("width")).floatValue();
                ((C2358461HDt) aUListenerS233S0100000_51.l0).p1.LJFF.d = ((Float) valueAnimator.getAnimatedValue("height")).floatValue();
            }
            ((C2358461HDt) aUListenerS233S0100000_51.l0).invalidate();
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 Y.AUListenerS233S0100000_51) */
    public static final synchronized void onAnimationUpdate$16(AUListenerS233S0100000_51 aUListenerS233S0100000_51, ValueAnimator valueAnimator) {
        synchronized (aUListenerS233S0100000_51) {
            C2358511HDy c2358511HDy = (C2358511HDy) aUListenerS233S0100000_51.l0;
            C1HEL c1hel = c2358511HDy.u1;
            if (c1hel != null) {
                C1HE4 c1he4 = (C1HE4) c1hel;
                c1he4.LIZIZ(valueAnimator.getAnimatedFraction(), c2358511HDy.S);
            }
            ((C2358511HDy) aUListenerS233S0100000_51.l0).p1.LIZJ = ((Float) valueAnimator.getAnimatedValue("scale")).floatValue();
            ((C2358511HDy) aUListenerS233S0100000_51.l0).p1.LJFF.a = ((Float) valueAnimator.getAnimatedValue("left")).floatValue();
            ((C2358511HDy) aUListenerS233S0100000_51.l0).p1.LJFF.b = ((Float) valueAnimator.getAnimatedValue("top")).floatValue();
            ((C2358511HDy) aUListenerS233S0100000_51.l0).p1.LJFF.c = ((Float) valueAnimator.getAnimatedValue("width")).floatValue();
            ((C2358511HDy) aUListenerS233S0100000_51.l0).p1.LJFF.d = ((Float) valueAnimator.getAnimatedValue("height")).floatValue();
            ((C2358511HDy) aUListenerS233S0100000_51.l0).invalidate();
        }
    }
}
