package com.airbnb.lottie;

import X.AbstractC2368431Hgk;
import X.C0XNL;
import X.C14TM;
import X.C1902780zVR;
import X.C1904000zXP;
import X.C1HXK;
import X.C2367371Hf2;
import X.C2368161HgJ;
import X.C2368291HgW;
import X.C2368311HgY;
import X.C2368341Hgb;
import X.C2368391Hgg;
import X.C2368421Hgj;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.JsonReader;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieTask;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.value.LottieFrameInfo;
import com.airbnb.lottie.value.LottieValueCallback;
import com.airbnb.lottie.value.SimpleLottieValueCallback;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.io.InterruptedIOException;
import java.io.StringReader;
import java.lang.ref.WeakReference;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.ClosedChannelException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes49.dex */
public class LottieAnimationView extends AppCompatImageView {
    public static final CacheStrategy DEFAULT_CACHE_STRATEGY = CacheStrategy.Weak;
    public String animationName;
    public int animationResId;
    public boolean autoPlay;
    public int buildDrawingCacheDepth;
    public LottieComposition composition;
    public LottieTask compositionTask;
    public CacheStrategy defaultCacheStrategy;
    public boolean disableOptInit;
    public final LottieListener<Throwable> failureListener;
    public boolean forceMarkViewShown;
    public boolean hasSetUseHardwareLayer;
    public boolean isAssetLazyLoadEnable;
    public boolean isInitialized;
    public AbstractC2368431Hgk<?, LottieTask<LottieComposition>> lazyRes;
    public final LottieListener<LottieComposition> loadedListener;
    public final LottieDrawable lottieDrawable;
    public final Set<LottieOnCompositionLoadedListener> lottieOnCompositionLoadedListeners;
    public final C2368291HgW mIDCard;
    public final Runnable playAction;
    public boolean playActionInQueue;
    public boolean playAnimationWhenDrawableNotThisLottie;
    public boolean playAnimationWhenShown;
    public RenderMode renderMode;
    public int reportTime;
    public boolean resumeAnimationWhenDrawableNotThisLottie;
    public boolean useHardwareLayer;
    public boolean wasAnimatingWhenDetached;
    public boolean wasAnimatingWhenNotShown;

    public enum CacheStrategy {
        None,
        Weak,
        Strong
    }

