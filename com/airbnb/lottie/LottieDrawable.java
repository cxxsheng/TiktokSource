package com.airbnb.lottie;

import X.C14TL;
import X.C14TM;
import X.C1902770zVQ;
import X.C1904100zXZ;
import X.C1CFG;
import X.C1HXJ;
import X.C1HXN;
import X.C1HXR;
import X.C1HXS;
import X.C2366711Hdy;
import X.C2367371Hf2;
import X.C2367451HfA;
import X.C2367691HfY;
import X.C2367741Hfd;
import X.C2368161HgJ;
import X.C2368291HgW;
import X.C2368311HgY;
import X.C2368341Hgb;
import X.C2368421Hgj;
import X.ChoreographerFrameCallbackC2368281HgV;
import X.InterfaceC19912612or;
import X.InterfaceC2368441Hgl;
import X.InterfaceC2368621Hh3;
import X.RunnableC2368141HgH;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.core.os.TraceCompat;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.value.LottieFrameInfo;
import com.airbnb.lottie.value.LottieValueCallback;
import com.airbnb.lottie.value.SimpleLottieValueCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.LinkedBlockingQueue;
import t.TimonTransmit;

/* loaded from: classes49.dex */
public class LottieDrawable extends Drawable implements Drawable.Callback, Animatable {
    public static final String TAG = "LottieDrawable";
    public int alpha;
    public final ChoreographerFrameCallbackC2368281HgV animator;
    public Animator.AnimatorListener animatorListener;
    public C14TL asyncDrawComponent;
    public boolean asyncDrawEnabled;
    public final Object asyncLock;
    public int bitmapSize;
    public final Set<Object> colorFilterData;
    public LottieComposition composition;
    public C2366711Hdy compositionLayer;
    public C1HXJ drawFpsTracer;
    public boolean enableMergePaths;
    public FontAssetDelegate fontAssetDelegate;
    public C2367451HfA fontAssetManager;
    public float frameWhenAnimationStart;
    public ImageAssetDelegate imageAssetDelegate;
    public C1904100zXZ imageAssetManager;
    public String imageAssetsFolder;
    public boolean isDirty;
    public boolean isExtraScaleEnabled;
    public boolean isJustAfterAnimationStart;
    public int layoutHeight;
    public int layoutWidth;
    public final ArrayList<InterfaceC2368621Hh3> lazyCompositionTasks;
    public boolean mDisableRecycleBitmap;
    public boolean mFirstFrameNotDraw;
    public WeakReference<LottieAnimationView> mHost;
    public C2368291HgW mHostIDCard;
    public Bitmap mLastBitmap;
    public final Matrix matrix = new Matrix();
    public boolean performanceTrackingEnabled;
    public final ValueAnimator.AnimatorUpdateListener progressUpdateListener;
    public boolean safeMode;
    public float scale;
    public TextDelegate textDelegate;

    public void disableExtraScaleModeInFitXY() {
        this.isExtraScaleEnabled = false;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    public boolean enableMergePathsForKitKatAndAbove() {
        return this.enableMergePaths;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.alpha;
    }

    public LottieComposition getComposition() {
        return this.composition;
    }

    public C2366711Hdy getCompositionLayer() {
        return this.compositionLayer;
    }

    public String getImageAssetsFolder() {
        return this.imageAssetsFolder;
    }

    public float getScale() {
        return this.scale;
    }

    public TextDelegate getTextDelegate() {
        return this.textDelegate;
    }

    public boolean isAsyncDrawEnabled() {
        return this.asyncDrawEnabled;
    }

    public boolean isMergePathsEnabledForKitKatAndAbove() {
        return this.enableMergePaths;
    }

    public void stop() {
        endAnimation();
    }

    public void clearComposition() {
        clearCompositionWithoutInvalidateSelf();
        invalidateSelf();
    }

    public int getFrame() {
        return (int) this.animator.f;
    }

    public float getMaxFrame() {
        return this.animator.LJII();
    }

    public float getMinFrame() {
        return this.animator.LJIIIIZZ();
    }

    public float getProgress() {
        return this.animator.LJFF();
    }

    public int getRepeatCount() {
        return this.animator.getRepeatCount();
    }

    public int getRepeatMode() {
        return this.animator.getRepeatMode();
    }

    public float getSpeed() {
        return this.animator.c;
    }

    public boolean isRunning() {
        return isAnimating();
    }

    public void reverseAnimationSpeed() {
        ChoreographerFrameCallbackC2368281HgV choreographerFrameCallbackC2368281HgV = this.animator;
        choreographerFrameCallbackC2368281HgV.c = -choreographerFrameCallbackC2368281HgV.c;
    }

    private boolean isLottieDrawableInUse() {
        LottieAnimationView host = getHost();
        if (host != null && host.getDrawable() == this) {
            return true;
        }
        return false;
    }

    public void disableRecycleBitmap() {
        C1904100zXZ c1904100zXZ = this.imageAssetManager;
        if (c1904100zXZ != null) {
            c1904100zXZ.LJ = true;
        }
        this.mDisableRecycleBitmap = true;
    }

    public void endAnimation() {
        boolean z = C2368421Hgj.LIZ;
        this.lazyCompositionTasks.clear();
        this.animator.LIZJ();
    }

    public LottieAnimationView getHost() {
        WeakReference<LottieAnimationView> weakReference = this.mHost;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public PerformanceTracker getPerformanceTracker() {
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition != null) {
            return lottieComposition.getPerformanceTracker();
        }
        return null;
    }

    public boolean hasMasks() {
        C2366711Hdy c2366711Hdy = this.compositionLayer;
        if (c2366711Hdy != null && c2366711Hdy.LJIIL()) {
            return true;
        }
        return false;
    }

    public boolean isAnimating() {
        ChoreographerFrameCallbackC2368281HgV choreographerFrameCallbackC2368281HgV = this.animator;
        if (choreographerFrameCallbackC2368281HgV == null) {
            return false;
        }
        return choreographerFrameCallbackC2368281HgV.k;
    }

    public boolean isLooping() {
        if (this.animator.getRepeatCount() == -1) {
            return true;
        }
        return false;
    }

    public void pauseAnimation() {
        boolean z = C2368421Hgj.LIZ;
        this.lazyCompositionTasks.clear();
        this.animator.LJIIJJI(true);
    }

    public void removeAllAnimatorListeners() {
        this.animator.removeAllListeners();
        Animator.AnimatorListener animatorListener = this.animatorListener;
        if (animatorListener != null) {
            TimonTransmit.android_animation_Animator_addListener(this.animator, animatorListener);
        }
    }

    public void removeAllUpdateListeners() {
        this.animator.removeAllUpdateListeners();
        this.animator.addUpdateListener(this.progressUpdateListener);
    }

    private void clearCompositionWithoutInvalidateSelf() {
        recycleBitmaps();
        ChoreographerFrameCallbackC2368281HgV choreographerFrameCallbackC2368281HgV = this.animator;
        if (choreographerFrameCallbackC2368281HgV.k) {
            choreographerFrameCallbackC2368281HgV.cancel();
        }
        this.composition = null;
        this.compositionLayer = null;
        this.imageAssetManager = null;
        ChoreographerFrameCallbackC2368281HgV choreographerFrameCallbackC2368281HgV2 = this.animator;
        choreographerFrameCallbackC2368281HgV2.j = null;
        choreographerFrameCallbackC2368281HgV2.h = -2.14748365E9f;
        choreographerFrameCallbackC2368281HgV2.i = 2.14748365E9f;
    }

    private void configErrorReportResId() {
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition != null) {
            String str = this.imageAssetsFolder;
            if (str != null) {
                lottieComposition.errorReportResId = str;
            }
            ImageAssetDelegate imageAssetDelegate = this.imageAssetDelegate;
            if (imageAssetDelegate != null) {
                lottieComposition.errorReportResId = imageAssetDelegate.getClass().getName();
            }
        }
    }

