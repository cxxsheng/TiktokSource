package Y;

import X.C1EG6;
import X.C1ELP;
import X.C1EV9;
import X.C1EZB;
import X.C1EZI;
import X.C2279601E4l;
import X.C2291101EfJ;
import X.C2294391Ekc;
import X.C2295161Elr;
import X.C2295191Elu;
import X.InterfaceC1662260tFV;
import X.InterfaceC1664750tJW;
import X.InterfaceC2278411Dzw;
import X.InterfaceC2279671E4s;
import X.InterfaceC2285271EQg;
import X.RunnableC2287691EZo;
import X.RunnableC2287711EZq;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.player.component.FormatLiveComponentContentPlayerUI;
import com.bytedance.android.format.live.rips.stream.FormatRtcStreamAudioLogic;
import com.bytedance.android.format.live.rips.video.FormatLiveVideoUI;
import com.bytedance.android.format.ui.FormatHeadLineTextView;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.view.LiveCircleView;
import com.bytedance.android.live.liveinteract.revenue.fight.view.TeamFightProgressBar;
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;
import com.bytedance.ies.ugc.aweme.dito.interact.BounceBehavior;
import com.bytedance.memoryx.StringBuilderCache;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.ui.AudioRecordAnimView;
import com.ss.android.ugc.aweme.im.format.rips.audio.FormatAudioRecordAnimView;
import com.ss.android.ugc.aweme.im.sdk.share.utils.LongPressEventDelegate;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputScene;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.TrackEditView;
import com.ss.android.ugc.aweme.xsearch.searchstacklist.SearchStackLayoutManager;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class AUListenerS231S0100000_49 implements ValueAnimator.AnimatorUpdateListener {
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
            case 20:
                onAnimationUpdate$20(this, valueAnimator);
                break;
            case 21:
                onAnimationUpdate$21(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onAnimationUpdate$22(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onAnimationUpdate$23(this, valueAnimator);
                break;
            case 24:
                onAnimationUpdate$24(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onAnimationUpdate$25(this, valueAnimator);
                break;
            case 26:
                onAnimationUpdate$26(this, valueAnimator);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onAnimationUpdate$27(this, valueAnimator);
                break;
            case 28:
                onAnimationUpdate$28(this, valueAnimator);
                break;
            case 29:
                onAnimationUpdate$29(this, valueAnimator);
                break;
            case 30:
                onAnimationUpdate$30(this, valueAnimator);
                break;
            case 31:
                onAnimationUpdate$31(this, valueAnimator);
                break;
        }
    }

    public AUListenerS231S0100000_49(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onAnimationUpdate$0(AUListenerS231S0100000_49 aUListenerS231S0100000_49, ValueAnimator valueAnimator) {
        ((C2291101EfJ) aUListenerS231S0100000_49.l0).f4834m = valueAnimator.getAnimatedFraction();
    }

    public static final void onAnimationUpdate$1(AUListenerS231S0100000_49 aUListenerS231S0100000_49, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FormatHeadLineTextView formatHeadLineTextView = ((FormatLiveComponentContentPlayerUI) aUListenerS231S0100000_49.l0).headLineTv;
        if (formatHeadLineTextView != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            formatHeadLineTextView.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$10(AUListenerS231S0100000_49 aUListenerS231S0100000_49, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        BounceBehavior bounceBehavior = (BounceBehavior) aUListenerS231S0100000_49.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        bounceBehavior.LJIIZILJ(((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$11(AUListenerS231S0100000_49 aUListenerS231S0100000_49, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        com.bytedance.locallife.dito.interact.BounceBehavior bounceBehavior = (com.bytedance.locallife.dito.interact.BounceBehavior) aUListenerS231S0100000_49.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        bounceBehavior.LJIIZILJ(((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$25(AUListenerS231S0100000_49 aUListenerS231S0100000_49, ValueAnimator valueAnimator) {
        ((SmartRefreshLayout) aUListenerS231S0100000_49.l0).y2.LIZIZ(((Integer) valueAnimator.getAnimatedValue()).intValue(), false);
    }

    public static final void onAnimationUpdate$26(AUListenerS231S0100000_49 aUListenerS231S0100000_49, ValueAnimator valueAnimator) {
        SmartRefreshLayout smartRefreshLayout = ((RunnableC2287691EZo) aUListenerS231S0100000_49.l0).d;
        if (smartRefreshLayout.P3 != null) {
            smartRefreshLayout.y2.LIZIZ(((Integer) valueAnimator.getAnimatedValue()).intValue(), true);
        }
    }

    public static final void onAnimationUpdate$27(AUListenerS231S0100000_49 aUListenerS231S0100000_49, ValueAnimator valueAnimator) {
        SmartRefreshLayout smartRefreshLayout = ((RunnableC2287711EZq) aUListenerS231S0100000_49.l0).d;
        if (smartRefreshLayout.P3 != null) {
            smartRefreshLayout.y2.LIZIZ(((Integer) valueAnimator.getAnimatedValue()).intValue(), true);
        }
    }

    public static final void onAnimationUpdate$28(AUListenerS231S0100000_49 aUListenerS231S0100000_49, ValueAnimator valueAnimator) {
        ((C1EZB) aUListenerS231S0100000_49.l0).y2.LIZIZ(((Integer) valueAnimator.getAnimatedValue()).intValue(), false);
    }

    public static final void onAnimationUpdate$29(AUListenerS231S0100000_49 aUListenerS231S0100000_49, ValueAnimator valueAnimator) {
        C1EZB c1ezb = ((C1EZI) aUListenerS231S0100000_49.l0).d;
        if (c1ezb.P3 != null) {
            c1ezb.y2.LIZIZ(((Integer) valueAnimator.getAnimatedValue()).intValue(), true);
        }
    }

    public static final void onAnimationUpdate$6(AUListenerS231S0100000_49 aUListenerS231S0100000_49, ValueAnimator valueAnimator) {
        TeamFightProgressBar teamFightProgressBar = (TeamFightProgressBar) aUListenerS231S0100000_49.l0;
        int i = TeamFightProgressBar.r;
        teamFightProgressBar.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        teamFightProgressBar.a = fFloatValue;
        InterfaceC2285271EQg interfaceC2285271EQg = teamFightProgressBar.o;
        if (interfaceC2285271EQg != null) {
            interfaceC2285271EQg.LIZ(fFloatValue);
        }
        teamFightProgressBar.invalidate();
    }

    public static final void onAnimationUpdate$17(AUListenerS231S0100000_49 aUListenerS231S0100000_49, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        LongPressEventDelegate longPressEventDelegate = (LongPressEventDelegate) aUListenerS231S0100000_49.l0;
        Function2<? super View, ? super Float, Unit> function2 = longPressEventDelegate.LJ;
        if (function2 != null) {
            function2.invoke(longPressEventDelegate.LIZ, Float.valueOf(fFloatValue));
        }
    }

    public static final void onAnimationUpdate$18(AUListenerS231S0100000_49 aUListenerS231S0100000_49, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((Float) animatedValue).floatValue();
        LongPressEventDelegate longPressEventDelegate = (LongPressEventDelegate) aUListenerS231S0100000_49.l0;
        Function2<? super View, ? super Float, Unit> function2 = longPressEventDelegate.LJ;
        if (function2 != null) {
            View view = longPressEventDelegate.LIZ;
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            function2.invoke(view, animatedValue2);
        }
    }

    public static final void onAnimationUpdate$19(AUListenerS231S0100000_49 aUListenerS231S0100000_49, ValueAnimator animator) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(animator, "animator");
        ViewGroup viewGroup = ((BaseNativeTextInputScene) aUListenerS231S0100000_49.l0).b;
        if (viewGroup != null && (layoutParams = viewGroup.getLayoutParams()) != null) {
            Object animatedValue = animator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams.height = ((Integer) animatedValue).intValue();
        }
        ViewGroup viewGroup2 = ((BaseNativeTextInputScene) aUListenerS231S0100000_49.l0).b;
        if (viewGroup2 != null) {
            viewGroup2.requestLayout();
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS231S0100000_49 aUListenerS231S0100000_49, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeLiveVolume: ");
        sb.append(fFloatValue);
        ALogger.i("FormatRtcStreamAudioLogic", StringBuilderCache.release(sb));
        InterfaceC2278411Dzw formatRtcService = ((FormatRtcStreamAudioLogic) aUListenerS231S0100000_49.l0).getFormatRtcService();
        if (formatRtcService != null) {
            formatRtcService.LJFF(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$21(AUListenerS231S0100000_49 aUListenerS231S0100000_49, ValueAnimator va) {
        Intrinsics.checkNotNullParameter(va, "va");
        Object animatedValue = va.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((TrackEditView) aUListenerS231S0100000_49.l0).d.setAlpha(fFloatValue);
        ((TrackEditView) aUListenerS231S0100000_49.l0).e.setAlpha(fFloatValue);
        View playHead = ((TrackEditView) aUListenerS231S0100000_49.l0).getPlayHead();
        if (playHead != null) {
            playHead.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$22(AUListenerS231S0100000_49 aUListenerS231S0100000_49, ValueAnimator va) {
        Intrinsics.checkNotNullParameter(va, "va");
        Object animatedValue = va.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((TrackEditView) aUListenerS231S0100000_49.l0).b.setAlpha(fFloatValue);
        View playHead = ((TrackEditView) aUListenerS231S0100000_49.l0).getPlayHead();
        if (playHead != null) {
            playHead.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$23(AUListenerS231S0100000_49 aUListenerS231S0100000_49, ValueAnimator va) {
        Intrinsics.checkNotNullParameter(va, "va");
        Object animatedValue = va.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((TrackEditView) aUListenerS231S0100000_49.l0).d.setAlpha(fFloatValue);
        ((TrackEditView) aUListenerS231S0100000_49.l0).e.setAlpha(fFloatValue);
        View playHead = ((TrackEditView) aUListenerS231S0100000_49.l0).getPlayHead();
        if (playHead != null) {
            playHead.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$24(AUListenerS231S0100000_49 aUListenerS231S0100000_49, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SearchStackLayoutManager searchStackLayoutManager = (SearchStackLayoutManager) aUListenerS231S0100000_49.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        searchStackLayoutManager.k = ((Integer) animatedValue).intValue();
        ((SearchStackLayoutManager) aUListenerS231S0100000_49.l0).LJIL();
    }

    public static final void onAnimationUpdate$3(AUListenerS231S0100000_49 aUListenerS231S0100000_49, ValueAnimator it) {
        InterfaceC1664750tJW configSetter;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeVideoVolume: ");
        sb.append(fFloatValue);
        ALogger.i("FormatLiveVideoUI", StringBuilderCache.release(sb));
        InterfaceC1662260tFV interfaceC1662260tFV = ((FormatLiveVideoUI) aUListenerS231S0100000_49.l0).videoPlayer;
        if (interfaceC1662260tFV != null && (configSetter = interfaceC1662260tFV.getConfigSetter()) != null) {
            configSetter.setVolume(fFloatValue, fFloatValue);
        }
    }

    public static final void onAnimationUpdate$5(AUListenerS231S0100000_49 aUListenerS231S0100000_49, ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        if (iIntValue >= 0 && iIntValue <= 640) {
            float f = (iIntValue * 1.0f) / 640.0f;
            LiveCircleView liveCircleView = ((C1ELP) aUListenerS231S0100000_49.l0).LJFF;
            if (liveCircleView != null) {
                liveCircleView.setFraction(f);
            }
        }
    }

    public static final void onAnimationUpdate$7(AUListenerS231S0100000_49 aUListenerS231S0100000_49, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ((C1EG6) aUListenerS231S0100000_49.l0).LIZLLL.setAlpha(((Integer) animatedValue).intValue());
        ((C1EG6) aUListenerS231S0100000_49.l0).LJ.setAlpha((255 - r1) / 255);
    }

    public static final void onAnimationUpdate$8(AUListenerS231S0100000_49 aUListenerS231S0100000_49, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ((C1EG6) aUListenerS231S0100000_49.l0).LIZLLL.setAlpha(((Integer) animatedValue).intValue());
        ((C1EG6) aUListenerS231S0100000_49.l0).LJ.setAlpha((255 - r1) / 255);
    }

    public static final void onAnimationUpdate$14(AUListenerS231S0100000_49 aUListenerS231S0100000_49, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        if (fFloatValue == 0.0f && ((C2279601E4l) aUListenerS231S0100000_49.l0).LIZ.getVisibility() != 0) {
            IMLog iMLog = IMLog.LIZ;
            ((C2279601E4l) aUListenerS231S0100000_49.l0).LIZ.setVisibility(0);
        }
        ((C2279601E4l) aUListenerS231S0100000_49.l0).LIZ.setAlpha(fFloatValue);
        ((C2279601E4l) aUListenerS231S0100000_49.l0).LIZ.setTranslationY((1 - fFloatValue) * r2.getHeight());
        InterfaceC2279671E4s interfaceC2279671E4s = ((C2279601E4l) aUListenerS231S0100000_49.l0).LJ;
        if (interfaceC2279671E4s != null) {
            interfaceC2279671E4s.onShowAnimUpdate();
        }
    }

    public static final void onAnimationUpdate$20(AUListenerS231S0100000_49 aUListenerS231S0100000_49, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (((C1EV9) aUListenerS231S0100000_49.l0).getTrackX() > (((C1EV9) aUListenerS231S0100000_49.l0).getWidth() * 7.0f) / 8.0f) {
            ((C1EV9) aUListenerS231S0100000_49.l0).LIZ(false);
        } else {
            if (((C1EV9) aUListenerS231S0100000_49.l0).getTrackX() >= (((C1EV9) aUListenerS231S0100000_49.l0).getWidth() * 1.0f) / 8.0f) {
                return;
            }
            ((C1EV9) aUListenerS231S0100000_49.l0).LIZ(true);
        }
    }

    public static final void onAnimationUpdate$30(AUListenerS231S0100000_49 aUListenerS231S0100000_49, ValueAnimator valueAnimator) {
        ((C2295161Elr) aUListenerS231S0100000_49.l0).w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        C2295161Elr c2295161Elr = (C2295161Elr) aUListenerS231S0100000_49.l0;
        Iterator it = ((ArrayList) c2295161Elr.u).iterator();
        while (it.hasNext()) {
            C2295191Elu c2295191Elu = (C2295191Elu) it.next();
            float f = c2295191Elu.LJI;
            float f2 = c2295161Elr.x + c2295161Elr.w;
            if (f <= f2) {
                C2295161Elr.LIZIZ(c2295161Elr.c, c2295191Elu.LIZ, c2295191Elu.LIZIZ, c2295191Elu.LIZLLL, c2295161Elr.v * 1700.0f * (f2 - f));
                PointF pointF = c2295191Elu.LJ;
                PointF pointF2 = c2295161Elr.c;
                float f3 = pointF2.x;
                pointF.x = f3;
                float f4 = pointF2.y;
                pointF.y = f4;
                RectF rectF = c2295161Elr.e;
                float f5 = c2295191Elu.LIZJ;
                boolean zIntersects = rectF.intersects(f3 - f5, f4 - f5, f3 + f5, f4 + f5);
                c2295191Elu.LJII = zIntersects;
                if (!zIntersects) {
                    it.remove();
                }
            } else {
                c2295191Elu.LJII = false;
            }
        }
        ((C2295161Elr) aUListenerS231S0100000_49.l0).invalidateSelf();
    }

    public static final void onAnimationUpdate$4(AUListenerS231S0100000_49 aUListenerS231S0100000_49, ValueAnimator valueAnimator) {
        float f;
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        float animatedFraction = valueAnimator.getAnimatedFraction();
        if (animatedFraction <= 0.5f) {
            f = 1.0f - ((animatedFraction / 0.5f) * 0.08f);
        } else {
            f = 0.92f + (((animatedFraction - 0.5f) / 0.5f) * 0.08f);
        }
        View view = ((C1ELP) aUListenerS231S0100000_49.l0).LIZLLL;
        if (view != null) {
            view.setScaleX(f);
            ((C1ELP) aUListenerS231S0100000_49.l0).LIZLLL.setScaleY(f);
        }
        if (iIntValue >= 730 && iIntValue < 740) {
            C1ELP c1elp = (C1ELP) aUListenerS231S0100000_49.l0;
            if (!c1elp.LIZ) {
                c1elp.LIZ = true;
                c1elp.LJII.start();
            }
        }
    }

    public static final void onAnimationUpdate$12(AUListenerS231S0100000_49 aUListenerS231S0100000_49, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        Matrix rotateCircleMatrix = ((AudioRecordAnimView) aUListenerS231S0100000_49.l0).getRotateCircleMatrix();
        float circleASRSendRx = ((AudioRecordAnimView) aUListenerS231S0100000_49.l0).getCircleASRSendRx();
        AudioRecordAnimView audioRecordAnimView = (AudioRecordAnimView) aUListenerS231S0100000_49.l0;
        rotateCircleMatrix.setTranslate(circleASRSendRx - (audioRecordAnimView.H3 / 2.0f), audioRecordAnimView.getCircleASRConfirmRy() - (((AudioRecordAnimView) aUListenerS231S0100000_49.l0).H3 / 2.0f));
        ((AudioRecordAnimView) aUListenerS231S0100000_49.l0).getRotateCircleMatrix().postTranslate(-((AudioRecordAnimView) aUListenerS231S0100000_49.l0).getCircleASRSendRx(), -((AudioRecordAnimView) aUListenerS231S0100000_49.l0).getCircleASRConfirmRy());
        ((AudioRecordAnimView) aUListenerS231S0100000_49.l0).getRotateCircleMatrix().postRotate(fFloatValue);
        ((AudioRecordAnimView) aUListenerS231S0100000_49.l0).getRotateCircleMatrix().postTranslate(((AudioRecordAnimView) aUListenerS231S0100000_49.l0).getCircleASRSendRx(), ((AudioRecordAnimView) aUListenerS231S0100000_49.l0).getCircleASRConfirmRy());
        ((AudioRecordAnimView) aUListenerS231S0100000_49.l0).invalidate();
    }

    public static final void onAnimationUpdate$31(AUListenerS231S0100000_49 aUListenerS231S0100000_49, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        C2295161Elr c2295161Elr = (C2295161Elr) aUListenerS231S0100000_49.l0;
        Path path = c2295161Elr.o;
        float f = c2295161Elr.a * 0.02f;
        float f2 = (float) (((fFloatValue * 3.141592653589793d) / 2.0d) + 4.71238898038469d);
        float f3 = (float) ((f2 / 3.141592653589793d) * 180.0d);
        float f4 = c2295161Elr.r;
        float f5 = c2295161Elr.b;
        float f6 = f5 - f4;
        C2295161Elr.LIZIZ(c2295161Elr.c, f5, f5, f2, f6 - (f * 2.0f));
        PointF pointF = c2295161Elr.c;
        float f7 = pointF.x;
        float f8 = pointF.y;
        float f9 = c2295161Elr.b;
        C2295161Elr.LIZIZ(pointF, f9, f9, f2, f6);
        PointF pointF2 = c2295161Elr.c;
        float f10 = pointF2.x;
        float f11 = pointF2.y;
        path.reset();
        path.moveTo(f5, f4);
        path.cubicTo(f5 + ((f7 - f5) / 2.0f), f4, f7, f8 - ((f8 - f4) / 2.0f), f7, f8);
        float f12 = (f10 + f7) / 2.0f;
        float f13 = (f8 + f11) / 2.0f;
        c2295161Elr.f.set(f12 - f, f13 - f, f12 + f, f13 + f);
        path.addArc(c2295161Elr.f, f3 - 180.0f, -180.0f);
        path.cubicTo(f10, f11 - ((f11 - f4) / 2.0f), f5 + ((f10 - f5) / 2.0f), f4, f5, f4);
        path.close();
        if (fFloatValue > 0.5f) {
            fFloatValue = 1.0f - fFloatValue;
        }
        C2295161Elr c2295161Elr2 = (C2295161Elr) aUListenerS231S0100000_49.l0;
        c2295161Elr2.f4848m = ((fFloatValue / 0.5f) * 0.06f) + 1.0f;
        c2295161Elr2.invalidateSelf();
    }

    public static final void onAnimationUpdate$9(AUListenerS231S0100000_49 aUListenerS231S0100000_49, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        LiveSwitchButton liveSwitchButton = (LiveSwitchButton) aUListenerS231S0100000_49.l0;
        int i = liveSwitchButton.G;
        if (i != 1 && i != 3 && i != 4) {
            if (i == 5) {
                C2294391Ekc c2294391Ekc = liveSwitchButton.D;
                float f = liveSwitchButton.E.LIZ;
                float f2 = f + ((liveSwitchButton.F.LIZ - f) * fFloatValue);
                c2294391Ekc.LIZ = f2;
                float f3 = liveSwitchButton.z;
                float f4 = (f2 - f3) / (liveSwitchButton.A - f3);
                c2294391Ekc.LIZIZ = ((Integer) liveSwitchButton.I.evaluate(f4, Integer.valueOf(liveSwitchButton.l), Integer.valueOf(((LiveSwitchButton) aUListenerS231S0100000_49.l0).f6350m))).intValue();
                LiveSwitchButton liveSwitchButton2 = (LiveSwitchButton) aUListenerS231S0100000_49.l0;
                C2294391Ekc c2294391Ekc2 = liveSwitchButton2.D;
                c2294391Ekc2.LIZLLL = liveSwitchButton2.d * f4;
                c2294391Ekc2.LIZJ = ((Integer) liveSwitchButton2.I.evaluate(f4, 0, Integer.valueOf(((LiveSwitchButton) aUListenerS231S0100000_49.l0).o))).intValue();
            }
        } else {
            liveSwitchButton.D.LIZJ = ((Integer) liveSwitchButton.I.evaluate(fFloatValue, Integer.valueOf(liveSwitchButton.E.LIZJ), Integer.valueOf(((LiveSwitchButton) aUListenerS231S0100000_49.l0).F.LIZJ))).intValue();
            LiveSwitchButton liveSwitchButton3 = (LiveSwitchButton) aUListenerS231S0100000_49.l0;
            C2294391Ekc c2294391Ekc3 = liveSwitchButton3.D;
            C2294391Ekc c2294391Ekc4 = liveSwitchButton3.E;
            float f5 = c2294391Ekc4.LIZLLL;
            C2294391Ekc c2294391Ekc5 = liveSwitchButton3.F;
            c2294391Ekc3.LIZLLL = f5 + ((c2294391Ekc5.LIZLLL - f5) * fFloatValue);
            if (liveSwitchButton3.G != 1) {
                float f6 = c2294391Ekc4.LIZ;
                c2294391Ekc3.LIZ = f6 + ((c2294391Ekc5.LIZ - f6) * fFloatValue);
            }
            c2294391Ekc3.LIZIZ = ((Integer) liveSwitchButton3.I.evaluate(fFloatValue, Integer.valueOf(c2294391Ekc4.LIZIZ), Integer.valueOf(((LiveSwitchButton) aUListenerS231S0100000_49.l0).F.LIZIZ))).intValue();
        }
        ((LiveSwitchButton) aUListenerS231S0100000_49.l0).postInvalidate();
    }

    public static final void onAnimationUpdate$13(AUListenerS231S0100000_49 aUListenerS231S0100000_49, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        AudioRecordAnimView audioRecordAnimView = (AudioRecordAnimView) aUListenerS231S0100000_49.l0;
        Object objEvaluate = audioRecordAnimView.getArgbEvaluator().evaluate(fFloatValue, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((AudioRecordAnimView) aUListenerS231S0100000_49.l0).getContext(), R.color.__res_0x7f060ebf)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((AudioRecordAnimView) aUListenerS231S0100000_49.l0).getContext(), ((AudioRecordAnimView) aUListenerS231S0100000_49.l0).b4)));
        Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
        audioRecordAnimView.y = ((Integer) objEvaluate).intValue();
        AudioRecordAnimView audioRecordAnimView2 = (AudioRecordAnimView) aUListenerS231S0100000_49.l0;
        ArgbEvaluator argbEvaluator = audioRecordAnimView2.getArgbEvaluator();
        Context context = ((AudioRecordAnimView) aUListenerS231S0100000_49.l0).getContext();
        ((AudioRecordAnimView) aUListenerS231S0100000_49.l0).getClass();
        Integer numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060ebf));
        Context context2 = ((AudioRecordAnimView) aUListenerS231S0100000_49.l0).getContext();
        ((AudioRecordAnimView) aUListenerS231S0100000_49.l0).getClass();
        Object objEvaluate2 = argbEvaluator.evaluate(fFloatValue, numValueOf, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.BGInput)));
        Intrinsics.checkNotNull(objEvaluate2, "null cannot be cast to non-null type kotlin.Int");
        audioRecordAnimView2.z = ((Integer) objEvaluate2).intValue();
        AudioRecordAnimView audioRecordAnimView3 = (AudioRecordAnimView) aUListenerS231S0100000_49.l0;
        ArgbEvaluator argbEvaluator2 = audioRecordAnimView3.getArgbEvaluator();
        Context context3 = ((AudioRecordAnimView) aUListenerS231S0100000_49.l0).getContext();
        ((AudioRecordAnimView) aUListenerS231S0100000_49.l0).getClass();
        Integer numValueOf2 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context3, R.color.__res_0x7f060ebf));
        Context context4 = ((AudioRecordAnimView) aUListenerS231S0100000_49.l0).getContext();
        ((AudioRecordAnimView) aUListenerS231S0100000_49.l0).getClass();
        Object objEvaluate3 = argbEvaluator2.evaluate(fFloatValue, numValueOf2, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context4, R.color.TextPrimary)));
        Intrinsics.checkNotNull(objEvaluate3, "null cannot be cast to non-null type kotlin.Int");
        audioRecordAnimView3.f10444J = ((Integer) objEvaluate3).intValue();
        AudioRecordAnimView audioRecordAnimView4 = (AudioRecordAnimView) aUListenerS231S0100000_49.l0;
        ArgbEvaluator argbEvaluator3 = audioRecordAnimView4.getArgbEvaluator();
        Context context5 = ((AudioRecordAnimView) aUListenerS231S0100000_49.l0).getContext();
        ((AudioRecordAnimView) aUListenerS231S0100000_49.l0).getClass();
        Integer numValueOf3 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context5, R.color.__res_0x7f060ebf));
        Context context6 = ((AudioRecordAnimView) aUListenerS231S0100000_49.l0).getContext();
        ((AudioRecordAnimView) aUListenerS231S0100000_49.l0).getClass();
        Object objEvaluate4 = argbEvaluator3.evaluate(fFloatValue, numValueOf3, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context6, R.color.__res_0x7f060198)));
        Intrinsics.checkNotNull(objEvaluate4, "null cannot be cast to non-null type kotlin.Int");
        audioRecordAnimView4.M = ((Integer) objEvaluate4).intValue();
        AudioRecordAnimView audioRecordAnimView5 = (AudioRecordAnimView) aUListenerS231S0100000_49.l0;
        Object objEvaluate5 = audioRecordAnimView5.getArgbEvaluator().evaluate(fFloatValue, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((AudioRecordAnimView) aUListenerS231S0100000_49.l0).getContext(), R.color.__res_0x7f060ebf)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((AudioRecordAnimView) aUListenerS231S0100000_49.l0).getContext(), R.color.__res_0x7f060ebf)));
        Intrinsics.checkNotNull(objEvaluate5, "null cannot be cast to non-null type kotlin.Int");
        audioRecordAnimView5.N = ((Integer) objEvaluate5).intValue();
        AudioRecordAnimView audioRecordAnimView6 = (AudioRecordAnimView) aUListenerS231S0100000_49.l0;
        audioRecordAnimView6.P2 = fFloatValue;
        float f = audioRecordAnimView6.H0;
        float f2 = audioRecordAnimView6.p1;
        audioRecordAnimView6.P0 = ((f - f2) * fFloatValue) + f2;
        float f3 = audioRecordAnimView6.L0;
        float f4 = audioRecordAnimView6.u1;
        audioRecordAnimView6.b1 = ((f3 - f4) * fFloatValue) + f4;
        audioRecordAnimView6.b2 = (audioRecordAnimView6.getCircleRadiusGray() * 0.5f * fFloatValue) + (((AudioRecordAnimView) aUListenerS231S0100000_49.l0).getCircleRadiusGray() * 0.5f);
        AudioRecordAnimView audioRecordAnimView7 = (AudioRecordAnimView) aUListenerS231S0100000_49.l0;
        audioRecordAnimView7.A = audioRecordAnimView7.z;
        audioRecordAnimView7.K = audioRecordAnimView7.f10444J;
        audioRecordAnimView7.f10445O = audioRecordAnimView7.N;
        audioRecordAnimView7.g2 = audioRecordAnimView7.b2;
        Object objEvaluate6 = audioRecordAnimView7.getArgbEvaluator().evaluate(fFloatValue, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((AudioRecordAnimView) aUListenerS231S0100000_49.l0).getContext(), R.color.__res_0x7f060ebf)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((AudioRecordAnimView) aUListenerS231S0100000_49.l0).getContext(), R.color.__res_0x7f060ebf)));
        Intrinsics.checkNotNull(objEvaluate6, "null cannot be cast to non-null type kotlin.Int");
        audioRecordAnimView7.B = ((Integer) objEvaluate6).intValue();
        AudioRecordAnimView audioRecordAnimView8 = (AudioRecordAnimView) aUListenerS231S0100000_49.l0;
        int i = audioRecordAnimView8.B;
        audioRecordAnimView8.P = i;
        audioRecordAnimView8.C = i;
        audioRecordAnimView8.L = audioRecordAnimView8.N;
        audioRecordAnimView8.invalidate();
    }

    public static final void onAnimationUpdate$15(AUListenerS231S0100000_49 aUListenerS231S0100000_49, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        FormatAudioRecordAnimView formatAudioRecordAnimView = (FormatAudioRecordAnimView) aUListenerS231S0100000_49.l0;
        Object objEvaluate = formatAudioRecordAnimView.getArgbEvaluator().evaluate(fFloatValue, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((FormatAudioRecordAnimView) aUListenerS231S0100000_49.l0).getContext(), R.color.__res_0x7f060ebc)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((FormatAudioRecordAnimView) aUListenerS231S0100000_49.l0).getContext(), ((FormatAudioRecordAnimView) aUListenerS231S0100000_49.l0).L1)));
        Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
        formatAudioRecordAnimView.z = ((Integer) objEvaluate).intValue();
        FormatAudioRecordAnimView formatAudioRecordAnimView2 = (FormatAudioRecordAnimView) aUListenerS231S0100000_49.l0;
        ArgbEvaluator argbEvaluator = formatAudioRecordAnimView2.getArgbEvaluator();
        Integer numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((FormatAudioRecordAnimView) aUListenerS231S0100000_49.l0).getContext(), R.color.__res_0x7f060ebf));
        Context context = ((FormatAudioRecordAnimView) aUListenerS231S0100000_49.l0).getContext();
        ((FormatAudioRecordAnimView) aUListenerS231S0100000_49.l0).getClass();
        Object objEvaluate2 = argbEvaluator.evaluate(fFloatValue, numValueOf, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198)));
        Intrinsics.checkNotNull(objEvaluate2, "null cannot be cast to non-null type kotlin.Int");
        formatAudioRecordAnimView2.C = ((Integer) objEvaluate2).intValue();
        FormatAudioRecordAnimView formatAudioRecordAnimView3 = (FormatAudioRecordAnimView) aUListenerS231S0100000_49.l0;
        Object objEvaluate3 = formatAudioRecordAnimView3.getArgbEvaluator().evaluate(fFloatValue, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(formatAudioRecordAnimView3.getContext(), R.color.__res_0x7f060ebc)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(formatAudioRecordAnimView3.getContext(), R.color.BGInput)));
        Intrinsics.checkNotNull(objEvaluate3, "null cannot be cast to non-null type kotlin.Int");
        formatAudioRecordAnimView3.A = ((Integer) objEvaluate3).intValue();
        Object objEvaluate4 = formatAudioRecordAnimView3.getArgbEvaluator().evaluate(fFloatValue, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(formatAudioRecordAnimView3.getContext(), R.color.ConstTextInverse)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(formatAudioRecordAnimView3.getContext(), R.color.TextPrimary)));
        Intrinsics.checkNotNull(objEvaluate4, "null cannot be cast to non-null type kotlin.Int");
        formatAudioRecordAnimView3.B = ((Integer) objEvaluate4).intValue();
        Object objEvaluate5 = formatAudioRecordAnimView3.getArgbEvaluator().evaluate(fFloatValue, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(formatAudioRecordAnimView3.getContext(), R.color.__res_0x7f060ebc)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(formatAudioRecordAnimView3.getContext(), R.color.__res_0x7f060ebf)));
        Intrinsics.checkNotNull(objEvaluate5, "null cannot be cast to non-null type kotlin.Int");
        formatAudioRecordAnimView3.D = ((Integer) objEvaluate5).intValue();
        float f = formatAudioRecordAnimView3.W;
        float f2 = formatAudioRecordAnimView3.H0;
        formatAudioRecordAnimView3.L0 = ((f - f2) * fFloatValue) + f2;
        ((FormatAudioRecordAnimView) aUListenerS231S0100000_49.l0).invalidate();
    }

    public static final void onAnimationUpdate$16(AUListenerS231S0100000_49 aUListenerS231S0100000_49, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        FormatAudioRecordAnimView formatAudioRecordAnimView = (FormatAudioRecordAnimView) aUListenerS231S0100000_49.l0;
        Object objEvaluate = formatAudioRecordAnimView.getArgbEvaluator().evaluate(fFloatValue, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((FormatAudioRecordAnimView) aUListenerS231S0100000_49.l0).getContext(), R.color.__res_0x7f060ebf)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((FormatAudioRecordAnimView) aUListenerS231S0100000_49.l0).getContext(), ((FormatAudioRecordAnimView) aUListenerS231S0100000_49.l0).L1)));
        Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
        formatAudioRecordAnimView.z = ((Integer) objEvaluate).intValue();
        FormatAudioRecordAnimView formatAudioRecordAnimView2 = (FormatAudioRecordAnimView) aUListenerS231S0100000_49.l0;
        ArgbEvaluator argbEvaluator = formatAudioRecordAnimView2.getArgbEvaluator();
        Context context = ((FormatAudioRecordAnimView) aUListenerS231S0100000_49.l0).getContext();
        ((FormatAudioRecordAnimView) aUListenerS231S0100000_49.l0).getClass();
        Integer numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060ebf));
        Context context2 = ((FormatAudioRecordAnimView) aUListenerS231S0100000_49.l0).getContext();
        ((FormatAudioRecordAnimView) aUListenerS231S0100000_49.l0).getClass();
        Object objEvaluate2 = argbEvaluator.evaluate(fFloatValue, numValueOf, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.BGInput)));
        Intrinsics.checkNotNull(objEvaluate2, "null cannot be cast to non-null type kotlin.Int");
        formatAudioRecordAnimView2.A = ((Integer) objEvaluate2).intValue();
        FormatAudioRecordAnimView formatAudioRecordAnimView3 = (FormatAudioRecordAnimView) aUListenerS231S0100000_49.l0;
        ArgbEvaluator argbEvaluator2 = formatAudioRecordAnimView3.getArgbEvaluator();
        Context context3 = ((FormatAudioRecordAnimView) aUListenerS231S0100000_49.l0).getContext();
        ((FormatAudioRecordAnimView) aUListenerS231S0100000_49.l0).getClass();
        Integer numValueOf2 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context3, R.color.__res_0x7f060ebf));
        Context context4 = ((FormatAudioRecordAnimView) aUListenerS231S0100000_49.l0).getContext();
        ((FormatAudioRecordAnimView) aUListenerS231S0100000_49.l0).getClass();
        Object objEvaluate3 = argbEvaluator2.evaluate(fFloatValue, numValueOf2, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context4, R.color.TextPrimary)));
        Intrinsics.checkNotNull(objEvaluate3, "null cannot be cast to non-null type kotlin.Int");
        formatAudioRecordAnimView3.B = ((Integer) objEvaluate3).intValue();
        FormatAudioRecordAnimView formatAudioRecordAnimView4 = (FormatAudioRecordAnimView) aUListenerS231S0100000_49.l0;
        ArgbEvaluator argbEvaluator3 = formatAudioRecordAnimView4.getArgbEvaluator();
        Context context5 = ((FormatAudioRecordAnimView) aUListenerS231S0100000_49.l0).getContext();
        ((FormatAudioRecordAnimView) aUListenerS231S0100000_49.l0).getClass();
        Integer numValueOf3 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context5, R.color.__res_0x7f060ebf));
        Context context6 = ((FormatAudioRecordAnimView) aUListenerS231S0100000_49.l0).getContext();
        ((FormatAudioRecordAnimView) aUListenerS231S0100000_49.l0).getClass();
        Object objEvaluate4 = argbEvaluator3.evaluate(fFloatValue, numValueOf3, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context6, R.color.__res_0x7f060198)));
        Intrinsics.checkNotNull(objEvaluate4, "null cannot be cast to non-null type kotlin.Int");
        formatAudioRecordAnimView4.C = ((Integer) objEvaluate4).intValue();
        FormatAudioRecordAnimView formatAudioRecordAnimView5 = (FormatAudioRecordAnimView) aUListenerS231S0100000_49.l0;
        Object objEvaluate5 = formatAudioRecordAnimView5.getArgbEvaluator().evaluate(fFloatValue, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((FormatAudioRecordAnimView) aUListenerS231S0100000_49.l0).getContext(), R.color.__res_0x7f060ebf)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((FormatAudioRecordAnimView) aUListenerS231S0100000_49.l0).getContext(), R.color.__res_0x7f060ebf)));
        Intrinsics.checkNotNull(objEvaluate5, "null cannot be cast to non-null type kotlin.Int");
        formatAudioRecordAnimView5.D = ((Integer) objEvaluate5).intValue();
        FormatAudioRecordAnimView formatAudioRecordAnimView6 = (FormatAudioRecordAnimView) aUListenerS231S0100000_49.l0;
        formatAudioRecordAnimView6.x1 = fFloatValue;
        float f = formatAudioRecordAnimView6.H;
        float f2 = formatAudioRecordAnimView6.N;
        formatAudioRecordAnimView6.f10597J = ((f - f2) * fFloatValue) + f2;
        float f3 = formatAudioRecordAnimView6.I;
        float f4 = formatAudioRecordAnimView6.f10598O;
        formatAudioRecordAnimView6.L = ((f3 - f4) * fFloatValue) + f4;
        formatAudioRecordAnimView6.L0 = (formatAudioRecordAnimView6.getCircleRadiusGray() * 0.5f * fFloatValue) + (((FormatAudioRecordAnimView) aUListenerS231S0100000_49.l0).getCircleRadiusGray() * 0.5f);
        ((FormatAudioRecordAnimView) aUListenerS231S0100000_49.l0).invalidate();
    }
}