    public boolean com_airbnb_lottie_LottieAnimationView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public void disableOptInit() {
        this.disableOptInit = true;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        com_airbnb_lottie_LottieAnimationView_com_ss_android_ugc_aweme_lancet_LottieTaskLancet_onRestoreInstanceState(this, parcelable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_airbnb_lottie_LottieAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public void setDrawFpsTracerOutputListener(C1HXK c1hxk) {
    }

    public void startDrawFpsTracer() {
    }

    public void stopDrawFpsTracer() {
    }

    public String getAnimationName() {
        return this.animationName;
    }

    public LottieComposition getComposition() {
        return this.composition;
    }

    public boolean getUseHardwareAcceleration() {
        return this.useHardwareLayer;
    }

    public void onAsyncDrawEnableChanged() {
        enableOrDisableHardwareLayer();
    }

    private boolean isLottieAttachedToWindow() {
        return isAttachedToWindow();
    }

    public void disableExtraScaleModeInFitXY() {
        this.lottieDrawable.disableExtraScaleModeInFitXY();
    }

    public int getFrame() {
        return this.lottieDrawable.getFrame();
    }

    public String getImageAssetsFolder() {
        return this.lottieDrawable.getImageAssetsFolder();
    }

    public float getMaxFrame() {
        return this.lottieDrawable.getMaxFrame();
    }

    public float getMinFrame() {
        return this.lottieDrawable.getMinFrame();
    }

    public PerformanceTracker getPerformanceTracker() {
        return this.lottieDrawable.getPerformanceTracker();
    }

    public float getProgress() {
        return this.lottieDrawable.getProgress();
    }

    public int getRepeatCount() {
        return this.lottieDrawable.getRepeatCount();
    }

    public int getRepeatMode() {
        return this.lottieDrawable.getRepeatMode();
    }

    public float getScale() {
        return this.lottieDrawable.getScale();
    }

    public float getSpeed() {
        return this.lottieDrawable.getSpeed();
    }

    public boolean hasMasks() {
        return this.lottieDrawable.hasMasks();
    }

    public boolean hasMatte() {
        return this.lottieDrawable.hasMatte();
    }

    public boolean isAnimating() {
        return this.lottieDrawable.isAnimating();
    }

    public boolean isMergePathsEnabledForKitKatAndAbove() {
        return this.lottieDrawable.isMergePathsEnabledForKitKatAndAbove();
    }

    public void recycleBitmaps() {
        LottieDrawable lottieDrawable = this.lottieDrawable;
        if (lottieDrawable != null) {
            lottieDrawable.recycleBitmaps();
        }
    }

    public void removeAllAnimatorListeners() {
        this.lottieDrawable.removeAllAnimatorListeners();
    }

    public void removeAllLottieOnCompositionLoadedListener() {
        this.lottieOnCompositionLoadedListeners.clear();
    }

    public void removeAllUpdateListeners() {
        this.lottieDrawable.removeAllUpdateListeners();
    }

    public void reverseAnimationSpeed() {
        this.lottieDrawable.reverseAnimationSpeed();
    }

    public void useExperimentalHardwareAcceleration() {
        useHardwareAcceleration(true);
    }

    public void useHardwareAcceleration() {
        useHardwareAcceleration(true);
    }

    public void clearComposition() {
        this.composition = null;
        this.lottieDrawable.clearComposition();
    }

    public void disableAsyncDraw() {
        this.lottieDrawable.disableAsyncDraw();
        this.mIDCard.LJIIIIZZ = "demand";
    }

    public long getDuration() {
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition != null) {
            return (long) lottieComposition.getDuration();
        }
        return 0L;
    }

    public void resetFailureListener() {
        LottieTask lottieTask = this.compositionTask;
        if (lottieTask != null) {
            lottieTask.removeFailureListener(this.failureListener);
        }
    }

    private void cancelLoaderTask() {
        LottieTask lottieTask = this.compositionTask;
        if (lottieTask != null) {
            lottieTask.removeListener(this.loadedListener);
            this.compositionTask.removeFailureListener(this.failureListener);
            if (this.isAssetLazyLoadEnable) {
                this.compositionTask = null;
                this.lazyRes = null;
            }
        }
    }

    private boolean isAssetLazyLoadEnable() {
        if (!this.isAssetLazyLoadEnable) {
            return false;
        }
        if (this.isInitialized && isLottieAttachedToWindow() && (this.forceMarkViewShown || isShown())) {
            return false;
        }
        return true;
    }

    private boolean isLottieTmpDetached() {
        if (!isLottieAttachedToWindow()) {
            return false;
        }
        View view = this;
        while (true) {
            Object parent = view.getParent();
            if (parent == null) {
                return true;
            }
            if (!(parent instanceof View)) {
                return false;
            }
            view = (View) parent;
        }
    }

    private boolean isShownM() {
        if (C2368421Hgj.LIZJ.LJIIJJI) {
            if (this.forceMarkViewShown || isShown()) {
                return true;
            }
            return false;
        }
        if (getVisibility() == 0) {
            return true;
        }
        return false;
    }

    private void postPlayAction() {
        if (C2368421Hgj.LIZJ.LJIILIIL) {
            if (!this.playActionInQueue) {
                C2367371Hf2.LIZ.post(this.playAction);
                this.playActionInQueue = true;
                return;
            }
            return;
        }
        TimonTransmit.android_view_View_post(this, this.playAction);
    }

    private void removePlayActon() {
        if (C2368421Hgj.LIZJ.LJIILIIL) {
            if (this.playActionInQueue) {
                QmiHandler.removeCallbacks2(C2367371Hf2.LIZ, this.playAction);
                this.playActionInQueue = false;
                return;
            }
            return;
        }
        TimonTransmit.android_view_View_removeCallbacks(this, this.playAction);
    }

    public void cancelAnimation() {
        this.wasAnimatingWhenDetached = false;
        this.wasAnimatingWhenNotShown = false;
        this.playAnimationWhenShown = false;
        this.resumeAnimationWhenDrawableNotThisLottie = false;
        this.playAnimationWhenDrawableNotThisLottie = false;
        removePlayActon();
        this.lottieDrawable.cancelAnimation();
        enableOrDisableHardwareLayer();
    }

    public void pauseAnimation() {
        this.autoPlay = false;
        this.wasAnimatingWhenDetached = false;
        this.wasAnimatingWhenNotShown = false;
        this.playAnimationWhenShown = false;
        this.resumeAnimationWhenDrawableNotThisLottie = false;
        this.playAnimationWhenDrawableNotThisLottie = false;
        removePlayActon();
        this.lottieDrawable.pauseAnimation();
        enableOrDisableHardwareLayer();
    }

    private void enableOrDisableHardwareLayer() {
        boolean z;
        try {
            C2368311HgY c2368311HgY = C2368421Hgj.LIZJ;
            int i = 2;
            int i2 = 1;
            if (c2368311HgY.LIZ && !this.hasSetUseHardwareLayer && c2368311HgY.LJ) {
                int i3 = C2368391Hgg.LIZ[this.renderMode.ordinal()];
                if (i3 != 1 && (i3 == 2 || i3 != 3 || Build.VERSION.SDK_INT < 26)) {
                    i = 1;
                }
                if (!c2368311HgY.LIZLLL || !this.lottieDrawable.isAsyncDrawEnabled()) {
                    i2 = i;
                }
                if (i2 != getLayerType()) {
                    setLayerType(i2, null);
                    return;
                }
                return;
            }
            if (this.useHardwareLayer && this.lottieDrawable.isAnimating()) {
                z = true;
            } else {
                z = false;
            }
            if ((c2368311HgY.LIZ && c2368311HgY.LIZLLL && this.lottieDrawable.isAsyncDrawEnabled()) || !z) {
                i = 1;
            }
            setLayerType(i, null);
        } catch (Throwable unused) {
        }
    }

    private void ensureAssetLoad() {
        AbstractC2368431Hgk<?, LottieTask<LottieComposition>> abstractC2368431Hgk;
        if (this.isAssetLazyLoadEnable && this.composition == null && this.compositionTask == null && (abstractC2368431Hgk = this.lazyRes) != null) {
            boolean z = C2368421Hgj.LIZ;
            final String strLIZ = abstractC2368431Hgk.LIZ();
            LottieComposition lottieCompositionLIZ = C1904000zXP.LIZIZ.LIZ(strLIZ);
            if (lottieCompositionLIZ != null) {
                this.lazyRes = null;
                setComposition(lottieCompositionLIZ);
                return;
            }
            LottieTask lottieTaskLIZIZ = this.lazyRes.LIZIZ(getContext());
            lottieTaskLIZIZ.addListener(new LottieListener<LottieComposition>() { // from class: X.0zXS
                @Override // com.airbnb.lottie.LottieListener
                public final void onResult(LottieComposition lottieComposition) {
                    C1904000zXP.LIZIZ.LIZIZ(lottieComposition, strLIZ);
                }
            });
            lottieTaskLIZIZ.addListener(this.loadedListener);
            lottieTaskLIZIZ.addFailureListener(this.failureListener);
            this.compositionTask = lottieTaskLIZIZ;
            this.lazyRes = null;
        }
    }

    public void disableRecycleBitmap() {
        String nm;
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition == null) {
            nm = " composition:null ";
        } else {
            nm = lottieComposition.getNM();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.animationName);
        sb.append(" ");
        sb.append(this.animationResId);
        sb.append(nm);
        sb.append("close Lynx async draw ");
        sb.append(this.lottieDrawable.hashCode());
        String strRelease = StringBuilderCache.release(sb);
        C14TM c14tm = C2368341Hgb.LIZIZ;
        if (c14tm != null) {
            c14tm.i("LottieLogger", strRelease);
        }
        this.lottieDrawable.disableRecycleBitmap();
        if (!C2368421Hgj.LIZJ.LJIILL) {
            disableAsyncDraw();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        Integer numValueOf;
        LottieDrawable lottieDrawable = this.lottieDrawable;
        if (C2368421Hgj.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("traceLottieViewOnDetachedFromWindow  {isShown=");
            sb.append(isShown());
            sb.append(" visibility:");
            sb.append(getVisibility());
            sb.append("  view=");
            sb.append(hashCode());
            sb.append(" drawable=");
            if (lottieDrawable != null) {
                numValueOf = Integer.valueOf(lottieDrawable.hashCode());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(" visible:");
            sb.append(isShown());
            sb.append("}");
            StringBuilderCache.release(sb);
        }
        if (isAnimating()) {
            cancelAnimation();
            this.wasAnimatingWhenDetached = true;
        }
        recycleBitmaps();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        boolean z;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = this.animationName;
        savedState.b = this.animationResId;
        savedState.c = this.lottieDrawable.getProgress();
        if (C2368421Hgj.LIZJ.LIZ) {
            if (this.lottieDrawable.isAnimating() || (!ViewCompat.isAttachedToWindow(this) && this.wasAnimatingWhenDetached)) {
                z = true;
            } else {
                z = false;
            }
            savedState.d = z;
        } else {
            savedState.d = this.lottieDrawable.isAnimating();
        }
        savedState.e = this.lottieDrawable.getImageAssetsFolder();
        savedState.f = this.lottieDrawable.getRepeatMode();
        savedState.g = this.lottieDrawable.getRepeatCount();
        return savedState;
    }

    public void playAnimation() {
        C2368311HgY c2368311HgY = C2368421Hgj.LIZJ;
        if (c2368311HgY.LIZ) {
            if (isShownM()) {
                ensureAssetLoad();
                Drawable drawable = getDrawable();
                LottieDrawable lottieDrawable = this.lottieDrawable;
                if (drawable != lottieDrawable) {
                    this.playAnimationWhenDrawableNotThisLottie = true;
                    return;
                } else {
                    lottieDrawable.playAnimation();
                    enableOrDisableHardwareLayer();
                }
            } else {
                if (c2368311HgY.LJIIJJI && isLottieTmpDetached()) {
                    removePlayActon();
                    postPlayAction();
                }
                this.playAnimationWhenShown = true;
            }
            this.playAnimationWhenDrawableNotThisLottie = false;
            this.resumeAnimationWhenDrawableNotThisLottie = false;
            return;
        }
        this.lottieDrawable.playAnimation();
        enableOrDisableHardwareLayer();
    }

    public void resumeAnimation() {
        C2368311HgY c2368311HgY = C2368421Hgj.LIZJ;
        if (c2368311HgY.LIZ) {
            if (isShownM()) {
                ensureAssetLoad();
                Drawable drawable = getDrawable();
                LottieDrawable lottieDrawable = this.lottieDrawable;
                if (drawable != lottieDrawable) {
                    this.resumeAnimationWhenDrawableNotThisLottie = true;
                    return;
                } else {
                    lottieDrawable.resumeAnimation();
                    enableOrDisableHardwareLayer();
                }
            } else {
                if (c2368311HgY.LJIIJJI && isLottieTmpDetached()) {
                    removePlayActon();
                    postPlayAction();
                }
                this.playAnimationWhenShown = false;
                this.wasAnimatingWhenNotShown = true;
            }
            this.playAnimationWhenDrawableNotThisLottie = false;
            this.resumeAnimationWhenDrawableNotThisLottie = false;
            return;
        }
        this.lottieDrawable.resumeAnimation();
        enableOrDisableHardwareLayer();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        Integer numValueOf;
        super.onAttachedToWindow();
        LottieDrawable lottieDrawable = this.lottieDrawable;
        if (C2368421Hgj.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("traceLottieViewOnAttachedToWindow  {isShown=");
            sb.append(isShown());
            sb.append(" visibility:");
            sb.append(getVisibility());
            sb.append("  view=");
            sb.append(hashCode());
            sb.append(" drawable=");
            if (lottieDrawable != null) {
                numValueOf = Integer.valueOf(lottieDrawable.hashCode());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(" visible:");
            sb.append(isShown());
            sb.append("}");
            StringBuilderCache.release(sb);
        }
        if (C2368421Hgj.LIZJ.LIZ) {
            if (!isInEditMode()) {
                if (this.autoPlay || this.wasAnimatingWhenDetached) {
                    playAnimation();
                    this.autoPlay = false;
                    this.wasAnimatingWhenDetached = false;
                    return;
                }
                return;
            }
            return;
        }
        if (this.autoPlay || this.wasAnimatingWhenDetached) {
            playAnimation();
        }
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: X.1Hj9
            @Override // android.os.Parcelable.Creator
            public final LottieAnimationView.SavedState[] newArray(int i) {
                return new LottieAnimationView.SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final LottieAnimationView.SavedState createFromParcel(Parcel parcel) {
                return new LottieAnimationView.SavedState(parcel);
            }
        };
        public String a;
        public int b;
        public float c;
        public boolean d;
        public String e;
        public int f;
        public int g;

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.a = parcel.readString();
            this.c = parcel.readFloat();
            this.d = parcel.readInt() == 1;
            this.e = parcel.readString();
            this.f = parcel.readInt();
            this.g = parcel.readInt();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.a);
            parcel.writeFloat(this.c);
            parcel.writeInt(this.d ? 1 : 0);
            parcel.writeString(this.e);
            parcel.writeInt(this.f);
            parcel.writeInt(this.g);
        }
    }

    public void useExperimentalHardwareAcceleration(boolean z) {
        useHardwareAcceleration(z);
    }

    public void addAnimatorListener(Animator.AnimatorListener animatorListener) {
        this.lottieDrawable.addAnimatorListener(animatorListener);
    }

    public void addAnimatorUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.lottieDrawable.addAnimatorUpdateListener(animatorUpdateListener);
    }

