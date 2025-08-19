package Y;

import X.C1228620hy5;
import X.C922180Zzp;
import X.C933030aHK;
import X.C933040aHL;
import X.InterfaceC954850aqW;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.format.live.rips.interaction.FormatLiveInteractGestureDetectView;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.profile.p008enum.DressClickArea;
import com.bytedance.android.live.profile.ui.component.ProfileSkinCustomComponent;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.gestureguide.DuxGuestureGuideLottieAnimationView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.widget.barrage.PreviewLongPressGuideWidget;
import com.ss.android.ugc.aweme.xtab.newtab.util.GuideType;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public class ATListenerS628S0100000_22 implements View.OnTouchListener {
    public final int $t;
    public Object l0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.$t) {
            case 0:
                return onTouch$0(this, view, motionEvent);
            case 1:
                return onTouch$1(this, view, motionEvent);
            case 2:
                return onTouch$2(this, view, motionEvent);
            case 3:
                return onTouch$3(this, view, motionEvent);
            case 4:
                return onTouch$4(this, view, motionEvent);
            case 5:
                return onTouch$5(this, view, motionEvent);
            case 6:
                return onTouch$6(this, view, motionEvent);
            case 7:
                return onTouch$7(this, view, motionEvent);
            case 8:
                return onTouch$8(this, view, motionEvent);
            case 9:
                return onTouch$9(this, view, motionEvent);
            default:
                return false;
        }
    }

    public ATListenerS628S0100000_22(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final boolean onTouch$5(ATListenerS628S0100000_22 aTListenerS628S0100000_22, View view, MotionEvent motionEvent) {
        final PreviewLongPressGuideWidget previewLongPressGuideWidget = (PreviewLongPressGuideWidget) aTListenerS628S0100000_22.l0;
        ViewGroup viewGroup = previewLongPressGuideWidget.p;
        if (viewGroup != null) {
            TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.0a6A
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    previewLongPressGuideWidget.ui();
                }
            });
        }
        DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView = ((PreviewLongPressGuideWidget) aTListenerS628S0100000_22.l0).q;
        if (duxGuestureGuideLottieAnimationView != null) {
            duxGuestureGuideLottieAnimationView.cancelAnimation();
            return false;
        }
        return false;
    }

    public static final boolean onTouch$6(ATListenerS628S0100000_22 aTListenerS628S0100000_22, View view, MotionEvent motionEvent) {
        MutableLiveData<GuideType> mutableLiveData;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = ((C933040aHL) aTListenerS628S0100000_22.l0).LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.y) != null) {
            mutableLiveData.setValue(GuideType.DISCOVER_UNFOLD);
        }
        DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView = ((C933040aHL) aTListenerS628S0100000_22.l0).d;
        if (duxGuestureGuideLottieAnimationView != null) {
            duxGuestureGuideLottieAnimationView.cancelAnimation();
            return false;
        }
        return false;
    }

    public static final boolean onTouch$7(ATListenerS628S0100000_22 aTListenerS628S0100000_22, View view, MotionEvent motionEvent) {
        MutableLiveData<GuideType> mutableLiveData;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = ((C933040aHL) aTListenerS628S0100000_22.l0).LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.y) != null) {
            mutableLiveData.setValue(GuideType.SLIDE_MORE_LIVE);
        }
        DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView = ((C933040aHL) aTListenerS628S0100000_22.l0).d;
        if (duxGuestureGuideLottieAnimationView != null) {
            duxGuestureGuideLottieAnimationView.cancelAnimation();
            return false;
        }
        return false;
    }

    public static final boolean onTouch$8(ATListenerS628S0100000_22 aTListenerS628S0100000_22, View view, MotionEvent motionEvent) {
        MutableLiveData<GuideType> mutableLiveData;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = ((C933030aHK) aTListenerS628S0100000_22.l0).LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.y) != null) {
            mutableLiveData.setValue(GuideType.DISCOVER_UNFOLD);
        }
        DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView = ((C933030aHK) aTListenerS628S0100000_22.l0).d;
        if (duxGuestureGuideLottieAnimationView != null) {
            duxGuestureGuideLottieAnimationView.cancelAnimation();
            return false;
        }
        return false;
    }

    public static final boolean onTouch$9(ATListenerS628S0100000_22 aTListenerS628S0100000_22, View view, MotionEvent motionEvent) {
        MutableLiveData<GuideType> mutableLiveData;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = ((C933030aHK) aTListenerS628S0100000_22.l0).LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.y) != null) {
            mutableLiveData.setValue(GuideType.SLIDE_MORE_LIVE);
        }
        DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView = ((C933030aHK) aTListenerS628S0100000_22.l0).d;
        if (duxGuestureGuideLottieAnimationView != null) {
            duxGuestureGuideLottieAnimationView.cancelAnimation();
            return false;
        }
        return false;
    }

    public static final boolean onTouch$3(ATListenerS628S0100000_22 aTListenerS628S0100000_22, View v, MotionEvent event) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        return ((C1228620hy5) aTListenerS628S0100000_22.l0).LIZIZ(event.getX(), event.getY(), event.getAction(), "2");
    }

    public static final boolean onTouch$1(ATListenerS628S0100000_22 aTListenerS628S0100000_22, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            if (view.getX() + (view.getMeasuredWidth() / 2) > motionEvent.getX()) {
                ((ProfileSkinCustomComponent) aTListenerS628S0100000_22.l0).LIZ.LIZ().nl1(DressClickArea.BorderLeft);
            } else {
                ((ProfileSkinCustomComponent) aTListenerS628S0100000_22.l0).LIZ.LIZ().nl1(DressClickArea.BorderRight);
            }
        }
        return !((InterfaceC954850aqW) ((ProfileSkinCustomComponent) aTListenerS628S0100000_22.l0).LIZIZ.getValue()).aa0();
    }

    public static final boolean onTouch$4(ATListenerS628S0100000_22 aTListenerS628S0100000_22, View view, MotionEvent motionEvent) {
        Integer numValueOf;
        float rawX;
        if (motionEvent != null) {
            numValueOf = Integer.valueOf(motionEvent.getAction());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 0) {
                ((C922180Zzp) aTListenerS628S0100000_22.l0).LJFF = false;
            } else if (numValueOf != null && (numValueOf.intValue() == 3 || numValueOf.intValue() == 1)) {
                C922180Zzp c922180Zzp = (C922180Zzp) aTListenerS628S0100000_22.l0;
                View view2 = c922180Zzp.LIZJ;
                float rawY = 0.0f;
                if (motionEvent != null) {
                    rawX = motionEvent.getRawX();
                    rawY = motionEvent.getRawY();
                } else {
                    rawX = 0.0f;
                }
                c922180Zzp.getClass();
                Rect rect = new Rect();
                if (UIUtils.isViewVisible(view2)) {
                    if (view2 != null) {
                        view2.getGlobalVisibleRect(rect);
                    }
                    if (rect.contains((int) rawX, (int) rawY)) {
                        c922180Zzp.LJFF = true;
                        return false;
                    }
                }
            }
        }
        return false;
    }

    public static final boolean onTouch$0(ATListenerS628S0100000_22 aTListenerS628S0100000_22, View view, MotionEvent motionEvent) {
        Integer numValueOf;
        float f;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTouch: ");
        Float fValueOf = null;
        if (motionEvent != null) {
            numValueOf = Integer.valueOf(motionEvent.getAction());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(' ');
        if (motionEvent != null) {
            fValueOf = Float.valueOf(motionEvent.getX());
        }
        sb.append(fValueOf);
        ALogger.d("FormatLiveInteractGestureDetectView", StringBuilderCache.release(sb));
        if (motionEvent == null) {
            return false;
        }
        FormatLiveInteractGestureDetectView formatLiveInteractGestureDetectView = (FormatLiveInteractGestureDetectView) aTListenerS628S0100000_22.l0;
        if (formatLiveInteractGestureDetectView.f == 0.0f) {
            formatLiveInteractGestureDetectView.d = motionEvent.getY();
            ((FormatLiveInteractGestureDetectView) aTListenerS628S0100000_22.l0).c = motionEvent.getX();
            ((FormatLiveInteractGestureDetectView) aTListenerS628S0100000_22.l0).e = System.currentTimeMillis();
        } else {
            float x = motionEvent.getX();
            motionEvent.getY();
            float f2 = ((FormatLiveInteractGestureDetectView) aTListenerS628S0100000_22.l0).f;
            ConstraintLayout constraintLayout = formatLiveInteractGestureDetectView.a;
            if (constraintLayout != null) {
                float f3 = x - f2;
                float width = constraintLayout.getWidth();
                if ((constraintLayout.getX() != 0.0f || f3 >= 0.0f) && (constraintLayout.getX() != width || f3 <= 0.0f)) {
                    float fMin = Math.min(Math.max(0.0f, constraintLayout.getX() + f3), width);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onAudienceScroll, newX: ");
                    sb2.append(fMin);
                    sb2.append(", diff: ");
                    sb2.append(f3);
                    ALogger.i("FormatLiveInteractGestureDetectView", StringBuilderCache.release(sb2));
                    constraintLayout.setX(fMin);
                }
            }
        }
        ((FormatLiveInteractGestureDetectView) aTListenerS628S0100000_22.l0).f = motionEvent.getX();
        ((FormatLiveInteractGestureDetectView) aTListenerS628S0100000_22.l0).g = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 1 || action == 3) {
            long jCurrentTimeMillis = System.currentTimeMillis() - ((FormatLiveInteractGestureDetectView) aTListenerS628S0100000_22.l0).e;
            float x2 = motionEvent.getX();
            FormatLiveInteractGestureDetectView formatLiveInteractGestureDetectView2 = (FormatLiveInteractGestureDetectView) aTListenerS628S0100000_22.l0;
            float f4 = x2 - formatLiveInteractGestureDetectView2.c;
            formatLiveInteractGestureDetectView2.f = 0.0f;
            formatLiveInteractGestureDetectView2.g = 0.0f;
            formatLiveInteractGestureDetectView2.c = 0.0f;
            formatLiveInteractGestureDetectView2.d = 0.0f;
            if (jCurrentTimeMillis > 0) {
                f = (f4 / jCurrentTimeMillis) * 1000;
            } else {
                f = 0.0f;
            }
            formatLiveInteractGestureDetectView2.getClass();
            ALogger.i("FormatLiveInteractGestureDetectView", "onAudienceUp");
            ConstraintLayout constraintLayout2 = formatLiveInteractGestureDetectView2.a;
            if (constraintLayout2 != null) {
                if (constraintLayout2.getX() >= constraintLayout2.getWidth() / 2.0f) {
                    formatLiveInteractGestureDetectView2.D1(200.0f, 0.0f);
                } else {
                    formatLiveInteractGestureDetectView2.D1(-1.0f, 0.0f);
                }
                if (Math.abs(f) > 1000.0f) {
                    if (f > 0.0f) {
                        formatLiveInteractGestureDetectView2.D1(200.0f, 0.0f);
                        return true;
                    }
                    formatLiveInteractGestureDetectView2.D1(-1.0f, 0.0f);
                    return true;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01b6  */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.util.HashMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.bytedance.android.livesdk.log.MiddlewareLiveLogger] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean onTouch$2(Y.ATListenerS628S0100000_22 r14, android.view.View r15, android.view.MotionEvent r16) {
        /*
            Method dump skipped, instructions count: 461
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ATListenerS628S0100000_22.onTouch$2(Y.ATListenerS628S0100000_22, android.view.View, android.view.MotionEvent):boolean");
    }
}
