package com.bytedance.android.live.core.anim;

import Y.AUListenerS126S1100000_15;
import Y.AUListenerS22S0100100_15;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.view.View;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.liveinteract.ResCacheOpt;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class LiveDegradeFpsAnimator extends ValueAnimator {
    public long mFpsConfig;
    public ValueAnimator.AnimatorUpdateListener mMainUpdateListener = new AUListenerS22S0100100_15(this, 0);
    public ArrayList<ValueAnimator.AnimatorUpdateListener> mUpdateListeners;

    @Override // android.animation.ValueAnimator
    public void removeAllUpdateListeners() {
        super.removeAllUpdateListeners();
        ArrayList<ValueAnimator.AnimatorUpdateListener> arrayList = this.mUpdateListeners;
        if (arrayList == null) {
            return;
        }
        arrayList.clear();
        this.mUpdateListeners = null;
    }

    public LiveDegradeFpsAnimator() {
        this.mFpsConfig = 1L;
        if (((Integer) ResCacheOpt.LIZIZ(LiveInfraSettingKeys.LIVE_ANIMATOR_DEGRADE_FPS_OPT)).intValue() > 0) {
            this.mFpsConfig = ((Integer) ResCacheOpt.LIZIZ(r1)).intValue();
        }
    }

    public LiveDegradeFpsAnimator setFpsConfig(int i) {
        if (i > 0) {
            this.mFpsConfig = i;
        }
        return this;
    }

    public static LiveDegradeFpsAnimator ofFloat(float... fArr) {
        LiveDegradeFpsAnimator liveDegradeFpsAnimator = new LiveDegradeFpsAnimator();
        liveDegradeFpsAnimator.setFloatValues(fArr);
        return liveDegradeFpsAnimator;
    }

    public static LiveDegradeFpsAnimator ofInt(int... iArr) {
        LiveDegradeFpsAnimator liveDegradeFpsAnimator = new LiveDegradeFpsAnimator();
        liveDegradeFpsAnimator.setIntValues(iArr);
        return liveDegradeFpsAnimator;
    }

    @Override // android.animation.ValueAnimator
    public void addUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        if (this.mUpdateListeners == null) {
            this.mUpdateListeners = new ArrayList<>();
            super.addUpdateListener(this.mMainUpdateListener);
        }
        this.mUpdateListeners.add(animatorUpdateListener);
    }

    @Override // android.animation.ValueAnimator
    public void removeUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        ArrayList<ValueAnimator.AnimatorUpdateListener> arrayList = this.mUpdateListeners;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(animatorUpdateListener);
        if (this.mUpdateListeners.size() == 0) {
            super.removeUpdateListener(this.mMainUpdateListener);
            this.mUpdateListeners = null;
        }
    }

    public static LiveDegradeFpsAnimator ofObject(TypeEvaluator typeEvaluator, Object... objArr) {
        LiveDegradeFpsAnimator liveDegradeFpsAnimator = new LiveDegradeFpsAnimator();
        liveDegradeFpsAnimator.setObjectValues(objArr);
        liveDegradeFpsAnimator.setEvaluator(typeEvaluator);
        return liveDegradeFpsAnimator;
    }

    public static /* synthetic */ void lambda$ofFloat$0(View view, String str, ValueAnimator valueAnimator) {
        callMethod(view, str, ((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static LiveDegradeFpsAnimator ofFloat(View view, String str, float... fArr) {
        LiveDegradeFpsAnimator liveDegradeFpsAnimator = new LiveDegradeFpsAnimator();
        liveDegradeFpsAnimator.setFloatValues(fArr);
        liveDegradeFpsAnimator.addUpdateListener(new AUListenerS126S1100000_15(view, str, 1));
        return liveDegradeFpsAnimator;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static void callMethod(View view, String str, float f) {
        if (view == null) {
        }
        str.getClass();
        switch (str.hashCode()) {
            case -1225497657:
                if (str.equals("translationX")) {
                    view.setTranslationX(f);
                    break;
                }
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    view.setTranslationY(f);
                    break;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    view.setScaleX(f);
                    break;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    view.setScaleY(f);
                    break;
                }
                break;
            case -40300674:
                if (str.equals("rotation")) {
                    view.setRotation(f);
                    break;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    view.setAlpha(f);
                    break;
                }
                break;
        }
    }
}
