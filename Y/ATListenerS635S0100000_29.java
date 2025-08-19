package Y;

import X.AbstractC1368080lb1;
import X.C1359650lNQ;
import X.C1363710lTy;
import X.C1366840lZ1;
import X.C1368090lb2;
import X.C1372480li7;
import X.C1375450lmu;
import X.C1390310mAs;
import X.C1399250mPI;
import X.C14B9;
import X.C17K7;
import X.C2182241ALz;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LiveData;
import com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui.ScreenLiveSearchPkFragment;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.closefriends.audio.wave.ui.AudioWaveProgressView;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.longpress.MomentLongPressBasePresenter;
import com.ss.android.ugc.aweme.dsp.publish.PublishLunaMusicAnchorSelectFragment;
import com.ss.android.ugc.aweme.feed.ui.DisLikeAwemeLayout;
import com.ss.android.ugc.aweme.player.sdk.api.PlayerCommand;
import com.ss.android.ugc.aweme.playlet.experiment.PlayletTabSwitchCardTypeExp;
import com.ss.android.ugc.aweme.playlet.tab.PlayletTabContainerFragment;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.tools.infini.adjust.InfiniAdjustmentScene;
import com.ss.android.ugc.aweme.tools.infini.erase.EditEraseScene;
import com.ss.android.ugc.aweme.tools.infini.erase.ui.AIEraseTouchView;
import com.ss.android.ugc.aweme.tools.infini.filter.feature.ui.FilterUIScene;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleScene;
import com.ss.android.ugc.aweme.tools.infini.thumb.widget.ui.InfiniThumbnailContainer;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public class ATListenerS635S0100000_29 implements View.OnTouchListener {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ boolean onTouch$11(ATListenerS635S0100000_29 aTListenerS635S0100000_29, View view, MotionEvent motionEvent) {
        return ((Boolean) ((Function2) aTListenerS635S0100000_29.l0).invoke(view, motionEvent)).booleanValue();
    }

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
            case 10:
                return onTouch$10(this, view, motionEvent);
            case 11:
                return onTouch$11(this, view, motionEvent);
            case 12:
                return onTouch$12(this, view, motionEvent);
            case 13:
                return onTouch$13(this, view, motionEvent);
            case 14:
                return onTouch$14(this, view, motionEvent);
            case 15:
                return onTouch$15(this, view, motionEvent);
            case 16:
                return onTouch$16(this, view, motionEvent);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return onTouch$17(this, view, motionEvent);
            case 18:
                return onTouch$18(this, view, motionEvent);
            case 19:
                return onTouch$19(this, view, motionEvent);
            case 20:
                return onTouch$20(this, view, motionEvent);
            case 21:
                return onTouch$21(this, view, motionEvent);
            default:
                return false;
        }
    }

    public ATListenerS635S0100000_29(Function2 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public ATListenerS635S0100000_29(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final boolean onTouch$21(ATListenerS635S0100000_29 aTListenerS635S0100000_29, View view, MotionEvent motionEvent) {
        ((AudioWaveProgressView) aTListenerS635S0100000_29.l0).getListener();
        return false;
    }

    public static final boolean onTouch$13(ATListenerS635S0100000_29 aTListenerS635S0100000_29, View view, MotionEvent motionEvent) {
        Function1<MotionEvent, Boolean> function1 = ((C1390310mAs) aTListenerS635S0100000_29.l0).getUiActions().LIZJ;
        Intrinsics.checkNotNull(motionEvent);
        return function1.invoke(motionEvent).booleanValue();
    }

    public static final boolean onTouch$18(ATListenerS635S0100000_29 aTListenerS635S0100000_29, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0 && action != 2) {
            return false;
        }
        ((InfiniThumbnailContainer) aTListenerS635S0100000_29.l0).setTouchByUser(true);
        return false;
    }

    public static final boolean onTouch$19(ATListenerS635S0100000_29 aTListenerS635S0100000_29, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            ((C1359650lNQ) aTListenerS635S0100000_29.l0).LJIJI.getClass();
            ((C1359650lNQ) aTListenerS635S0100000_29.l0).LJI();
            return false;
        }
        return false;
    }

    public static final boolean onTouch$5(ATListenerS635S0100000_29 aTListenerS635S0100000_29, View view, MotionEvent motionEvent) {
        EditText editText;
        if (motionEvent.getActionMasked() == 1 && (editText = ((PublishLunaMusicAnchorSelectFragment) aTListenerS635S0100000_29.l0).o) != null) {
            editText.setCursorVisible(true);
            return false;
        }
        return false;
    }

    public static final boolean onTouch$6(ATListenerS635S0100000_29 aTListenerS635S0100000_29, View view, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            PublishLunaMusicAnchorSelectFragment publishLunaMusicAnchorSelectFragment = (PublishLunaMusicAnchorSelectFragment) aTListenerS635S0100000_29.l0;
            EditText editText = publishLunaMusicAnchorSelectFragment.o;
            if (editText != null) {
                editText.setCursorVisible(false);
            }
            KeyboardUtils.dismissKeyboard(publishLunaMusicAnchorSelectFragment.o);
            return true;
        }
        return true;
    }

    public static final boolean onTouch$8(ATListenerS635S0100000_29 aTListenerS635S0100000_29, View view, MotionEvent motionEvent) {
        ((LiveData) C1375450lmu.LIZIZ(((C1366840lZ1) aTListenerS635S0100000_29.l0).getActivity()).d.getValue()).setValue(Boolean.TRUE);
        return false;
    }

    public static final boolean onTouch$1(ATListenerS635S0100000_29 aTListenerS635S0100000_29, View view, MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 1) {
            ((ScreenLiveSearchPkFragment) aTListenerS635S0100000_29.l0).CV();
            T t2 = ((ScreenLiveSearchPkFragment) aTListenerS635S0100000_29.l0).e;
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.bgbroadcast.game.link.presenter.ScreenLiveLinkSearchPresenter");
            ((C17K7) t2).LJIIIZ();
            EditText editText = ((ScreenLiveSearchPkFragment) aTListenerS635S0100000_29.l0).j;
            if (editText != null) {
                editText.setCursorVisible(true);
            }
        }
        return false;
    }

    public static final boolean onTouch$10(ATListenerS635S0100000_29 aTListenerS635S0100000_29, View view, MotionEvent motionEvent) {
        Integer numValueOf;
        if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
            if (numValueOf.intValue() == 0 || numValueOf.intValue() == 2 || numValueOf.intValue() == 1) {
                ((C2182241ALz) aTListenerS635S0100000_29.l0).D = System.currentTimeMillis();
                return false;
            }
            return false;
        }
        return false;
    }

    public static final boolean onTouch$12(ATListenerS635S0100000_29 aTListenerS635S0100000_29, View view, MotionEvent motionEvent) {
        if (motionEvent != null && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            ((InfiniAdjustmentScene) aTListenerS635S0100000_29.l0).getUiActions().LJIIIZ.invoke(new AbstractC1368080lb1() { // from class: X.0lb0
            });
            return true;
        }
        ((InfiniAdjustmentScene) aTListenerS635S0100000_29.l0).getUiActions().LJIIIZ.invoke(C1368090lb2.LIZ);
        return true;
    }

    public static final boolean onTouch$16(ATListenerS635S0100000_29 aTListenerS635S0100000_29, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return true;
            }
            ((FilterUIScene) aTListenerS635S0100000_29.l0).getUiActions().LJIILJJIL.invoke();
            return true;
        }
        ((FilterUIScene) aTListenerS635S0100000_29.l0).getUiActions().LJIILIIL.invoke();
        return true;
    }

    public static final boolean onTouch$17(ATListenerS635S0100000_29 aTListenerS635S0100000_29, View view, MotionEvent motionEvent) {
        LinearLayout linearLayout = ((NewInfiniSubtitleScene) aTListenerS635S0100000_29.l0).f13513X;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editSingleSubtitleLayout");
            linearLayout = null;
        }
        if (linearLayout.getVisibility() != 0) {
            return false;
        }
        ((NewInfiniSubtitleScene) aTListenerS635S0100000_29.l0).LLLLLZ(false);
        ((NewInfiniSubtitleScene) aTListenerS635S0100000_29.l0).LLLIZZ();
        return true;
    }

    public static final boolean onTouch$2(ATListenerS635S0100000_29 aTListenerS635S0100000_29, View view, MotionEvent motionEvent) {
        Integer numValueOf;
        C1399250mPI c1399250mPI = (C1399250mPI) aTListenerS635S0100000_29.l0;
        if (!c1399250mPI.u) {
            return false;
        }
        c1399250mPI.u = false;
        if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getActionMasked())) != null && (numValueOf.intValue() == 1 || numValueOf.intValue() == 3)) {
            C1399250mPI c1399250mPI2 = (C1399250mPI) aTListenerS635S0100000_29.l0;
            motionEvent.getX();
            motionEvent.getY();
            c1399250mPI2.c0();
        }
        return false;
    }

    public static final boolean onTouch$20(ATListenerS635S0100000_29 aTListenerS635S0100000_29, View view, MotionEvent motionEvent) {
        ((C1363710lTy) aTListenerS635S0100000_29.l0).getClass();
        if (motionEvent.getAction() == 0) {
            C1363710lTy.LLLLIL(view, 0.92f, 100);
            return false;
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            return false;
        }
        C1363710lTy.LLLLIL(view, 1.0f, 60);
        return false;
    }

    public static final boolean onTouch$3(ATListenerS635S0100000_29 aTListenerS635S0100000_29, View view, MotionEvent motionEvent) {
        Integer numValueOf;
        MomentLongPressBasePresenter momentLongPressBasePresenter = (MomentLongPressBasePresenter) aTListenerS635S0100000_29.l0;
        if (!momentLongPressBasePresenter.u) {
            return false;
        }
        momentLongPressBasePresenter.u = false;
        if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getActionMasked())) != null && (numValueOf.intValue() == 1 || numValueOf.intValue() == 3)) {
            MomentLongPressBasePresenter momentLongPressBasePresenter2 = (MomentLongPressBasePresenter) aTListenerS635S0100000_29.l0;
            motionEvent.getX();
            motionEvent.getY();
            momentLongPressBasePresenter2.c0();
        }
        return false;
    }

    public static final boolean onTouch$7(ATListenerS635S0100000_29 aTListenerS635S0100000_29, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(((DisLikeAwemeLayout) aTListenerS635S0100000_29.l0).l, "alpha", 1.0f, 0.75f);
            objectAnimatorOfFloat.setDuration(150L);
            objectAnimatorOfFloat.start();
            return false;
        }
        return false;
    }

    public static final boolean onTouch$0(ATListenerS635S0100000_29 aTListenerS635S0100000_29, View view, MotionEvent motionEvent) {
        int iIntValue;
        Integer num;
        C14B9 c14b9 = (C14B9) aTListenerS635S0100000_29.l0;
        ViewGroup viewGroup = c14b9.G;
        if (viewGroup == null || viewGroup.getParent() == null) {
            return false;
        }
        IPlayerManager iPlayerManager = c14b9.E;
        if (iPlayerManager != null && (num = (Integer) iPlayerManager.execCommand(PlayerCommand.Getter.PlayTimeSync.INSTANCE)) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        IPlayerManager iPlayerManager2 = c14b9.E;
        if (iPlayerManager2 != null && iPlayerManager2.isPlaying()) {
            iIntValue += CameraPositionSearchWaitTime.DEFAULT;
        }
        List<Pair<Integer, Integer>> list = c14b9.C;
        if (list == null) {
            return false;
        }
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            int iIntValue2 = ((Number) pair.getFirst()).intValue();
            if (iIntValue <= ((Number) pair.getSecond()).intValue() && iIntValue2 <= iIntValue) {
                return true;
            }
        }
        return false;
    }

    public static final boolean onTouch$14(ATListenerS635S0100000_29 aTListenerS635S0100000_29, View view, MotionEvent motionEvent) {
        if (motionEvent != null) {
            if (motionEvent.getAction() == 0) {
                ((C1390310mAs) aTListenerS635S0100000_29.l0).getUiActions().LIZLLL.invoke(Boolean.FALSE);
                FrameLayout frameLayout = ((C1390310mAs) aTListenerS635S0100000_29.l0).j;
                if (frameLayout != null) {
                    frameLayout.setVisibility(0);
                }
            } else if (motionEvent.getAction() == 1) {
                ((C1390310mAs) aTListenerS635S0100000_29.l0).getUiActions().LIZLLL.invoke(Boolean.TRUE);
                FrameLayout frameLayout2 = ((C1390310mAs) aTListenerS635S0100000_29.l0).j;
                if (frameLayout2 != null) {
                    frameLayout2.setVisibility(8);
                    return false;
                }
            }
        }
        return false;
    }

    public static final boolean onTouch$15(ATListenerS635S0100000_29 aTListenerS635S0100000_29, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return true;
            }
            view.setAlpha(1.0f);
            AIEraseTouchView aIEraseTouchView = ((EditEraseScene) aTListenerS635S0100000_29.l0).i;
            if (aIEraseTouchView != null) {
                aIEraseTouchView.setIsDrawFakePreview(false);
            }
            ((EditEraseScene) aTListenerS635S0100000_29.l0).LLJJIJIL(true, true);
            return true;
        }
        ((EditEraseScene) aTListenerS635S0100000_29.l0).getUiActions().LJIIIIZZ.invoke();
        view.setAlpha(0.4f);
        AIEraseTouchView aIEraseTouchView2 = ((EditEraseScene) aTListenerS635S0100000_29.l0).i;
        if (aIEraseTouchView2 != null) {
            aIEraseTouchView2.setIsDrawFakePreview(true);
        }
        ((EditEraseScene) aTListenerS635S0100000_29.l0).LLJJIJIL(false, true);
        return true;
    }

    public static final boolean onTouch$4(ATListenerS635S0100000_29 aTListenerS635S0100000_29, View view, MotionEvent motionEvent) {
        if (view.getTag() != null) {
            Object tag = view.getTag();
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Boolean");
            if (!((Boolean) tag).booleanValue()) {
                return false;
            }
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            C1372480li7 c1372480li7 = (C1372480li7) aTListenerS635S0100000_29.l0;
            Intrinsics.checkNotNull(view);
            c1372480li7.getClass();
            C1372480li7.LIZ(view, false);
            return false;
        }
        C1372480li7 c1372480li72 = (C1372480li7) aTListenerS635S0100000_29.l0;
        Intrinsics.checkNotNull(view);
        c1372480li72.getClass();
        C1372480li7.LIZ(view, true);
        return false;
    }

    public static final boolean onTouch$9(ATListenerS635S0100000_29 aTListenerS635S0100000_29, View view, MotionEvent motionEvent) {
        PlayletTabContainerFragment playletTabContainerFragment = (PlayletTabContainerFragment) aTListenerS635S0100000_29.l0;
        if (!playletTabContainerFragment.r) {
            return false;
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(playletTabContainerFragment.v, "translationY", playletTabContainerFragment.HV(), 0.0f).setDuration(300L);
        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
        final PlayletTabContainerFragment playletTabContainerFragment2 = (PlayletTabContainerFragment) aTListenerS635S0100000_29.l0;
        TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.0lXE
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                playletTabContainerFragment2.EV(false);
            }
        });
        duration.start();
        if (PlayletTabSwitchCardTypeExp.LIZ()) {
            PlayletTabContainerFragment playletTabContainerFragment3 = (PlayletTabContainerFragment) aTListenerS635S0100000_29.l0;
            ObjectAnimator duration2 = ObjectAnimator.ofFloat(playletTabContainerFragment3.f11651t, "translationY", playletTabContainerFragment3.HV(), 0.0f).setDuration(300L);
            Intrinsics.checkNotNullExpressionValue(duration2, "setDuration(...)");
            final PlayletTabContainerFragment playletTabContainerFragment4 = (PlayletTabContainerFragment) aTListenerS635S0100000_29.l0;
            TimonTransmit.android_animation_Animator_addListener(duration2, new AnimatorListenerAdapter() { // from class: X.0lXD
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    View view2 = playletTabContainerFragment4.f11651t;
                    if (view2 != null) {
                        view2.setVisibility(8);
                    }
                }
            });
            duration2.start();
        }
        return true;
    }
}