    private Context getContext() {
        Drawable.Callback callback = getCallback();
        if (callback == null || !(callback instanceof View)) {
            return null;
        }
        return ((View) callback).getContext();
    }

    private C2367451HfA getFontAssetManager() {
        if (getCallback() == null) {
            return null;
        }
        if (this.fontAssetManager == null) {
            this.fontAssetManager = new C2367451HfA(getCallback(), this.fontAssetDelegate);
        }
        return this.fontAssetManager;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.composition == null) {
            return -1;
        }
        return (int) (r0.getBounds().height() * getScale());
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.composition == null) {
            return -1;
        }
        return (int) (r0.getBounds().width() * getScale());
    }

    public void start() {
        if (C2368421Hgj.LIZJ.LIZ) {
            Drawable.Callback callback = getCallback();
            if ((callback instanceof View) && !((View) callback).isInEditMode()) {
                playAnimation();
                return;
            }
            return;
        }
        playAnimation();
    }

    public boolean useTextGlyphs() {
        if (this.textDelegate == null && this.composition.getCharacters().size() > 0) {
            return true;
        }
        return false;
    }

    private boolean boundsMatchesCompositionAspectRatio() {
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition == null || getBounds().isEmpty() || lottieComposition.getBounds().isEmpty() || aspectRatio(getBounds()) == aspectRatio(lottieComposition.getBounds())) {
            return true;
        }
        return false;
    }

    private void defaultAsyncDrawCheck() {
        int i;
        int i2;
        C2366711Hdy c2366711Hdy = this.compositionLayer;
        if (c2366711Hdy == null) {
            return;
        }
        Layer layer = c2366711Hdy.LJIILJJIL;
        int i3 = 0;
        if (layer == null) {
            i = 0;
        } else {
            i = layer.LJIILJJIL;
            i3 = layer.LJIILL;
        }
        if (C2367691HfY.LIZ) {
            i2 = 1000500;
        } else {
            i2 = 1500750;
        }
        if (i > 0 && i3 > 0 && i * i3 >= i2) {
            disableAsyncDraw();
            setSyncDrawReason("default");
        }
    }

    private void updateBounds() {
        if (C2368421Hgj.LIZJ.LIZ || this.composition == null) {
            return;
        }
        float scale = getScale();
        setBounds(0, 0, (int) (this.composition.getBounds().width() * scale), (int) (this.composition.getBounds().height() * scale));
    }

    public void buildCompositionLayer() {
        this.compositionLayer = new C2366711Hdy(this, C2367741Hfd.LIZIZ(this.composition), this.composition.getLayers(), this.composition);
        if (C2368421Hgj.LIZJ.LIZ) {
            checkLottieSize();
        }
        lottieInfoIdentify();
    }

    public boolean canAsyncBitmapDraw() {
        boolean z;
        if (this.asyncDrawEnabled && isLottieDrawableInUse() && isRunning()) {
            z = true;
        } else {
            z = false;
        }
        if (this.isJustAfterAnimationStart) {
            if (z) {
                if (this.animator.f == this.frameWhenAnimationStart) {
                    return false;
                }
                this.isJustAfterAnimationStart = false;
            } else {
                this.isJustAfterAnimationStart = false;
                return z;
            }
        }
        return z;
    }

    public void cancelAnimation() {
        boolean z = C2368421Hgj.LIZ;
        if (this.asyncDrawEnabled) {
            C14TL c14tl = this.asyncDrawComponent;
            if (c14tl != null) {
                c14tl.LIZLLL = null;
                Handler handler = c14tl.LIZJ;
                if (handler != null) {
                    QmiHandler.removeCallbacks2(handler, c14tl.LJ);
                }
                C14TL c14tl2 = this.asyncDrawComponent;
                Handler handler2 = c14tl2.LIZJ;
                if (handler2 != null) {
                    handler2.post(c14tl2.LJFF);
                }
            }
            this.mLastBitmap = null;
        }
        this.lazyCompositionTasks.clear();
        this.animator.cancel();
    }

    public void disableAsyncDraw() {
        LottieAnimationView lottieAnimationView;
        if (this.asyncDrawEnabled) {
            this.asyncDrawEnabled = false;
            C1904100zXZ c1904100zXZ = this.imageAssetManager;
            if (c1904100zXZ != null) {
                c1904100zXZ.LJFF = false;
            }
            WeakReference<LottieAnimationView> weakReference = this.mHost;
            if (weakReference != null && (lottieAnimationView = weakReference.get()) != null) {
                lottieAnimationView.onAsyncDrawEnableChanged();
            }
            C14TL c14tl = this.asyncDrawComponent;
            if (c14tl != null) {
                c14tl.LIZLLL = null;
                Handler handler = c14tl.LIZJ;
                if (handler != null) {
                    QmiHandler.removeCallbacks2(handler, c14tl.LJ);
                }
                C14TL c14tl2 = this.asyncDrawComponent;
                Handler handler2 = c14tl2.LIZJ;
                if (handler2 != null) {
                    handler2.post(c14tl2.LJFF);
                }
            }
            if (this.mLastBitmap != null) {
                this.mLastBitmap = null;
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable.Callback callback = getCallback();
        if (!C2368421Hgj.LIZJ.LIZ && !this.asyncDrawEnabled) {
            if (callback != null) {
                callback.invalidateDrawable(this);
                boolean z = C2368421Hgj.LIZ;
                return;
            }
            return;
        }
        if (this.isDirty) {
            return;
        }
        this.isDirty = true;
        if (callback != null) {
            try {
                if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                    callback.invalidateDrawable(this);
                    boolean z2 = C2368421Hgj.LIZ;
                } else if (callback instanceof View) {
                    ((View) callback).postInvalidate();
                    boolean z3 = C2368421Hgj.LIZ;
                }
            } catch (Throwable unused) {
            }
        }
    }

    public LottieDrawable() {
        ChoreographerFrameCallbackC2368281HgV choreographerFrameCallbackC2368281HgV = new ChoreographerFrameCallbackC2368281HgV();
        this.animator = choreographerFrameCallbackC2368281HgV;
        this.scale = 1.0f;
        this.colorFilterData = new HashSet();
        this.lazyCompositionTasks = new ArrayList<>();
        this.isDirty = false;
        this.safeMode = false;
        this.isExtraScaleEnabled = true;
        this.alpha = 255;
        this.mHostIDCard = C2368291HgW.LJIJJ;
        this.mFirstFrameNotDraw = true;
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: X.1HgX
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                LottieDrawable lottieDrawable = this.a;
                if (lottieDrawable.compositionLayer != null) {
                    if (C2368421Hgj.LIZ) {
                        if (C1902780zVR.LIZ == null) {
                            C1902780zVR.LIZ = new Random();
                        }
                        if (C1902780zVR.LIZ.nextFloat() < 0.01d) {
                            lottieDrawable.getHost();
                        }
                    }
                    if (C2368421Hgj.LIZJ.LIZ && this.a.canAsyncBitmapDraw()) {
                        LottieDrawable lottieDrawable2 = this.a;
                        lottieDrawable2.asyncDrawComponent.LIZ(lottieDrawable2.animator);
                        return;
                    }
                    LottieDrawable lottieDrawable3 = this.a;
                    if (lottieDrawable3.asyncDrawEnabled) {
                        synchronized (lottieDrawable3.asyncLock) {
                            LottieDrawable lottieDrawable4 = this.a;
                            lottieDrawable4.compositionLayer.LJIIJ(lottieDrawable4.animator.LJFF());
                        }
                        return;
                    }
                    lottieDrawable3.compositionLayer.LJIIJ(lottieDrawable3.animator.LJFF());
                }
            }
        };
        this.progressUpdateListener = animatorUpdateListener;
        this.bitmapSize = 0;
        this.isJustAfterAnimationStart = false;
        this.asyncLock = new Object();
        this.asyncDrawEnabled = false;
        this.mLastBitmap = null;
        this.layoutWidth = 0;
        this.layoutHeight = 0;
        choreographerFrameCallbackC2368281HgV.addUpdateListener(animatorUpdateListener);
        boolean z = C2368421Hgj.LIZ;
    }

    private C1904100zXZ getImageAssetManager() {
        C1904100zXZ c1904100zXZ;
        Context context;
        Context context2;
        if (getCallback() == null) {
            return null;
        }
        C1904100zXZ c1904100zXZ2 = this.imageAssetManager;
        if (c1904100zXZ2 != null && (((context = getContext()) != null || c1904100zXZ2.LIZ != null) && ((context2 = c1904100zXZ2.LIZ) == null || !context2.equals(context)))) {
            this.imageAssetManager = null;
        }
        if (this.imageAssetManager == null) {
            if (this.asyncDrawEnabled) {
                synchronized (this.asyncLock) {
                    if (this.imageAssetManager == null) {
                        C2367691HfY.LIZ(getContext());
                        this.imageAssetManager = new C1904100zXZ(getCallback(), this.imageAssetsFolder, this.imageAssetDelegate, this.composition.getImages());
                    }
                }
            } else {
                C2367691HfY.LIZ(getContext());
                this.imageAssetManager = new C1904100zXZ(getCallback(), this.imageAssetsFolder, this.imageAssetDelegate, this.composition.getImages());
            }
            if (this.mDisableRecycleBitmap && (c1904100zXZ = this.imageAssetManager) != null) {
                c1904100zXZ.LJ = true;
            }
        }
        return this.imageAssetManager;
    }

    private void onFrameRender() {
        C2368291HgW c2368291HgW = this.mHostIDCard;
        if (c2368291HgW != null && this.mFirstFrameNotDraw) {
            c2368291HgW.LJIJI = System.currentTimeMillis();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("lottie draw first frame ");
            sb.append(c2368291HgW.hashCode());
            sb.append(" ");
            sb.append(c2368291HgW.LIZLLL());
            String strRelease = StringBuilderCache.release(sb);
            C14TM c14tm = C2368341Hgb.LIZIZ;
            if (c14tm != null) {
                c14tm.i("LottieLogger", strRelease);
            }
            InterfaceC19912612or interfaceC19912612or = C2368341Hgb.LIZLLL;
            if (interfaceC19912612or != null) {
                interfaceC19912612or.LIZ(c2368291HgW);
            }
        }
        this.mFirstFrameNotDraw = false;
    }

    public void checkLottieSize() {
        int i;
        C2368311HgY c2368311HgY = C2368421Hgj.LIZJ;
        if (c2368311HgY.LIZ && c2368311HgY.LIZLLL && this.asyncDrawEnabled && this.compositionLayer != null) {
            if (this.layoutWidth > 0 && this.layoutHeight > 0 && C2367371Hf2.LIZLLL() > 0.0f) {
                int i2 = C2367691HfY.LIZLLL;
                if (i2 > 0 && (i = C2367691HfY.LIZJ) > 0) {
                    if (!C2367691HfY.LIZ) {
                        i2 = i;
                    }
                    if (this.layoutWidth * this.layoutHeight >= i2) {
                        disableAsyncDraw();
                        setSyncDrawReason("layoutSize");
                        return;
                    } else {
                        setAsyncDrawReason("layoutSize");
                        return;
                    }
                }
                defaultAsyncDrawCheck();
                return;
            }
            defaultAsyncDrawCheck();
        }
    }

    public Bitmap getDrawingBitmap() {
        Handler handler;
        final C14TL c14tl = this.asyncDrawComponent;
        Bitmap bitmapPoll = null;
        if (c14tl == null) {
            return null;
        }
        final Bitmap bitmap = this.mLastBitmap;
        c14tl.getClass();
        LinkedBlockingQueue<Bitmap> linkedBlockingQueue = C1902770zVQ.LIZ.get(Integer.valueOf(c14tl.LIZ.hashCode()));
        if (linkedBlockingQueue != null) {
            synchronized (linkedBlockingQueue) {
                bitmapPoll = linkedBlockingQueue.poll();
            }
        }
        if (bitmapPoll != null) {
            if (bitmap != null && (handler = c14tl.LIZJ) != null) {
                handler.post(new Runnable() { // from class: X.0zVT
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LottieDrawable lottieDrawable = c14tl.LIZ;
                        Bitmap bitmap2 = bitmap;
                        ArrayList<Bitmap> arrayList = C0OA8.LIZ.get(Integer.valueOf(lottieDrawable.hashCode()));
                        if (arrayList != null) {
                            synchronized (arrayList) {
                                if (!arrayList.contains(bitmap2)) {
                                    arrayList.add(bitmap2);
                                }
                            }
                        }
                    }
                });
            }
            bitmap = bitmapPoll;
        }
        this.mLastBitmap = bitmap;
        this.isDirty = false;
        return bitmap;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean hasMatte() {
        /*
            r5 = this;
            X.1Hdy r4 = r5.compositionLayer
            r3 = 0
            if (r4 == 0) goto L13
            java.lang.Boolean r0 = r4.LJJIII
            r2 = 1
            if (r0 != 0) goto L39
            X.1Hdp r0 = r4.LJIIZILJ
            if (r0 == 0) goto L14
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r4.LJJIII = r0
        L12:
            r3 = 1
        L13:
            return r3
        L14:
            java.util.List<X.1Hdp> r0 = r4.LJJI
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r1 = r0.size()
            int r1 = r1 - r2
        L1d:
            if (r1 < 0) goto L35
            java.util.List<X.1Hdp> r0 = r4.LJJI
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r0 = r0.get(r1)
            X.1Hdp r0 = (X.AbstractC2366621Hdp) r0
            X.1Hdp r0 = r0.LJIIZILJ
            if (r0 == 0) goto L32
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r4.LJJIII = r0
            goto L12
        L32:
            int r1 = r1 + (-1)
            goto L1d
        L35:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r4.LJJIII = r0
        L39:
            java.lang.Boolean r0 = r4.LJJIII
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L13
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.LottieDrawable.hasMatte():boolean");
    }

    public void lottieInfoIdentify() {
        int i;
        C2368291HgW c2368291HgW = this.mHostIDCard;
        if (c2368291HgW == null) {
            return;
        }
        c2368291HgW.LJFF = this.imageAssetsFolder;
        C2366711Hdy c2366711Hdy = this.compositionLayer;
        if (c2366711Hdy != null) {
            Layer layer = c2366711Hdy.LJIILJJIL;
            int i2 = 0;
            if (layer == null) {
                i = 0;
            } else {
                i = layer.LJIILJJIL;
                i2 = layer.LJIILL;
            }
            float fLIZLLL = C2367371Hf2.LIZLLL();
            c2368291HgW.LJIIL = i;
            c2368291HgW.LJIILIIL = i2;
            if (fLIZLLL > 0.0f) {
                c2368291HgW.LJIILJJIL = (int) (i / fLIZLLL);
                c2368291HgW.LJIILL = (int) (i2 / fLIZLLL);
            }
        }
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition != null) {
            this.mHostIDCard.LJ = lottieComposition.getNM();
        }
        InterfaceC2368441Hgl interfaceC2368441Hgl = C2368341Hgb.LIZJ;
        if (interfaceC2368441Hgl != null && (hitBlackList(interfaceC2368441Hgl.LIZJ(), this.mHostIDCard.LIZ()) || hitBlackList(interfaceC2368441Hgl.LIZIZ(), this.mHostIDCard.LJIIJJI) || hitBlackList(interfaceC2368441Hgl.LIZ(), this.mHostIDCard.LIZIZ()))) {
            disableAsyncDraw();
            setSyncDrawReason("blackList");
        }
        this.mHostIDCard.LJII = this.asyncDrawEnabled;
    }

    public void playAnimation() {
        float fLJIIIIZZ;
        boolean z = C2368421Hgj.LIZ;
        if (this.compositionLayer == null) {
            this.lazyCompositionTasks.add(new InterfaceC2368621Hh3() { // from class: X.1Hgw
                @Override // X.InterfaceC2368621Hh3
                public final void run() {
                    this.LIZ.playAnimation();
                }
            });
            return;
        }
        ChoreographerFrameCallbackC2368281HgV choreographerFrameCallbackC2368281HgV = this.animator;
        choreographerFrameCallbackC2368281HgV.k = true;
        boolean zLJIIIZ = choreographerFrameCallbackC2368281HgV.LJIIIZ();
        Iterator it = ((CopyOnWriteArraySet) choreographerFrameCallbackC2368281HgV.b).iterator();
        while (it.hasNext()) {
            Animator.AnimatorListener animatorListener = (Animator.AnimatorListener) it.next();
            if (Build.VERSION.SDK_INT >= 26) {
                animatorListener.onAnimationStart(choreographerFrameCallbackC2368281HgV, zLJIIIZ);
            } else {
                animatorListener.onAnimationStart(choreographerFrameCallbackC2368281HgV);
            }
        }
        if (choreographerFrameCallbackC2368281HgV.LJIIIZ()) {
            fLJIIIIZZ = choreographerFrameCallbackC2368281HgV.LJII();
        } else {
            fLJIIIIZZ = choreographerFrameCallbackC2368281HgV.LJIIIIZZ();
        }
        choreographerFrameCallbackC2368281HgV.LJIILIIL((int) fLJIIIIZZ);
        if (C2368421Hgj.LIZJ.LIZ) {
            choreographerFrameCallbackC2368281HgV.e = 0L;
        } else {
            choreographerFrameCallbackC2368281HgV.e = System.nanoTime();
        }
        choreographerFrameCallbackC2368281HgV.g = 0;
        if (choreographerFrameCallbackC2368281HgV.k) {
            choreographerFrameCallbackC2368281HgV.LJIIJJI(false);
            ChoreographerFrameCallbackC2368281HgV.f4994m.LIZ(choreographerFrameCallbackC2368281HgV);
        }
    }

    public void recycleBitmaps() {
        if (this.asyncDrawEnabled) {
            C14TL c14tl = this.asyncDrawComponent;
            if (c14tl != null) {
                c14tl.LIZLLL = null;
                Handler handler = c14tl.LIZJ;
                if (handler != null) {
                    QmiHandler.removeCallbacks2(handler, c14tl.LJ);
                }
                C14TL c14tl2 = this.asyncDrawComponent;
                Handler handler2 = c14tl2.LIZJ;
                if (handler2 != null) {
                    handler2.post(c14tl2.LJFF);
                }
            }
            this.mLastBitmap = null;
            C1904100zXZ c1904100zXZ = this.imageAssetManager;
            if (c1904100zXZ != null) {
                c1904100zXZ.LIZJ();
                return;
            }
            return;
        }
        C1904100zXZ c1904100zXZ2 = this.imageAssetManager;
        if (c1904100zXZ2 != null && !c1904100zXZ2.LJ) {
            try {
                synchronized (C1904100zXZ.LJI) {
                    Iterator<Map.Entry<String, LottieImageAsset>> it = c1904100zXZ2.LIZLLL.entrySet().iterator();
                    while (it.hasNext()) {
                        LottieImageAsset value = it.next().getValue();
                        if (value != null && !value.isFromZip()) {
                            value.setBitmap(null);
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void resumeAnimation() {
        boolean z = C2368421Hgj.LIZ;
        if (this.compositionLayer == null) {
            this.lazyCompositionTasks.add(new InterfaceC2368621Hh3() { // from class: X.1Hgx
                @Override // X.InterfaceC2368621Hh3
                public final void run() {
                    this.LIZ.resumeAnimation();
                }
            });
            return;
        }
        ChoreographerFrameCallbackC2368281HgV choreographerFrameCallbackC2368281HgV = this.animator;
        choreographerFrameCallbackC2368281HgV.k = true;
        choreographerFrameCallbackC2368281HgV.LJIIJJI(false);
        ChoreographerFrameCallbackC2368281HgV.f4994m.LIZ(choreographerFrameCallbackC2368281HgV);
        if (C2368421Hgj.LIZJ.LIZ) {
            choreographerFrameCallbackC2368281HgV.e = 0L;
        } else {
            choreographerFrameCallbackC2368281HgV.e = System.nanoTime();
        }
        if (choreographerFrameCallbackC2368281HgV.LJIIIZ() && choreographerFrameCallbackC2368281HgV.f == choreographerFrameCallbackC2368281HgV.LJIIIIZZ()) {
            choreographerFrameCallbackC2368281HgV.f = choreographerFrameCallbackC2368281HgV.LJII();
        } else {
            if (choreographerFrameCallbackC2368281HgV.LJIIIZ() || choreographerFrameCallbackC2368281HgV.f != choreographerFrameCallbackC2368281HgV.LJII()) {
                return;
            }
            choreographerFrameCallbackC2368281HgV.f = choreographerFrameCallbackC2368281HgV.LJIIIIZZ();
        }
    }

    public void setCompositionCompositionLayerAfter() {
        boolean z;
        ChoreographerFrameCallbackC2368281HgV choreographerFrameCallbackC2368281HgV = this.animator;
        LottieComposition lottieComposition = this.composition;
        if (choreographerFrameCallbackC2368281HgV.j == null) {
            z = true;
        } else {
            z = false;
        }
        choreographerFrameCallbackC2368281HgV.j = lottieComposition;
        if (z) {
            choreographerFrameCallbackC2368281HgV.LJIILL((int) Math.max(choreographerFrameCallbackC2368281HgV.h, lottieComposition.getStartFrame()), (int) Math.min(choreographerFrameCallbackC2368281HgV.i, lottieComposition.getEndFrame()));
        } else {
            choreographerFrameCallbackC2368281HgV.LJIILL((int) lottieComposition.getStartFrame(), (int) lottieComposition.getEndFrame());
        }
        choreographerFrameCallbackC2368281HgV.LJIILIIL((int) choreographerFrameCallbackC2368281HgV.f);
        if (!C2368421Hgj.LIZJ.LIZ) {
            choreographerFrameCallbackC2368281HgV.e = System.nanoTime();
        }
        setProgress(this.animator.getAnimatedFraction());
        setScale(this.scale);
        updateBounds();
        Iterator it = new ArrayList(this.lazyCompositionTasks).iterator();
        while (it.hasNext()) {
            InterfaceC2368621Hh3 interfaceC2368621Hh3 = (InterfaceC2368621Hh3) it.next();
            if (interfaceC2368621Hh3 != null) {
                interfaceC2368621Hh3.run();
            }
            it.remove();
        }
        this.lazyCompositionTasks.clear();
        this.composition.setPerformanceTrackingEnabled(this.performanceTrackingEnabled);
    }

    public void setHostIDCard(C2368291HgW c2368291HgW) {
        this.mHostIDCard = c2368291HgW;
    }

    public void setImagesAssetsFolder(String str) {
        this.imageAssetsFolder = str;
    }

    public void setSafeMode(boolean z) {
        this.safeMode = z;
    }

    public void setTextDelegate(TextDelegate textDelegate) {
        this.textDelegate = textDelegate;
    }

    private void setAsyncDrawReason(String str) {
        C2368291HgW c2368291HgW = this.mHostIDCard;
        if (c2368291HgW != null) {
            c2368291HgW.LJIIIZ = str;
        }
    }

    private void setSyncDrawReason(String str) {
        C2368291HgW c2368291HgW = this.mHostIDCard;
        if (c2368291HgW != null) {
            c2368291HgW.LJIIIIZZ = str;
        }
    }

    public void addAnimatorListener(Animator.AnimatorListener animatorListener) {
        TimonTransmit.android_animation_Animator_addListener(this.animator, animatorListener);
    }

    public void addAnimatorUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.animator.addUpdateListener(animatorUpdateListener);
    }

    public void removeAnimatorListener(Animator.AnimatorListener animatorListener) {
        TimonTransmit.android_animation_Animator_removeListener(this.animator, animatorListener);
    }

    public void removeAnimatorUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.animator.removeUpdateListener(animatorUpdateListener);
    }

    public void setRepeatCount(int i) {
        this.animator.setRepeatCount(i);
    }

    public void setRepeatMode(int i) {
        this.animator.setRepeatMode(i);
    }

    public void setScale(float f) {
        this.scale = f;
        updateBounds();
    }

    public void setSpeed(float f) {
        this.animator.c = f;
    }

    private float aspectRatio(Rect rect) {
        return rect.width() / rect.height();
    }

    public boolean checkCompositionChanged(LottieComposition lottieComposition) {
        LottieComposition lottieComposition2 = this.composition;
        if (lottieComposition2 != null && lottieComposition2 == lottieComposition) {
            return false;
        }
        return true;
    }

    public void enableMergePathsForKitKatAndAbove(boolean z) {
        if (this.enableMergePaths == z) {
            return;
        }
        this.enableMergePaths = z;
        if (this.composition != null) {
            buildCompositionLayer();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    public void loop(boolean z) {
        int i;
        ChoreographerFrameCallbackC2368281HgV choreographerFrameCallbackC2368281HgV = this.animator;
        if (z) {
            i = -1;
        } else {
            i = 0;
        }
        choreographerFrameCallbackC2368281HgV.setRepeatCount(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.alpha = i;
        if (C2368421Hgj.LIZJ.LIZ) {
            invalidateSelf();
        }
    }

    public void setFontAssetDelegate(FontAssetDelegate fontAssetDelegate) {
        this.fontAssetDelegate = fontAssetDelegate;
        C2367451HfA c2367451HfA = this.fontAssetManager;
        if (c2367451HfA != null) {
            c2367451HfA.LJ = fontAssetDelegate;
        }
    }

    public void setImageAssetDelegate(ImageAssetDelegate imageAssetDelegate) {
        this.imageAssetDelegate = imageAssetDelegate;
        C1904100zXZ c1904100zXZ = this.imageAssetManager;
        if (c1904100zXZ != null) {
            c1904100zXZ.LIZJ = imageAssetDelegate;
        }
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        this.performanceTrackingEnabled = z;
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition != null) {
            lottieComposition.setPerformanceTrackingEnabled(z);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.isDirty = false;
        if (C2368421Hgj.LIZJ.LIZ) {
            drawNewVersion(canvas);
        } else {
            drawOldVersion(canvas);
        }
    }

    public List<KeyPath> resolveKeyPath(KeyPath keyPath) {
        if (this.compositionLayer == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        this.compositionLayer.resolveKeyPath(keyPath, 0, arrayList, new KeyPath(new String[0]));
        return arrayList;
    }

    public boolean setComposition(LottieComposition lottieComposition) {
        boolean z = C2368421Hgj.LIZ;
        if (this.composition == lottieComposition) {
            return false;
        }
        if (C2368421Hgj.LIZJ.LIZ) {
            this.isDirty = false;
        }
        clearComposition();
        this.composition = lottieComposition;
        configErrorReportResId();
        buildCompositionLayer();
        setCompositionCompositionLayerAfter();
        return true;
    }

    public void setFrame(final int i) {
        if (this.composition == null) {
            this.lazyCompositionTasks.add(new InterfaceC2368621Hh3() { // from class: X.1Hgv
                @Override // X.InterfaceC2368621Hh3
                public final void run() {
                    this.LIZIZ.setFrame(i);
                }
            });
        } else {
            this.animator.LJIILIIL(i);
        }
    }

    public void setMaxFrame(final int i) {
        if (this.composition == null) {
            this.lazyCompositionTasks.add(new InterfaceC2368621Hh3() { // from class: X.1Hgz
                @Override // X.InterfaceC2368621Hh3
                public final void run() {
                    this.LIZIZ.setMaxFrame(i);
                }
            });
        } else {
            ChoreographerFrameCallbackC2368281HgV choreographerFrameCallbackC2368281HgV = this.animator;
            choreographerFrameCallbackC2368281HgV.LJIILL((int) choreographerFrameCallbackC2368281HgV.h, i);
        }
    }

    public void setMinFrame(final int i) {
        if (this.composition == null) {
            this.lazyCompositionTasks.add(new InterfaceC2368621Hh3() { // from class: X.1Hgy
                @Override // X.InterfaceC2368621Hh3
                public final void run() {
                    this.LIZIZ.setMinFrame(i);
                }
            });
        } else {
            ChoreographerFrameCallbackC2368281HgV choreographerFrameCallbackC2368281HgV = this.animator;
            choreographerFrameCallbackC2368281HgV.LJIILL(i, (int) choreographerFrameCallbackC2368281HgV.i);
        }
    }

    private float getMaxScale(Canvas canvas) {
        return Math.min(canvas.getWidth() / this.composition.getBounds().width(), canvas.getHeight() / this.composition.getBounds().height());
    }

    public void drawInternal(Canvas canvas) {
        if (this.asyncDrawEnabled) {
            synchronized (this.asyncLock) {
                if (!boundsMatchesCompositionAspectRatio()) {
                    drawWithNewAspectRatio(canvas);
                } else {
                    drawWithOriginalAspectRatio(canvas);
                }
            }
            return;
        }
        if (!boundsMatchesCompositionAspectRatio()) {
            drawWithNewAspectRatio(canvas);
        } else {
            drawWithOriginalAspectRatio(canvas);
        }
    }

    public void drawNewVersion(Canvas canvas) {
        L.beginSection("Drawable#draw");
        if (this.compositionLayer == null) {
            return;
        }
        onFrameRender();
        L.beginSection("Drawable#draw");
        if (!this.safeMode && !C2368421Hgj.LIZJ.LJIIIZ) {
            drawInternal(canvas);
        } else {
            try {
                drawInternal(canvas);
            } catch (Throwable unused) {
            }
        }
        L.endSection("Drawable#draw");
    }

    public void setHost(LottieAnimationView lottieAnimationView) {
        DisplayMetrics displayMetrics;
        C2368311HgY c2368311HgY = C2368421Hgj.LIZJ;
        if (c2368311HgY.LIZ && c2368311HgY.LIZLLL) {
            this.asyncDrawEnabled = true;
            this.mHost = new WeakReference<>(lottieAnimationView);
            Context context = lottieAnimationView.getContext();
            if (context != null) {
                displayMetrics = context.getResources().getDisplayMetrics();
            } else {
                displayMetrics = null;
            }
            this.asyncDrawComponent = new C14TL(this, displayMetrics);
            Animator.AnimatorListener animatorListener = new Animator.AnimatorListener() { // from class: X.1Hge
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    float fLJII;
                    LottieDrawable lottieDrawable = this.a;
                    lottieDrawable.isJustAfterAnimationStart = true;
                    ChoreographerFrameCallbackC2368281HgV choreographerFrameCallbackC2368281HgV = lottieDrawable.animator;
                    if (choreographerFrameCallbackC2368281HgV.c > 0.0f) {
                        fLJII = choreographerFrameCallbackC2368281HgV.LJIIIIZZ();
                    } else {
                        fLJII = choreographerFrameCallbackC2368281HgV.LJII();
                    }
                    lottieDrawable.frameWhenAnimationStart = fLJII;
                }
            };
            this.animatorListener = animatorListener;
            TimonTransmit.android_animation_Animator_addListener(this.animator, animatorListener);
        }
    }

    public void setMaxProgress(final float f) {
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition == null) {
            this.lazyCompositionTasks.add(new InterfaceC2368621Hh3() { // from class: X.1Hgr
                @Override // X.InterfaceC2368621Hh3
                public final void run() {
                    this.LIZIZ.setMaxProgress(f);
                }
            });
        } else {
            float startFrame = lottieComposition.getStartFrame();
            setMaxFrame((int) (startFrame + (f * (this.composition.getEndFrame() - startFrame))));
        }
    }

    public void setMinProgress(final float f) {
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition == null) {
            this.lazyCompositionTasks.add(new InterfaceC2368621Hh3() { // from class: X.1Hgq
                @Override // X.InterfaceC2368621Hh3
                public final void run() {
                    this.LIZIZ.setMinProgress(f);
                }
            });
        } else {
            float startFrame = lottieComposition.getStartFrame();
            setMinFrame((int) (startFrame + (f * (this.composition.getEndFrame() - startFrame))));
        }
    }

    public void setProgress(final float f) {
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition == null) {
            this.lazyCompositionTasks.add(new InterfaceC2368621Hh3() { // from class: X.1Hgp
                @Override // X.InterfaceC2368621Hh3
                public final void run() {
                    this.LIZIZ.setProgress(f);
                }
            });
        } else {
            float startFrame = lottieComposition.getStartFrame();
            setFrame((int) (startFrame + (f * (this.composition.getEndFrame() - startFrame))));
        }
    }

    private void drawWithNewAspectRatio(Canvas canvas) {
        if (this.compositionLayer == null) {
            return;
        }
        Rect bounds = getBounds();
        float fWidth = bounds.width() / this.composition.getBounds().width();
        float fHeight = bounds.height() / this.composition.getBounds().height();
        int iSave = -1;
        if (this.isExtraScaleEnabled) {
            float fMin = Math.min(fWidth, fHeight);
            if (fMin < 1.0f) {
                float f = 1.0f / fMin;
                fWidth /= f;
                fHeight /= f;
                if (f > 1.0f) {
                    iSave = canvas.save();
                    float fWidth2 = bounds.width() / 2.0f;
                    float fHeight2 = bounds.height() / 2.0f;
                    float f2 = fWidth2 * fMin;
                    float f3 = fMin * fHeight2;
                    canvas.translate(fWidth2 - f2, fHeight2 - f3);
                    canvas.scale(f, f, f2, f3);
                }
            }
        }
        this.matrix.reset();
        this.matrix.preScale(fWidth, fHeight);
        this.compositionLayer.draw(canvas, this.matrix, this.alpha);
        if (iSave > 0) {
            canvas.restoreToCount(iSave);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void drawWithOriginalAspectRatio(android.graphics.Canvas r10) {
        /*
            r9 = this;
            X.1Hdy r0 = r9.compositionLayer
            if (r0 != 0) goto L5
            return
        L5:
            float r2 = r9.scale
            float r7 = r9.getMaxScale(r10)
            int r1 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            r0 = 1065353216(0x3f800000, float:1.0)
            if (r1 <= 0) goto L65
            float r8 = r9.scale
            float r8 = r8 / r7
            int r0 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r0 <= 0) goto L66
            int r5 = r10.save()
            com.airbnb.lottie.LottieComposition r0 = r9.composition
            android.graphics.Rect r0 = r0.getBounds()
            int r0 = r0.width()
            float r6 = (float) r0
            r1 = 1073741824(0x40000000, float:2.0)
            float r6 = r6 / r1
            com.airbnb.lottie.LottieComposition r0 = r9.composition
            android.graphics.Rect r0 = r0.getBounds()
            int r0 = r0.height()
            float r4 = (float) r0
            float r4 = r4 / r1
            float r3 = r6 * r7
            float r2 = r4 * r7
            float r1 = r9.getScale()
            float r1 = r1 * r6
            float r1 = r1 - r3
            float r0 = r9.getScale()
            float r0 = r0 * r4
            float r0 = r0 - r2
            r10.translate(r1, r0)
            r10.scale(r8, r8, r3, r2)
        L4c:
            android.graphics.Matrix r0 = r9.matrix
            r0.reset()
            android.graphics.Matrix r0 = r9.matrix
            r0.preScale(r7, r7)
            X.1Hdy r2 = r9.compositionLayer
            android.graphics.Matrix r1 = r9.matrix
            int r0 = r9.alpha
            r2.draw(r10, r1, r0)
            if (r5 <= 0) goto L64
            r10.restoreToCount(r5)
        L64:
            return
        L65:
            r7 = r2
        L66:
            r5 = -1
            goto L4c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.LottieDrawable.drawWithOriginalAspectRatio(android.graphics.Canvas):void");
    }

    public void drawOldVersion(Canvas canvas) {
        float f;
        L.beginSection("Drawable#draw");
        if (this.compositionLayer == null) {
            return;
        }
        onFrameRender();
        float f2 = this.scale;
        float maxScale = getMaxScale(canvas);
        if (f2 > maxScale) {
            f = this.scale / maxScale;
        } else {
            maxScale = f2;
            f = 1.0f;
        }
        if (f > 1.0f) {
            canvas.save();
            float fWidth = this.composition.getBounds().width() / 2.0f;
            float fHeight = this.composition.getBounds().height() / 2.0f;
            float f3 = fWidth * maxScale;
            float f4 = fHeight * maxScale;
            canvas.translate((getScale() * fWidth) - f3, (getScale() * fHeight) - f4);
            canvas.scale(f, f, f3, f4);
        }
        this.matrix.reset();
        this.matrix.preScale(maxScale, maxScale);
        this.compositionLayer.draw(canvas, this.matrix, this.alpha);
        L.endSection("Drawable#draw");
        if (f > 1.0f) {
            canvas.restore();
        }
    }

    public Bitmap getImageAsset(String str) {
        String animationName;
        C1904100zXZ imageAssetManager = getImageAssetManager();
        if (imageAssetManager == null) {
            return null;
        }
        if (C2368421Hgj.LIZJ.LIZ) {
            try {
                return imageAssetManager.LIZ(str);
            } catch (IllegalStateException e) {
                Drawable.Callback callback = getCallback();
                if (callback != null && (callback instanceof LottieAnimationView)) {
                    animationName = ((LottieAnimationView) callback).getAnimationName();
                } else {
                    animationName = null;
                }
                if (!this.safeMode) {
                    C2368311HgY c2368311HgY = C2368421Hgj.LIZJ;
                    if (!c2368311HgY.LJIIIZ && (!c2368311HgY.LIZ || C2368421Hgj.LIZ)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("animName:");
                        sb.append(animationName);
                        sb.append(" message:");
                        sb.append(e.getMessage());
                        throw new IllegalStateException(StringBuilderCache.release(sb));
                    }
                }
                return null;
            }
        }
        return imageAssetManager.LIZ(str);
    }

    public Bitmap updateBitmap(String str, Bitmap bitmap) {
        return updateBitmap(str, bitmap, false);
    }

    private void buildCompositionLayerAsync(LottieComposition lottieComposition, C1HXN c1hxn) {
        LottieTask.EXECUTOR.execute(new RunnableC2368141HgH(this, lottieComposition, c1hxn));
    }

    private boolean hitBlackList(HashSet<String> hashSet, String str) {
        if (hashSet != null && str != null) {
            return hashSet.contains(str);
        }
        return false;
    }

    public void setLayoutSize(int i, int i2) {
        boolean z = C2368421Hgj.LIZ;
        this.layoutWidth = i;
        this.layoutHeight = i2;
        C2368291HgW c2368291HgW = this.mHostIDCard;
        if (c2368291HgW != null) {
            c2368291HgW.LJIILLIIL = i;
            c2368291HgW.LJIIZILJ = i2;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    public void setMinAndMaxFrame(final int i, final int i2) {
        if (this.composition == null) {
            this.lazyCompositionTasks.add(new InterfaceC2368621Hh3() { // from class: X.1Hh0
                @Override // X.InterfaceC2368621Hh3
                public final void run() {
                    this.LIZJ.setMinAndMaxFrame(i, i2);
                }
            });
        } else {
            this.animator.LJIILL(i, i2);
        }
    }

    public boolean setCompositionAsync(LottieComposition lottieComposition, C1HXR c1hxr) {
        boolean z = C2368421Hgj.LIZ;
        if (this.composition == lottieComposition) {
            if (c1hxr != null) {
                ((C2368161HgJ) c1hxr).LIZ.setCompositionAfter(false);
            }
            return false;
        }
        if (C2368421Hgj.LIZJ.LIZ) {
            this.isDirty = false;
        }
        clearCompositionWithoutInvalidateSelf();
        this.composition = lottieComposition;
        configErrorReportResId();
        buildCompositionLayerAsync(lottieComposition, new C1HXS(this, lottieComposition, c1hxr));
        return true;
    }

    public void setMinAndMaxProgress(final float f, final float f2) {
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition == null) {
            this.lazyCompositionTasks.add(new InterfaceC2368621Hh3() { // from class: X.1Hgs
                @Override // X.InterfaceC2368621Hh3
                public final void run() {
                    this.LIZJ.setMinAndMaxProgress(f, f2);
                }
            });
            return;
        }
        float startFrame = lottieComposition.getStartFrame();
        int endFrame = (int) (startFrame + (f * (this.composition.getEndFrame() - startFrame)));
        float startFrame2 = this.composition.getStartFrame();
        setMinAndMaxFrame(endFrame, (int) (startFrame2 + (f2 * (this.composition.getEndFrame() - startFrame2))));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Typeface getTypeface(String str, String str2) {
        int i;
        C2367451HfA fontAssetManager = getFontAssetManager();
        Typeface typefaceCreateFromAsset = null;
        if (fontAssetManager == null) {
            return null;
        }
        C1CFG<String> c1cfg = fontAssetManager.LIZ;
        c1cfg.LIZ = str;
        c1cfg.LIZIZ = str2;
        Typeface typefaceCreate = (Typeface) ((HashMap) fontAssetManager.LIZIZ).get(c1cfg);
        if (typefaceCreate == null) {
            typefaceCreate = (Typeface) ((HashMap) fontAssetManager.LIZJ).get(str);
            if (typefaceCreate == null) {
                FontAssetDelegate fontAssetDelegate = fontAssetManager.LJ;
                if (fontAssetDelegate != null) {
                    typefaceCreateFromAsset = fontAssetDelegate.fetchFont(str);
                }
                FontAssetDelegate fontAssetDelegate2 = fontAssetManager.LJ;
                if (fontAssetDelegate2 != null) {
                    if (typefaceCreateFromAsset == null) {
                        String fontPath = fontAssetDelegate2.getFontPath(str);
                        if (fontPath != null) {
                            typefaceCreateFromAsset = Typeface.createFromAsset(fontAssetManager.LIZLLL, fontPath);
                            if (typefaceCreateFromAsset == null) {
                            }
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("fonts/");
                        sb.append(str);
                        sb.append(fontAssetManager.LJFF);
                        typefaceCreateFromAsset = Typeface.createFromAsset(fontAssetManager.LIZLLL, StringBuilderCache.release(sb));
                    }
                    typefaceCreate = typefaceCreateFromAsset;
                    ((HashMap) fontAssetManager.LIZJ).put(str, typefaceCreate);
                } else {
                    if (typefaceCreateFromAsset == null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("fonts/");
                        sb2.append(str);
                        sb2.append(fontAssetManager.LJFF);
                        typefaceCreateFromAsset = Typeface.createFromAsset(fontAssetManager.LIZLLL, StringBuilderCache.release(sb2));
                    }
                    typefaceCreate = typefaceCreateFromAsset;
                    ((HashMap) fontAssetManager.LIZJ).put(str, typefaceCreate);
                }
            }
            boolean zContains = str2.contains("Italic");
            boolean zContains2 = str2.contains("Bold");
            if (zContains) {
                if (zContains2) {
                    i = 3;
                } else {
                    i = 2;
                }
            } else if (zContains2) {
                i = 1;
            } else {
                i = 0;
            }
            if (typefaceCreate.getStyle() != i) {
                typefaceCreate = Typeface.create(typefaceCreate, i);
            }
            ((HashMap) fontAssetManager.LIZIZ).put(fontAssetManager.LIZ, typefaceCreate);
        }
        return typefaceCreate;
    }

    public <T> void addValueCallback(KeyPath keyPath, T t2, final SimpleLottieValueCallback<T> simpleLottieValueCallback) {
        addValueCallback(keyPath, (KeyPath) t2, (LottieValueCallback<KeyPath>) new LottieValueCallback<T>() { // from class: X.1BaB
            @Override // com.airbnb.lottie.value.LottieValueCallback
            public final T getValue(LottieFrameInfo<T> lottieFrameInfo) {
                return (T) simpleLottieValueCallback.getValue(lottieFrameInfo);
            }
        });
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j);
    }

    public <T> void addValueCallback(final KeyPath keyPath, final T t2, final LottieValueCallback<T> lottieValueCallback) {
        if (this.compositionLayer == null) {
            this.lazyCompositionTasks.add(new InterfaceC2368621Hh3() { // from class: X.1Hgo
                @Override // X.InterfaceC2368621Hh3
                public final void run() {
                    this.LIZLLL.addValueCallback(keyPath, (KeyPath) t2, (LottieValueCallback<KeyPath>) lottieValueCallback);
                }
            });
            return;
        }
        if (keyPath.getResolvedElement() != null) {
            keyPath.getResolvedElement().addValueCallback(t2, lottieValueCallback);
        } else {
            List<KeyPath> listResolveKeyPath = resolveKeyPath(keyPath);
            for (int i = 0; i < listResolveKeyPath.size(); i++) {
                listResolveKeyPath.get(i).getResolvedElement().addValueCallback(t2, lottieValueCallback);
            }
            if (!(true ^ listResolveKeyPath.isEmpty())) {
                return;
            }
        }
        invalidateSelf();
        if (t2 == LottieProperty.LJIL) {
            setProgress(getProgress());
        }
    }

    public Bitmap updateBitmap(String str, Bitmap bitmap, boolean z) {
        C1904100zXZ imageAssetManager = getImageAssetManager();
        if (imageAssetManager == null) {
            return null;
        }
        if (bitmap != null) {
            if (!z && this.asyncDrawEnabled) {
                C2368311HgY c2368311HgY = C2368421Hgj.LIZJ;
                if (c2368311HgY.LIZ && c2368311HgY.LIZLLL && c2368311HgY.LJIILL) {
                    TraceCompat.beginSection("lottie.copyUpdateBitmap");
                    Bitmap bitmapCopy = bitmap.copy(bitmap.getConfig(), false);
                    if (bitmapCopy != null) {
                        bitmap = bitmapCopy;
                    }
                    TraceCompat.endSection();
                }
            }
            if (C2368421Hgj.LIZJ.LIZ) {
                Bitmap bitmap2 = imageAssetManager.LIZLLL.get(str).getBitmap();
                imageAssetManager.LIZIZ(bitmap, str);
                bitmap = bitmap2;
            } else {
                imageAssetManager.LIZIZ(bitmap, str);
            }
        } else {
            LottieImageAsset lottieImageAsset = imageAssetManager.LIZLLL.get(str);
            bitmap = lottieImageAsset.getBitmap();
            lottieImageAsset.setBitmap(null);
        }
        invalidateSelf();
        return bitmap;
    }
}
