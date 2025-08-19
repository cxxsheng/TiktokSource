package Y;

import X.C08YX;
import X.C1373620ljx;
import X.C693620R2n;
import X.InterfaceC2155808Px;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.pop.BigEmojiPopHelper;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.pop.PopHelper;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewGestureWidget;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.view.HotSearchCommentHeaderNewView;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes45.dex */
public class ATListenerS615S0100000_4 implements View.OnTouchListener {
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
            case 10:
                return onTouch$10(this, view, motionEvent);
            case 11:
                return onTouch$11(this, view, motionEvent);
            case 12:
                return onTouch$12(this, view, motionEvent);
            default:
                return false;
        }
    }

    public ATListenerS615S0100000_4(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final boolean onTouch$10(ATListenerS615S0100000_4 aTListenerS615S0100000_4, View view, MotionEvent motionEvent) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) aTListenerS615S0100000_4.l0, view);
        return true;
    }

    public static final boolean onTouch$11(ATListenerS615S0100000_4 aTListenerS615S0100000_4, View view, MotionEvent motionEvent) {
        InterfaceC2155808Px interfaceC2155808Px = ((C1373620ljx) aTListenerS615S0100000_4.l0).LIZ;
        Intrinsics.checkNotNull(motionEvent);
        return interfaceC2155808Px.LIZ(motionEvent);
    }

    public static final boolean onTouch$8(ATListenerS615S0100000_4 aTListenerS615S0100000_4, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            ((HotSearchCommentHeaderNewView) aTListenerS615S0100000_4.l0).LJ();
        }
        return true;
    }

    public static final boolean onTouch$7(ATListenerS615S0100000_4 aTListenerS615S0100000_4, View view, MotionEvent motionEvent) {
        Integer numValueOf;
        if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null && numValueOf.intValue() == 1) {
            ((LivePreviewGestureWidget) aTListenerS615S0100000_4.l0).y = motionEvent;
            return false;
        }
        return false;
    }

    public static final boolean onTouch$0(ATListenerS615S0100000_4 aTListenerS615S0100000_4, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            ((TextView) aTListenerS615S0100000_4.l0).setAlpha(1.0f);
            return false;
        }
        ((TextView) aTListenerS615S0100000_4.l0).setAlpha(0.75f);
        return false;
    }

    public static final boolean onTouch$1(ATListenerS615S0100000_4 aTListenerS615S0100000_4, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            ((TextView) aTListenerS615S0100000_4.l0).setAlpha(1.0f);
            return false;
        }
        ((TextView) aTListenerS615S0100000_4.l0).setAlpha(0.75f);
        return false;
    }

    public static final boolean onTouch$2(ATListenerS615S0100000_4 aTListenerS615S0100000_4, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            ((View) aTListenerS615S0100000_4.l0).setAlpha(1.0f);
            return false;
        }
        ((View) aTListenerS615S0100000_4.l0).setAlpha(0.5f);
        return false;
    }

    public static final boolean onTouch$3(ATListenerS615S0100000_4 aTListenerS615S0100000_4, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            ((View) aTListenerS615S0100000_4.l0).setAlpha(1.0f);
            return false;
        }
        ((View) aTListenerS615S0100000_4.l0).setAlpha(0.5f);
        return false;
    }

    public static final boolean onTouch$9(ATListenerS615S0100000_4 aTListenerS615S0100000_4, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            ((ImageView) aTListenerS615S0100000_4.l0).setPadding(UnitUtils.dp2px(5.0d), UnitUtils.dp2px(5.0d), UnitUtils.dp2px(5.0d), UnitUtils.dp2px(5.0d));
            return false;
        }
        ((ImageView) aTListenerS615S0100000_4.l0).setPadding(UnitUtils.dp2px(4.0d), UnitUtils.dp2px(4.0d), UnitUtils.dp2px(4.0d), UnitUtils.dp2px(4.0d));
        return false;
    }

    public static final boolean onTouch$12(ATListenerS615S0100000_4 aTListenerS615S0100000_4, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            View view2 = null;
            if (action != 1) {
                if (action == 2) {
                    float rawY = motionEvent.getRawY();
                    C693620R2n c693620R2n = (C693620R2n) aTListenerS615S0100000_4.l0;
                    float f = rawY - c693620R2n.h;
                    View view3 = c693620R2n.d;
                    if (view3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("settingPanel");
                        view3 = null;
                    }
                    if (view3.getTranslationY() + f < 0.0f) {
                        View view4 = ((C693620R2n) aTListenerS615S0100000_4.l0).d;
                        if (view4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("settingPanel");
                        } else {
                            view2 = view4;
                        }
                        view2.setTranslationY(0.0f);
                    } else {
                        View view5 = ((C693620R2n) aTListenerS615S0100000_4.l0).d;
                        if (view5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("settingPanel");
                        } else {
                            view2 = view5;
                        }
                        view2.setTranslationY(view2.getTranslationY() + f);
                    }
                    ((C693620R2n) aTListenerS615S0100000_4.l0).h = motionEvent.getRawY();
                }
                return true;
            }
            View view6 = ((C693620R2n) aTListenerS615S0100000_4.l0).d;
            if (view6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingPanel");
                view6 = null;
            }
            float translationY = view6.getTranslationY();
            View view7 = ((C693620R2n) aTListenerS615S0100000_4.l0).d;
            if (view7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingPanel");
                view7 = null;
            }
            if (translationY > view7.getHeight() / 4) {
                ((C693620R2n) aTListenerS615S0100000_4.l0).LLJJIJIIJIL().z0();
                return true;
            }
            View view8 = ((C693620R2n) aTListenerS615S0100000_4.l0).d;
            if (view8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingPanel");
                view8 = null;
            }
            float[] fArr = new float[2];
            View view9 = ((C693620R2n) aTListenerS615S0100000_4.l0).d;
            if (view9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingPanel");
            } else {
                view2 = view9;
            }
            fArr[0] = view2.getTranslationY();
            fArr[1] = 0.0f;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view8, "translationY", fArr);
            objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
            objectAnimatorOfFloat.setDuration(250L);
            objectAnimatorOfFloat.start();
            return true;
        }
        ((C693620R2n) aTListenerS615S0100000_4.l0).h = motionEvent.getRawY();
        return true;
    }

    public static final boolean onTouch$4(ATListenerS615S0100000_4 aTListenerS615S0100000_4, View view, MotionEvent motionEvent) throws JSONException {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                ((C08YX) aTListenerS615S0100000_4.l0).setMotionUpX(motionEvent.getRawX());
                ((C08YX) aTListenerS615S0100000_4.l0).setMotionUpY(motionEvent.getRawY());
                if (((C08YX) aTListenerS615S0100000_4.l0).getMotionDownX() == ((C08YX) aTListenerS615S0100000_4.l0).getMotionUpX() && ((C08YX) aTListenerS615S0100000_4.l0).getMotionDownY() == ((C08YX) aTListenerS615S0100000_4.l0).getMotionUpY()) {
                    MutableLiveData mutableLiveDataLJJJJZI = ((C08YX) aTListenerS615S0100000_4.l0).getDataCenter().LJJJJZI(1, "click_header_image");
                    JSONObject jSONObject = new JSONObject();
                    C08YX c08yx = (C08YX) aTListenerS615S0100000_4.l0;
                    jSONObject.put("rawX", Float.valueOf(c08yx.getMotionUpX()));
                    jSONObject.put("rawY", Float.valueOf(c08yx.getMotionUpY()));
                    mutableLiveDataLJJJJZI.setValue(jSONObject);
                }
            }
            return true;
        }
        ((C08YX) aTListenerS615S0100000_4.l0).setMotionDownX(motionEvent.getRawX());
        ((C08YX) aTListenerS615S0100000_4.l0).setMotionDownY(motionEvent.getRawY());
        return true;
    }

    public static final boolean onTouch$5(ATListenerS615S0100000_4 aTListenerS615S0100000_4, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return true;
            }
            if (System.currentTimeMillis() - ((BigEmojiPopHelper) aTListenerS615S0100000_4.l0).LJIILJJIL < 300) {
                view.performClick();
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(((BigEmojiPopHelper) aTListenerS615S0100000_4.l0).LJIIIZ(), "alpha", 0.5f, 1.0f);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(((BigEmojiPopHelper) aTListenerS615S0100000_4.l0).LJFF(), "alpha", 0.45f, 1.0f);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            animatorSet.setDuration(100L);
            animatorSet.start();
            return true;
        }
        ((BigEmojiPopHelper) aTListenerS615S0100000_4.l0).LJIILJJIL = System.currentTimeMillis();
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(((BigEmojiPopHelper) aTListenerS615S0100000_4.l0).LJIIIZ(), "alpha", 1.0f, 0.5f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat3, "ofFloat(...)");
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(((BigEmojiPopHelper) aTListenerS615S0100000_4.l0).LJFF(), "alpha", 1.0f, 0.45f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat4, "ofFloat(...)");
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        animatorSet2.setDuration(100L);
        animatorSet2.start();
        return true;
    }

    public static final boolean onTouch$6(ATListenerS615S0100000_4 aTListenerS615S0100000_4, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return true;
            }
            if (System.currentTimeMillis() - ((PopHelper) aTListenerS615S0100000_4.l0).LJIILJJIL < 300) {
                view.performClick();
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(((PopHelper) aTListenerS615S0100000_4.l0).LJIIJ(), "alpha", 0.5f, 1.0f);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(((PopHelper) aTListenerS615S0100000_4.l0).LJI(), "alpha", 0.45f, 1.0f);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            animatorSet.setDuration(100L);
            animatorSet.start();
            return true;
        }
        ((PopHelper) aTListenerS615S0100000_4.l0).LJIILJJIL = System.currentTimeMillis();
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(((PopHelper) aTListenerS615S0100000_4.l0).LJIIJ(), "alpha", 1.0f, 0.5f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat3, "ofFloat(...)");
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(((PopHelper) aTListenerS615S0100000_4.l0).LJI(), "alpha", 1.0f, 0.45f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat4, "ofFloat(...)");
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        animatorSet2.setDuration(100L);
        animatorSet2.start();
        return true;
    }
}