    public void enableMergePathsForKitKatAndAbove(boolean z) {
        this.lottieDrawable.enableMergePathsForKitKatAndAbove(z);
    }

    public void removeAnimatorListener(Animator.AnimatorListener animatorListener) {
        this.lottieDrawable.removeAnimatorListener(animatorListener);
    }

    public boolean removeLottieOnCompositionLoadedListener(LottieOnCompositionLoadedListener lottieOnCompositionLoadedListener) {
        return this.lottieOnCompositionLoadedListeners.remove(lottieOnCompositionLoadedListener);
    }

    public void removeUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.lottieDrawable.removeAnimatorUpdateListener(animatorUpdateListener);
    }

    public List<KeyPath> resolveKeyPath(KeyPath keyPath) {
        return this.lottieDrawable.resolveKeyPath(keyPath);
    }

    public void setFontAssetDelegate(FontAssetDelegate fontAssetDelegate) {
        this.lottieDrawable.setFontAssetDelegate(fontAssetDelegate);
    }

    public void setFrame(int i) {
        this.lottieDrawable.setFrame(i);
    }

    public void setImageAssetDelegate(ImageAssetDelegate imageAssetDelegate) {
        this.lottieDrawable.setImageAssetDelegate(imageAssetDelegate);
    }

    public void setImageAssetsFolder(String str) {
        this.lottieDrawable.setImagesAssetsFolder(str);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        setImageDrawable(drawable, true);
    }

    public void setMaxFrame(int i) {
        this.lottieDrawable.setMaxFrame(i);
    }

    public void setMaxProgress(float f) {
        this.lottieDrawable.setMaxProgress(f);
    }

    public void setMinFrame(int i) {
        this.lottieDrawable.setMinFrame(i);
    }

    public void setMinProgress(float f) {
        this.lottieDrawable.setMinProgress(f);
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        this.lottieDrawable.setPerformanceTrackingEnabled(z);
    }

    public void setProgress(float f) {
        this.lottieDrawable.setProgress(f);
    }

    public void setRenderMode(RenderMode renderMode) {
        this.renderMode = renderMode;
        enableOrDisableHardwareLayer();
    }

    public void setRepeatMode(int i) {
        this.lottieDrawable.setRepeatMode(i);
    }

    public void setSafeMode(boolean z) {
        this.lottieDrawable.setSafeMode(z);
    }

    public void setSpeed(float f) {
        this.lottieDrawable.setSpeed(f);
    }

    public void setTextDelegate(TextDelegate textDelegate) {
        this.lottieDrawable.setTextDelegate(textDelegate);
    }

    public boolean addLottieOnCompositionLoadedListener(LottieOnCompositionLoadedListener lottieOnCompositionLoadedListener) {
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition != null) {
            lottieOnCompositionLoadedListener.onCompositionLoaded(lottieComposition);
        }
        return this.lottieOnCompositionLoadedListeners.add(lottieOnCompositionLoadedListener);
    }

    public void loop(boolean z) {
        int i;
        LottieDrawable lottieDrawable = this.lottieDrawable;
        if (z) {
            i = -1;
        } else {
            i = 0;
        }
        lottieDrawable.setRepeatCount(i);
    }

    public void setAnimation(JsonReader jsonReader) {
        setAnimation(jsonReader, (String) null);
    }

    public void setFailureListener(LottieListener<Throwable> lottieListener) {
        LottieTask lottieTask = this.compositionTask;
        if (lottieTask != null) {
            lottieTask.removeFailureListener(this.failureListener);
            this.compositionTask.addFailureListener(lottieListener);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        recycleBitmaps();
        cancelLoaderTask();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        recycleBitmaps();
        cancelLoaderTask();
        super.setImageResource(i);
    }

    public void setRepeatCount(int i) {
        this.lottieDrawable.setRepeatCount(i);
        this.mIDCard.LJI = i;
    }

    public void useHardwareAcceleration(boolean z) {
        this.hasSetUseHardwareLayer = true;
        if (this.useHardwareLayer == z) {
            return;
        }
        this.useHardwareLayer = z;
        enableOrDisableHardwareLayer();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void enableAssetLazyLoad(boolean r3) {
        /*
            r2 = this;
            boolean r0 = r2.isAssetLazyLoadEnable
            if (r0 == 0) goto Ld
            if (r3 != 0) goto Lf
            r2.ensureAssetLoad()
        L9:
            r0 = 0
        La:
            r2.isAssetLazyLoadEnable = r0
            return
        Ld:
            if (r3 == 0) goto L9
        Lf:
            X.1HgY r1 = X.C2368421Hgj.LIZJ
            boolean r0 = r1.LIZ
            if (r0 == 0) goto L9
            boolean r0 = r1.LJIILJJIL
            if (r0 == 0) goto L9
            r0 = 1
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.LottieAnimationView.enableAssetLazyLoad(boolean):void");
    }

    @Override // android.view.View
    public Bitmap getDrawingCache(boolean z) {
        Bitmap drawingBitmap;
        if (C2368421Hgj.LIZJ.LIZ && this.lottieDrawable.canAsyncBitmapDraw() && (drawingBitmap = this.lottieDrawable.getDrawingBitmap()) != null) {
            return drawingBitmap;
        }
        return super.getDrawingCache(z);
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        if (getDrawable() == this.lottieDrawable) {
            ensureAssetLoad();
            super.invalidateDrawable(this.lottieDrawable);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    public void setAnimation(JSONObject jSONObject) {
        C1902780zVR.LIZ(this, this.lottieDrawable, "json object");
        setAnimation(new JsonReader(new StringReader(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject))));
    }

    public void setAnimationFromJson(String str) {
        C1902780zVR.LIZ(this, this.lottieDrawable, "jsonString");
        setAnimationFromJson(str, null);
    }

    public void setScale(float f) {
        this.lottieDrawable.setScale(f);
        if (getDrawable() == this.lottieDrawable) {
            setImageDrawable(null);
            setImageDrawable(this.lottieDrawable);
        }
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        if (C2368421Hgj.LIZJ.LIZ && drawable != this.lottieDrawable && (drawable instanceof LottieDrawable)) {
            LottieDrawable lottieDrawable = (LottieDrawable) drawable;
            if (lottieDrawable.isAnimating()) {
                lottieDrawable.cancelAnimation();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    public void setAnimationFromUrl(String str) {
        C1902780zVR.LIZ(this, this.lottieDrawable, str);
        C2368291HgW c2368291HgW = this.mIDCard;
        c2368291HgW.LIZJ();
        c2368291HgW.LIZLLL = str;
        clearComposition();
        cancelLoaderTask();
        LottieTask<LottieComposition> lottieTaskFromUrl = LottieCompositionFactory.fromUrl(getContext(), str);
        lottieTaskFromUrl.addListener(this.loadedListener);
        lottieTaskFromUrl.addFailureListener(this.failureListener);
        this.compositionTask = lottieTaskFromUrl;
    }

    public void setComposition(LottieComposition lottieComposition) {
        this.lottieDrawable.setCallback(this);
        this.composition = lottieComposition;
        C2368311HgY c2368311HgY = C2368421Hgj.LIZJ;
        if (c2368311HgY.LIZ && c2368311HgY.LIZIZ && !this.disableOptInit && (getDrawable() == null || getDrawable() == this.lottieDrawable)) {
            this.lottieDrawable.setCompositionAsync(lottieComposition, new C2368161HgJ(this));
        } else {
            setCompositionAfter(this.lottieDrawable.setComposition(lottieComposition));
        }
    }

    public LottieAnimationView(Context context) {
        super(context);
        this.loadedListener = new LottieListener<LottieComposition>() { // from class: X.0ylK
            @Override // com.airbnb.lottie.LottieListener
            public final void onResult(LottieComposition lottieComposition) {
                this.LIZ.setComposition(lottieComposition);
            }
        };
        this.failureListener = new LottieListener<Throwable>() { // from class: X.1Hga
            @Override // com.airbnb.lottie.LottieListener
            public final void onResult(Throwable th) {
                Throwable th2 = th;
                if (C2368421Hgj.LIZJ.LIZ) {
                    TransmitHandler transmitHandler = C2367371Hf2.LIZ;
                    if ((th2 instanceof SocketException) || (th2 instanceof ClosedChannelException) || (th2 instanceof InterruptedIOException) || (th2 instanceof ProtocolException) || (th2 instanceof SSLException) || (th2 instanceof UnknownHostException) || (th2 instanceof UnknownServiceException)) {
                        return;
                    }
                }
                C2368341Hgb.LIZ(new IllegalStateException("Unable to parse composition", th2), LottieCompositionFactory.getCurCacheList());
            }
        };
        this.lottieDrawable = new LottieDrawable();
        this.playAnimationWhenShown = false;
        this.playAnimationWhenDrawableNotThisLottie = false;
        this.resumeAnimationWhenDrawableNotThisLottie = false;
        this.wasAnimatingWhenNotShown = false;
        this.wasAnimatingWhenDetached = false;
        this.autoPlay = false;
        this.useHardwareLayer = false;
        this.hasSetUseHardwareLayer = false;
        this.renderMode = RenderMode.AUTOMATIC;
        this.disableOptInit = false;
        this.mIDCard = new C2368291HgW();
        this.isAssetLazyLoadEnable = false;
        this.lazyRes = null;
        this.buildDrawingCacheDepth = 0;
        this.lottieOnCompositionLoadedListeners = new HashSet();
        this.forceMarkViewShown = false;
        this.playActionInQueue = false;
        this.playAction = new Runnable() { // from class: X.1Hgi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.isShown()) {
                    LottieAnimationView lottieAnimationView = this.a;
                    lottieAnimationView.forceMarkViewShown = true;
                    if (lottieAnimationView.playAnimationWhenShown) {
                        lottieAnimationView.playAnimation();
                    } else if (lottieAnimationView.wasAnimatingWhenNotShown) {
                        lottieAnimationView.resumeAnimation();
                    }
                    this.a.forceMarkViewShown = false;
                }
                this.a.playActionInQueue = false;
            }
        };
        this.reportTime = 0;
        init(null);
    }

    @Override // android.view.View
    public void buildDrawingCache(boolean z) {
        try {
            if (C2368421Hgj.LIZJ.LIZ) {
                if (this.lottieDrawable.canAsyncBitmapDraw()) {
                    return;
                }
                L.beginSection("buildDrawingCache");
                this.buildDrawingCacheDepth++;
                super.buildDrawingCache(z);
                if (this.buildDrawingCacheDepth == 1 && getWidth() > 0 && getHeight() > 0 && getLayerType() == 1 && getDrawingCache(z) == null) {
                    setRenderMode(RenderMode.HARDWARE);
                }
                this.buildDrawingCacheDepth--;
                L.endSection("buildDrawingCache");
                return;
            }
            super.buildDrawingCache(z);
        } catch (Exception e) {
            int i = this.reportTime + 1;
            this.reportTime = i;
            if (i <= 3) {
                C2368341Hgb.LIZ(e, this.mIDCard.LIZLLL());
            }
        }
    }

    public void com_airbnb_lottie_LottieAnimationView__onRestoreInstanceState$___twin___(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        String str = savedState.a;
        this.animationName = str;
        if (!TextUtils.isEmpty(str)) {
            setAnimation(this.animationName);
        }
        int i = savedState.b;
        this.animationResId = i;
        if (i != 0) {
            setAnimation(i);
        }
        setProgress(savedState.c);
        if (savedState.d) {
            playAnimation();
        }
        this.lottieDrawable.setImagesAssetsFolder(savedState.e);
        setRepeatMode(savedState.f);
        setRepeatCount(savedState.g);
    }

    public void setAnimation(final String str) {
        try {
            C1902780zVR.LIZ(this, this.lottieDrawable, str);
            this.animationName = str;
            C2368291HgW c2368291HgW = this.mIDCard;
            c2368291HgW.LIZJ();
            c2368291HgW.LIZIZ = str;
            this.animationResId = 0;
            LottieComposition lottieCompositionLIZ = C1904000zXP.LIZIZ.LIZ(str);
            if (lottieCompositionLIZ != null) {
                setComposition(lottieCompositionLIZ);
                return;
            }
            clearComposition();
            cancelLoaderTask();
            if (isAssetLazyLoadEnable()) {
                final String str2 = this.animationName;
                this.lazyRes = new AbstractC2368431Hgk<String, LottieTask<LottieComposition>>(str2) { // from class: X.1Hgf
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.AbstractC2368431Hgk
                    public final String LIZ() {
                        return (String) this.LIZ;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.AbstractC2368431Hgk
                    public final LottieTask LIZIZ(Context context) {
                        return LottieCompositionFactory.fromAsset(context, (String) this.LIZ);
                    }
                };
                return;
            }
            LottieTask<LottieComposition> lottieTaskFromAsset = LottieCompositionFactory.fromAsset(getContext(), str);
            lottieTaskFromAsset.addListener(new LottieListener<LottieComposition>() { // from class: X.0zXR
                @Override // com.airbnb.lottie.LottieListener
                public final void onResult(LottieComposition lottieComposition) {
                    C1904000zXP.LIZIZ.LIZIZ(lottieComposition, str);
                }
            });
            lottieTaskFromAsset.addListener(this.loadedListener);
            lottieTaskFromAsset.addFailureListener(this.failureListener);
            this.compositionTask = lottieTaskFromAsset;
        } catch (Exception e) {
            C2368341Hgb.LIZ(new IllegalStateException("setAnimation error!", e), str);
        }
    }

    public void setCompositionAfter(boolean z) {
        Object[] array;
        enableOrDisableHardwareLayer();
        if (getDrawable() == this.lottieDrawable && !z) {
            if (C2368421Hgj.LIZJ.LIZ) {
                onVisibilityChanged(this, getVisibility());
                return;
            }
            return;
        }
        C2368311HgY c2368311HgY = C2368421Hgj.LIZJ;
        if (c2368311HgY.LIZ) {
            setImageDrawable(null, false);
            setImageDrawable(this.lottieDrawable, false);
            onVisibilityChanged(this, getVisibility());
        } else {
            setImageDrawable(null);
            setImageDrawable(this.lottieDrawable);
        }
        requestLayout();
        if (c2368311HgY.LJIIJ) {
            if (this.lottieOnCompositionLoadedListeners.size() > 0 && (array = this.lottieOnCompositionLoadedListeners.toArray()) != null) {
                for (Object obj : array) {
                    if (obj != null && (obj instanceof LottieOnCompositionLoadedListener)) {
                        ((LottieOnCompositionLoadedListener) obj).onCompositionLoaded(this.composition);
                    }
                }
                return;
            }
            return;
        }
        Iterator<LottieOnCompositionLoadedListener> it = this.lottieOnCompositionLoadedListeners.iterator();
        while (it.hasNext()) {
            it.next().onCompositionLoaded(this.composition);
        }
    }

    public void setAnimation(final int i) {
        C1902780zVR.LIZ(this, this.lottieDrawable, Integer.valueOf(i));
        this.animationResId = i;
        C2368291HgW c2368291HgW = this.mIDCard;
        Resources resources = getResources();
        c2368291HgW.LIZJ();
        if (resources != null) {
            try {
                c2368291HgW.LIZJ = resources.getResourceEntryName(i);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setAnimationResId ");
                sb.append(c2368291HgW.LIZJ);
                String strRelease = StringBuilderCache.release(sb);
                C14TM c14tm = C2368341Hgb.LIZIZ;
                if (c14tm != null) {
                    c14tm.i("LottieLogger", strRelease);
                }
            } catch (Exception unused) {
            }
        }
        this.animationName = null;
        LottieComposition lottieCompositionLIZ = C1904000zXP.LIZIZ.LIZ(Integer.toString(i));
        if (lottieCompositionLIZ != null) {
            setComposition(lottieCompositionLIZ);
            return;
        }
        clearComposition();
        cancelLoaderTask();
        if (isAssetLazyLoadEnable()) {
            final int i2 = this.animationResId;
            this.lazyRes = new AbstractC2368431Hgk<Integer, LottieTask<LottieComposition>>(i2) { // from class: X.1Hgd
                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.AbstractC2368431Hgk
                public final String LIZ() {
                    return Integer.toString(((Integer) this.LIZ).intValue());
                }

                {
                    super(Integer.valueOf(i2));
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.AbstractC2368431Hgk
                public final LottieTask LIZIZ(Context context) {
                    return LottieCompositionFactory.fromRawRes(context, ((Integer) this.LIZ).intValue());
                }
            };
            return;
        }
        LottieTask<LottieComposition> lottieTaskFromRawRes = LottieCompositionFactory.fromRawRes(getContext(), i);
        lottieTaskFromRawRes.addListener(new LottieListener<LottieComposition>() { // from class: X.0zXQ
            @Override // com.airbnb.lottie.LottieListener
            public final void onResult(LottieComposition lottieComposition) {
                C1904000zXP.LIZIZ.LIZIZ(lottieComposition, Integer.toString(i));
            }
        });
        lottieTaskFromRawRes.addListener(this.loadedListener);
        lottieTaskFromRawRes.addFailureListener(this.failureListener);
        this.compositionTask = lottieTaskFromRawRes;
    }

    private void init(AttributeSet attributeSet) {
        String string;
        C2368291HgW c2368291HgW = this.mIDCard;
        c2368291HgW.getClass();
        c2368291HgW.LJIIJJI = getClass().getName();
        c2368291HgW.LJIIJ = new WeakReference<>(this);
        this.lottieDrawable.setHostIDCard(this.mIDCard);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.lottie_autoPlay, R.attr.__res_0x7f04072f, R.attr.lottie_fileName, R.attr.lottie_imageAssetsFolder, R.attr.lottie_loop, R.attr.lottie_rawRes, R.attr.lottie_repeatCount, R.attr.__res_0x7f040745, R.attr.__res_0x7f040751, R.attr.__res_0x7f040762, R.attr.__res_0x7f040821, R.attr.__res_0x7f0408a1, R.attr.__res_0x7f0408a2, R.attr.__res_0x7f0408a3});
        this.defaultCacheStrategy = CacheStrategy.values()[typedArrayObtainStyledAttributes.getInt(8, DEFAULT_CACHE_STRATEGY.ordinal())];
        if (!isInEditMode()) {
            C2368311HgY c2368311HgY = C2368421Hgj.LIZJ;
            if (c2368311HgY.LIZ && c2368311HgY.LJIILJJIL) {
                this.isAssetLazyLoadEnable = typedArrayObtainStyledAttributes.getBoolean(9, false);
            }
            boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(5);
            boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(2);
            boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(13);
            if (zHasValue) {
                if (!zHasValue2) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(5, 0);
                    if (resourceId != 0) {
                        setAnimation(resourceId);
                    }
                } else {
                    throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use use only one at once.");
                }
            } else if (zHasValue2) {
                String string2 = typedArrayObtainStyledAttributes.getString(2);
                if (string2 != null) {
                    setAnimation(string2);
                }
            } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(13)) != null) {
                setAnimationFromUrl(string);
            }
        }
        if (typedArrayObtainStyledAttributes.getBoolean(0, false)) {
            this.wasAnimatingWhenDetached = true;
            this.autoPlay = true;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(4, false)) {
            this.lottieDrawable.setRepeatCount(-1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(7)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(7, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(6, -1));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(3));
        setProgress(typedArrayObtainStyledAttributes.getFloat(12, 0.0f));
        enableMergePathsForKitKatAndAbove(typedArrayObtainStyledAttributes.getBoolean(11, false));
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            addValueCallback(new KeyPath("**"), (KeyPath) LottieProperty.COLOR_FILTER, (LottieValueCallback<KeyPath>) new LottieValueCallback(new SimpleColorFilter(typedArrayObtainStyledAttributes.getColor(1, 0))));
        }
        if (typedArrayObtainStyledAttributes.hasValue(10)) {
            this.lottieDrawable.setScale(typedArrayObtainStyledAttributes.getFloat(10, 1.0f));
        }
        C2368311HgY c2368311HgY2 = C2368421Hgj.LIZJ;
        if (c2368311HgY2.LIZ && c2368311HgY2.LIZLLL) {
            this.lottieDrawable.setHost(this);
        }
        typedArrayObtainStyledAttributes.recycle();
        enableOrDisableHardwareLayer();
        if (c2368311HgY2.LIZ) {
            LottieCompositionFactory.checkAndRegisterLowMemoryListener(getContext());
        }
        this.isInitialized = true;
    }

    public void setAnimation(int i, CacheStrategy cacheStrategy) {
        setAnimation(i);
    }

    public void setAnimation(String str, CacheStrategy cacheStrategy) {
        setAnimation(str);
    }

    public void setMinAndMaxFrame(int i, int i2) {
        this.lottieDrawable.setMinAndMaxFrame(i, i2);
    }

    public void setMinAndMaxProgress(float f, float f2) {
        this.lottieDrawable.setMinAndMaxProgress(f, f2);
    }

    public static void com_airbnb_lottie_LottieAnimationView_com_ss_android_ugc_aweme_lancet_LottieTaskLancet_onRestoreInstanceState(LottieAnimationView lottieAnimationView, Parcelable parcelable) {
        try {
            lottieAnimationView.com_airbnb_lottie_LottieAnimationView__onRestoreInstanceState$___twin___(parcelable);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public void setAnimationFromJson(String str, String str2) {
        setAnimation(new JsonReader(new StringReader(str)), str2);
    }

    public Bitmap updateBitmap(String str, Bitmap bitmap) {
        return this.lottieDrawable.updateBitmap(str, bitmap);
    }

    public static boolean com_airbnb_lottie_LottieAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(LottieAnimationView lottieAnimationView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(lottieAnimationView.com_airbnb_lottie_LottieAnimationView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, lottieAnimationView);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private void setImageDrawable(Drawable drawable, boolean z) {
        if (z && drawable != this.lottieDrawable) {
            recycleBitmaps();
        }
        cancelLoaderTask();
        super.setImageDrawable(drawable);
        if (C2368421Hgj.LIZJ.LIZ && this.isInitialized && drawable == this.lottieDrawable) {
            if (!isAnimating()) {
                if (this.playAnimationWhenDrawableNotThisLottie) {
                    playAnimation();
                } else if (this.resumeAnimationWhenDrawableNotThisLottie) {
                    resumeAnimation();
                }
            }
            this.playAnimationWhenDrawableNotThisLottie = false;
            this.resumeAnimationWhenDrawableNotThisLottie = false;
        }
    }

    public void setAnimation(JsonReader jsonReader, String str) {
        C1902780zVR.LIZ(this, this.lottieDrawable, "jsonReader");
        clearComposition();
        cancelLoaderTask();
        this.mIDCard.LIZJ();
        LottieTask<LottieComposition> lottieTaskFromJsonReader = LottieCompositionFactory.fromJsonReader(jsonReader, str);
        lottieTaskFromJsonReader.addListener(this.loadedListener);
        lottieTaskFromJsonReader.addFailureListener(this.failureListener);
        this.compositionTask = lottieTaskFromJsonReader;
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.loadedListener = new LottieListener<LottieComposition>() { // from class: X.0ylK
            @Override // com.airbnb.lottie.LottieListener
            public final void onResult(LottieComposition lottieComposition) {
                this.LIZ.setComposition(lottieComposition);
            }
        };
        this.failureListener = new LottieListener<Throwable>() { // from class: X.1Hga
            @Override // com.airbnb.lottie.LottieListener
            public final void onResult(Throwable th) {
                Throwable th2 = th;
                if (C2368421Hgj.LIZJ.LIZ) {
                    TransmitHandler transmitHandler = C2367371Hf2.LIZ;
                    if ((th2 instanceof SocketException) || (th2 instanceof ClosedChannelException) || (th2 instanceof InterruptedIOException) || (th2 instanceof ProtocolException) || (th2 instanceof SSLException) || (th2 instanceof UnknownHostException) || (th2 instanceof UnknownServiceException)) {
                        return;
                    }
                }
                C2368341Hgb.LIZ(new IllegalStateException("Unable to parse composition", th2), LottieCompositionFactory.getCurCacheList());
            }
        };
        this.lottieDrawable = new LottieDrawable();
        this.playAnimationWhenShown = false;
        this.playAnimationWhenDrawableNotThisLottie = false;
        this.resumeAnimationWhenDrawableNotThisLottie = false;
        this.wasAnimatingWhenNotShown = false;
        this.wasAnimatingWhenDetached = false;
        this.autoPlay = false;
        this.useHardwareLayer = false;
        this.hasSetUseHardwareLayer = false;
        this.renderMode = RenderMode.AUTOMATIC;
        this.disableOptInit = false;
        this.mIDCard = new C2368291HgW();
        this.isAssetLazyLoadEnable = false;
        this.lazyRes = null;
        this.buildDrawingCacheDepth = 0;
        this.lottieOnCompositionLoadedListeners = new HashSet();
        this.forceMarkViewShown = false;
        this.playActionInQueue = false;
        this.playAction = new Runnable() { // from class: X.1Hgi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.isShown()) {
                    LottieAnimationView lottieAnimationView = this.a;
                    lottieAnimationView.forceMarkViewShown = true;
                    if (lottieAnimationView.playAnimationWhenShown) {
                        lottieAnimationView.playAnimation();
                    } else if (lottieAnimationView.wasAnimatingWhenNotShown) {
                        lottieAnimationView.resumeAnimation();
                    }
                    this.a.forceMarkViewShown = false;
                }
                this.a.playActionInQueue = false;
            }
        };
        this.reportTime = 0;
        init(attributeSet);
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        Integer numValueOf;
        super.onVisibilityChanged(view, i);
        C2368311HgY c2368311HgY = C2368421Hgj.LIZJ;
        if (!c2368311HgY.LIZ || !this.isInitialized) {
            return;
        }
        if (isShownM()) {
            if (c2368311HgY.LJIIJJI || isShown()) {
                ensureAssetLoad();
            }
            if (this.wasAnimatingWhenNotShown) {
                resumeAnimation();
            } else if (this.playAnimationWhenShown) {
                playAnimation();
            }
            this.wasAnimatingWhenNotShown = false;
            this.playAnimationWhenShown = false;
        } else if (isAnimating()) {
            pauseAnimation();
            this.wasAnimatingWhenNotShown = true;
        }
        LottieDrawable lottieDrawable = this.lottieDrawable;
        boolean z = this.wasAnimatingWhenNotShown;
        if (C2368421Hgj.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("traceLottieViewOnVisibilityChanged  {isShown=");
            sb.append(isShown());
            sb.append(" visibility:");
            sb.append(getVisibility());
            sb.append("  wasAnimatingWhenNotShown=");
            sb.append(z);
            sb.append("  view=");
            sb.append(hashCode());
            sb.append(" drawable=");
            if (lottieDrawable != null) {
                numValueOf = Integer.valueOf(lottieDrawable.hashCode());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(" visible:");
            sb.append(isShown());
            sb.append("}");
            StringBuilderCache.release(sb);
        }
    }

    public <T> void addValueCallback(KeyPath keyPath, T t2, LottieValueCallback<T> lottieValueCallback) {
        this.lottieDrawable.addValueCallback(keyPath, (KeyPath) t2, (LottieValueCallback<KeyPath>) lottieValueCallback);
    }

    public Bitmap updateBitmap(String str, Bitmap bitmap, boolean z) {
        return this.lottieDrawable.updateBitmap(str, bitmap, z);
    }

    public <T> void addValueCallback(KeyPath keyPath, T t2, final SimpleLottieValueCallback<T> simpleLottieValueCallback) {
        this.lottieDrawable.addValueCallback(keyPath, (KeyPath) t2, (LottieValueCallback<KeyPath>) new LottieValueCallback<T>() { // from class: X.1BaC
            @Override // com.airbnb.lottie.value.LottieValueCallback
            public final T getValue(LottieFrameInfo<T> lottieFrameInfo) {
                return (T) simpleLottieValueCallback.getValue(lottieFrameInfo);
            }
        });
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.loadedListener = new LottieListener<LottieComposition>() { // from class: X.0ylK
            @Override // com.airbnb.lottie.LottieListener
            public final void onResult(LottieComposition lottieComposition) {
                this.LIZ.setComposition(lottieComposition);
            }
        };
        this.failureListener = new LottieListener<Throwable>() { // from class: X.1Hga
            @Override // com.airbnb.lottie.LottieListener
            public final void onResult(Throwable th) {
                Throwable th2 = th;
                if (C2368421Hgj.LIZJ.LIZ) {
                    TransmitHandler transmitHandler = C2367371Hf2.LIZ;
                    if ((th2 instanceof SocketException) || (th2 instanceof ClosedChannelException) || (th2 instanceof InterruptedIOException) || (th2 instanceof ProtocolException) || (th2 instanceof SSLException) || (th2 instanceof UnknownHostException) || (th2 instanceof UnknownServiceException)) {
                        return;
                    }
                }
                C2368341Hgb.LIZ(new IllegalStateException("Unable to parse composition", th2), LottieCompositionFactory.getCurCacheList());
            }
        };
        this.lottieDrawable = new LottieDrawable();
        this.playAnimationWhenShown = false;
        this.playAnimationWhenDrawableNotThisLottie = false;
        this.resumeAnimationWhenDrawableNotThisLottie = false;
        this.wasAnimatingWhenNotShown = false;
        this.wasAnimatingWhenDetached = false;
        this.autoPlay = false;
        this.useHardwareLayer = false;
        this.hasSetUseHardwareLayer = false;
        this.renderMode = RenderMode.AUTOMATIC;
        this.disableOptInit = false;
        this.mIDCard = new C2368291HgW();
        this.isAssetLazyLoadEnable = false;
        this.lazyRes = null;
        this.buildDrawingCacheDepth = 0;
        this.lottieOnCompositionLoadedListeners = new HashSet();
        this.forceMarkViewShown = false;
        this.playActionInQueue = false;
        this.playAction = new Runnable() { // from class: X.1Hgi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.isShown()) {
                    LottieAnimationView lottieAnimationView = this.a;
                    lottieAnimationView.forceMarkViewShown = true;
                    if (lottieAnimationView.playAnimationWhenShown) {
                        lottieAnimationView.playAnimation();
                    } else if (lottieAnimationView.wasAnimatingWhenNotShown) {
                        lottieAnimationView.resumeAnimation();
                    }
                    this.a.forceMarkViewShown = false;
                }
                this.a.playActionInQueue = false;
            }
        };
        this.reportTime = 0;
        init(attributeSet);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        LottieDrawable lottieDrawable;
        super.onSizeChanged(i, i2, i3, i4);
        C2368311HgY c2368311HgY = C2368421Hgj.LIZJ;
        if (c2368311HgY.LIZ && c2368311HgY.LIZLLL && (lottieDrawable = this.lottieDrawable) != null) {
            lottieDrawable.setLayoutSize(i, i2);
        }
    }
}
