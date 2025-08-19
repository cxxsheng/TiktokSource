package com.bytedance.android.ec.hybrid.xelement.ecomimage;

import O.O;
import X.C0XNL;
import X.C1776740wE9;
import X.C1780770wKe;
import X.C1886380z4z;
import X.C1893350zGE;
import X.C1893360zGF;
import X.C784160Uih;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.browser.IExternalHybridServiceAdapter;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridLynxHostService;
import com.bytedance.android.ec.hybrid.ui.ECImageCustomDiskCacheHelper;
import com.bytedance.android.ec.hybrid.xelement.ecomimage.ECFrescoImageView;
import com.bytedance.android.ec.model.ECImageLoadConfig;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.references.CloseableReference;
import com.facebook.common.util.UriUtil;
import com.facebook.drawee.controller.AbstractDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.controller.ForwardingControllerListener;
import com.facebook.drawee.drawable.AutoRotateDrawable;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.postprocessors.IterativeBoxBlurPostProcessor;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.facebook.imagepipeline.request.Postprocessor;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.image.ImageUrlRedirectUtils;
import com.lynx.tasm.behavior.ui.utils.BorderRadius;
import com.lynx.tasm.event.LynxDetailEvent;
import com.lynx.tasm.ui.image.GlobalImageLoadListener;
import com.lynx.tasm.ui.image.ImageLoaderCallback;
import com.lynx.tasm.ui.image.ImageResizeMethod;
import com.lynx.tasm.ui.image.ImageResizeMode;
import com.lynx.tasm.ui.image.LynxCoverStartScaleType;
import com.lynx.tasm.ui.image.MultiPostprocessor;
import com.lynx.tasm.ui.image.fresco.BaseRoundedCornerPostprocessor;
import com.lynx.tasm.ui.image.fresco.LynxNetworkImageRequest;
import com.lynx.tasm.ui.image.helper.BigImageDrawingHelper;
import com.lynx.tasm.ui.image.helper.BitmapUtil;
import com.lynx.tasm.ui.image.helper.ByteDanceFrescoUtils;
import com.lynx.tasm.ui.image.helper.FrescoEventHelper;
import com.lynx.tasm.ui.image.helper.ImageSource;
import com.lynx.tasm.ui.image.helper.MultiSourceHelper;
import com.lynx.tasm.ui.image.helper.ResourceDrawableIdHelper;
import com.lynx.tasm.utils.ContextUtils;
import com.lynx.tasm.utils.DisplayMetricsHolder;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public class ECFrescoImageView extends SimpleDraweeView {
    public static final ConcurrentHashMap<String, C1780770wKe> sUrlImageSizeMap = new ConcurrentHashMap<>();
    public DisplayMetrics displayMetrics;
    public boolean ignoreRoundedCorner;
    public Boolean isUseRadiusBitmap;
    public BigImageDrawingHelper mBigImageHelper;
    public Bitmap.Config mBitmapConfig;
    public String mBizTag;
    public BorderRadius mBorderRadii;
    public ImageSource mCachedImageSource;
    public final Object mCallerContext;
    public String mCapInsets;
    public String mCapInsetsScale;
    public ControllerListener mControllerForTesting;
    public ControllerListener mControllerListener;
    public boolean mCoverStart;
    public ImageRequest mCurImageRequest;
    public boolean mDisableDefaultPlaceholder;
    public final AbstractDraweeControllerBuilder mDraweeControllerBuilder;
    public int mFadeDurationMs;
    public boolean mFixFrescoBug;
    public boolean mFrescoNinePatch;
    public C784160Uih mGeckoSource;
    public GlobalImageLoadListener mGlobalImageLoadListener;
    public ReadableMap mHeaders;
    public ImageSource mImagePlaceholder;
    public ImageSource mImageSource;
    public boolean mIsBorderRadiusDirty;
    public boolean mIsDirty;
    public boolean mIsFrescoAttach;
    public boolean mIsFrescoVisible;
    public boolean mIsNoSubSampleMode;
    public IterativeBoxBlurPostProcessor mIterativeBoxBlurPostProcessor;
    public ImageLoaderCallback mLoaderCallback;
    public Drawable mLoadingImageDrawable;
    public int mLoopCount;
    public LynxBaseUI mLynxBaseUI;
    public LynxContext mLynxContext;
    public boolean mNeedExtraLoadInfo;
    public int mOverlayColor;
    public String mPiercedSrc;
    public float mPreFetchHeight;
    public float mPreFetchWidth;
    public boolean mProgressiveRenderingEnabled;
    public String mRawSrc;
    public CloseableReference<?> mRef;
    public boolean mRepeat;
    public ImageResizeMethod mResizeMethod;
    public int mRetryCount;
    public ScalingUtils.ScaleType mScaleType;
    public String mSceneTag;
    public int mShowCnt;
    public int mSourceImageHeight;
    public int mSourceImageWidth;
    public final List<ImageSource> mSources;
    public long mStartTimeStamp;
    public CloseableReference<Bitmap> mTempPlaceHolder;
    public boolean mUseLocalCache;
    public HashMap<String, Object> monitorParams;

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return false;
    }

    public void markDirty() {
        this.mIsDirty = true;
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        com_bytedance_android_ec_hybrid_xelement_ecomimage_ECFrescoImageView_com_ss_android_ugc_aweme_lancet_ImageStopLossLanect_imageViewOnDetachedFromWindow(this);
    }

    public void onImageRequestLoaded() {
    }

    public void onPostprocessorPreparing(List<Postprocessor> list) {
    }

    @Override // com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_android_ec_hybrid_xelement_ecomimage_ECFrescoImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public ScalingUtils.ScaleType getFrescoScaleType() {
        return this.mScaleType;
    }

    public int getLoopCount() {
        return this.mLoopCount;
    }

    public void setFrescoAttach() {
        doAttach();
    }

    private boolean hasMultipleSources() {
        if (this.mSources.size() > 1) {
            return true;
        }
        return false;
    }

    private void onSourceSetted() {
        int i = this.mShowCnt + 1;
        this.mShowCnt = i;
        BigImageDrawingHelper bigImageDrawingHelper = this.mBigImageHelper;
        if (bigImageDrawingHelper != null) {
            bigImageDrawingHelper.setCnt(i);
        }
    }

    @Override // com.facebook.drawee.view.DraweeView
    public void onAttach() {
        this.mStartTimeStamp = System.currentTimeMillis();
        super.onAttach();
    }

    public void setFrescoVisible() {
        Drawable drawable = getDrawable();
        if (drawable != null) {
            drawable.setVisible(true, false);
        }
    }

    public void com_bytedance_android_ec_hybrid_xelement_ecomimage_ECFrescoImageView__onDetachedFromWindow$___twin___() {
        super.onDetachedFromWindow();
        if (this.mIsFrescoVisible) {
            setFrescoVisible();
        }
        if (this.mIsFrescoAttach) {
            setFrescoAttach();
        }
    }

    public void startAnimate() {
        if (getController() != null && getController().getAnimatable() != null) {
            getController().getAnimatable().start();
        }
    }

    public void stopAnimate() {
        if (getController() != null && getController().getAnimatable() != null) {
            getController().getAnimatable().stop();
        }
    }

    private boolean isSupportPostProcess() {
        ImageSource imageSource = this.mImageSource;
        if (imageSource == null) {
            return false;
        }
        String lowerCase = imageSource.getUri().toString().toLowerCase(Locale.getDefault());
        if (lowerCase.endsWith(".gif") || lowerCase.endsWith(".apng")) {
            return false;
        }
        return true;
    }

    private void setSourceImage() {
        this.mImageSource = null;
        if (this.mSources.isEmpty()) {
            return;
        }
        if (hasMultipleSources()) {
            MultiSourceHelper.MultiSourceResult bestSourceForSize = MultiSourceHelper.getBestSourceForSize(getWidth(), getHeight(), this.mSources);
            this.mImageSource = bestSourceForSize.getBestResult();
            this.mCachedImageSource = bestSourceForSize.getBestResultInCache();
            return;
        }
        this.mImageSource = this.mSources.get(0);
    }

    public void destroy() {
        BigImageDrawingHelper bigImageDrawingHelper = this.mBigImageHelper;
        if (bigImageDrawingHelper != null) {
            bigImageDrawingHelper.destroy();
        }
        CloseableReference<?> closeableReference = this.mRef;
        if (closeableReference != null) {
            closeableReference.close();
            this.mRef = null;
        }
        if (this.mTempPlaceHolder != null) {
            GenericDraweeHierarchy hierarchy = getHierarchy();
            if (hierarchy != null) {
                hierarchy.setPlaceholderImage((Drawable) null);
            }
            this.mTempPlaceHolder.close();
            this.mTempPlaceHolder = null;
        }
    }

    public String getSrc() {
        List<ImageSource> list = this.mSources;
        if (list != null && list.size() > 0 && this.mSources.get(0) != null) {
            return this.mSources.get(0).getUri().toString();
        }
        return null;
    }

    public void maybeUpdateView() {
        if ((!this.mIsDirty || hasMultipleSources() || getWidth() <= 0 || getHeight() <= 0) && this.mPreFetchWidth <= 0.0f && this.mPreFetchHeight <= 0.0f) {
            return;
        }
        if (getWidth() > 0 && getHeight() > 0) {
            maybeUpdateViewInternal(getWidth(), getHeight(), getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        } else {
            tryFetchImage((int) this.mPreFetchWidth, (int) this.mPreFetchHeight, getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
    }

    public void fixFrescoWebPBug(boolean z) {
        this.mFixFrescoBug = z;
    }

    public void recordUseRadiusBitmap(Boolean bool) {
        this.isUseRadiusBitmap = bool;
    }

    public void setBizTag(String str) {
        this.mBizTag = str;
    }

    public void setBorderColor(int i) {
        this.mIsDirty = true;
    }

    public void setBorderWidth(float f) {
        this.mIsDirty = true;
    }

    public void setDisableDefaultPlaceHolder(boolean z) {
        this.mDisableDefaultPlaceholder = z;
    }

    public void setExtraLoadInfo(boolean z) {
        this.mNeedExtraLoadInfo = z;
    }

    public void setFadeDuration(int i) {
        this.mFadeDurationMs = i;
    }

    public void setFrescoNinePatch(boolean z) {
        this.mFrescoNinePatch = z;
    }

    public void setGeckoSource(C784160Uih c784160Uih) {
        this.mGeckoSource = c784160Uih;
    }

    public void setHeaders(ReadableMap readableMap) {
        this.mHeaders = readableMap;
    }

    public void setIgnoreRoundedCorner(boolean z) {
        this.ignoreRoundedCorner = z;
    }

    public void setImageLoaderCallback(ImageLoaderCallback imageLoaderCallback) {
        this.mLoaderCallback = imageLoaderCallback;
    }

    public void setLocalCache(boolean z) {
        this.mUseLocalCache = z;
    }

    public void setLoopCount(int i) {
        this.mLoopCount = i;
    }

    public void setNoSubSampleMode(boolean z) {
        this.mIsNoSubSampleMode = z;
    }

    public void setPreFetchHeight(float f) {
        this.mPreFetchHeight = f;
    }

    public void setPreFetchWidth(float f) {
        this.mPreFetchWidth = f;
    }

    public void setProgressiveRenderingEnabled(boolean z) {
        this.mProgressiveRenderingEnabled = z;
    }

    public void setRepeat(boolean z) {
        this.mRepeat = z;
    }

    public void setSceneTag(String str) {
        this.mSceneTag = str;
    }

    public class ImageHelperCallback implements BigImageDrawingHelper.ImageLoaderCallback {
        @Override // com.lynx.tasm.ui.image.helper.BigImageDrawingHelper.ImageLoaderCallback
        public void onImageLoadFailed(String str) {
        }

        public ImageHelperCallback() {
        }

        @Override // com.lynx.tasm.ui.image.helper.BigImageDrawingHelper.ImageLoaderCallback
        public void onImageLoadSuccess(BigImageDrawingHelper.Tile tile) {
            if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                ECFrescoImageView.this.invalidate();
            } else {
                ECFrescoImageView.this.postInvalidate();
            }
        }
    }

    public static void com_bytedance_android_ec_hybrid_xelement_ecomimage_ECFrescoImageView_com_ss_android_ugc_aweme_lancet_ImageStopLossLanect_imageViewOnDetachedFromWindow(ECFrescoImageView eCFrescoImageView) {
        eCFrescoImageView.com_bytedance_android_ec_hybrid_xelement_ecomimage_ECFrescoImageView__onDetachedFromWindow$___twin___();
        ImageStopLossLanect.clearImage(eCFrescoImageView);
    }

    public ImageRequestBuilder createImageRequestBuilder(Uri uri) {
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uri);
        ByteDanceFrescoUtils.fixAnimationBug(imageRequestBuilderNewBuilderWithSource);
        return imageRequestBuilderNewBuilderWithSource;
    }

    public void setBitmapConfig(Bitmap.Config config) {
        this.mBitmapConfig = config;
        this.mIsDirty = true;
    }

    public void setBorderRadius(BorderRadius borderRadius) {
        this.mBorderRadii = borderRadius;
        this.mIsDirty = true;
        this.mIsBorderRadiusDirty = true;
    }

    public void setCapInsets(String str) {
        this.mCapInsets = str;
        this.mIsDirty = true;
    }

    public void setCapInsetsScale(String str) {
        this.mCapInsetsScale = str;
        this.mIsDirty = true;
    }

    public void setCoverStart(boolean z) {
        this.mCoverStart = z;
        this.mIsDirty = true;
    }

    public void setMonitorParams(Map<String, Object> map) {
        this.monitorParams.putAll(map);
    }

    public void setOverlayColor(int i) {
        this.mOverlayColor = i;
        this.mIsDirty = true;
    }

    public void setPlaceholder(String str) {
        setPlaceholder(str, true);
    }

    public void setResizeMethod(ImageResizeMethod imageResizeMethod) {
        this.mResizeMethod = imageResizeMethod;
        this.mIsDirty = true;
    }

    public void setScaleType(ScalingUtils.ScaleType scaleType) {
        this.mScaleType = scaleType;
        this.mIsDirty = true;
    }

    public void setControllerListener(ControllerListener controllerListener) {
        this.mControllerForTesting = controllerListener;
        this.mIsDirty = true;
        maybeUpdateView();
    }

    public static GenericDraweeHierarchy buildHierarchy(Context context) {
        GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(context.getResources());
        genericDraweeHierarchyBuilder.setRoundingParams(RoundingParams.fromCornersRadius(0.0f));
        return genericDraweeHierarchyBuilder.build();
    }

    private void warnImageSource(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Warning: Image source \"");
        sb.append(str);
        sb.append("\" doesn't exist");
        LLog.w("Lynx", StringBuilderCache.release(sb));
    }

    public void setBlurRadius(int i) {
        if (i == 0) {
            this.mIterativeBoxBlurPostProcessor = null;
        } else {
            this.mIterativeBoxBlurPostProcessor = new IterativeBoxBlurPostProcessor(i);
        }
        this.mIsDirty = true;
    }

    public void setLoadingIndicatorSource(String str) {
        AutoRotateDrawable autoRotateDrawable;
        Drawable resourceDrawable = ResourceDrawableIdHelper.getInstance().getResourceDrawable(getContext(), str);
        if (resourceDrawable != null) {
            autoRotateDrawable = new AutoRotateDrawable(resourceDrawable, 1000);
        } else {
            autoRotateDrawable = null;
        }
        this.mLoadingImageDrawable = autoRotateDrawable;
        this.mIsDirty = true;
    }

    public void setPiercedSrc(String str) {
        this.mPiercedSrc = str;
        if (str.equals(this.mRawSrc)) {
            setSrc("", false);
        }
    }

    public void setSrc(String str) {
        this.mRawSrc = str;
        this.mRetryCount = 1;
        if (str != null && str.equals(this.mPiercedSrc)) {
            setSrc("", false);
        } else {
            setSrc(str, true);
        }
    }

    public void setSrcSkippingRedirection(String str) {
        if (str != null && str.equals(this.mPiercedSrc)) {
            setSrc("", false);
        } else {
            setSrc(str, false);
        }
    }

    private boolean shouldResize(ImageSource imageSource) {
        if (imageSource == null) {
            return false;
        }
        ImageResizeMethod imageResizeMethod = this.mResizeMethod;
        if (imageResizeMethod == ImageResizeMethod.AUTO) {
            if (!UriUtil.isLocalContentUri(imageSource.getUri()) && !UriUtil.isLocalFileUri(imageSource.getUri())) {
                return false;
            }
            return true;
        }
        if (imageResizeMethod != ImageResizeMethod.RESIZE) {
            return false;
        }
        return true;
    }

    public boolean com_bytedance_android_ec_hybrid_xelement_ecomimage_ECFrescoImageView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        try {
            return super.onTouchEvent(motionEvent);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.hy.xe.eco56.ECFrescoImageView", "com_bytedance_android_ec_hybrid_xelement_ecomimage_ECFrescoImageView__onTouchEvent$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            LLog.e("Lynx EcFrescoImageView", O.C("catch onTouchEvent exception: ", th.toString()));
            return false;
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (C1893360zGF.LIZ() && this.displayMetrics != null) {
            float f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density;
            int i = (int) (configuration.screenWidthDp * f);
            int i2 = (int) (configuration.screenHeightDp * f);
            DisplayMetrics displayMetrics = this.displayMetrics;
            if (i != displayMetrics.widthPixels || i2 != displayMetrics.heightPixels) {
                displayMetrics.widthPixels = i;
                displayMetrics.heightPixels = i2;
            }
        }
    }

    public boolean retryWithRawSrc(String str) {
        if (str != null && str.equals(this.mRawSrc) && str.startsWith("http")) {
            int i = this.mRetryCount;
            this.mRetryCount = i - 1;
            if (i > 0) {
                setSrc(str, false);
                maybeUpdateView();
                return true;
            }
        }
        return false;
    }

    public void setSource(String str) {
        this.mSources.clear();
        if (str != null) {
            ImageSource imageSource = new ImageSource(getContext(), str);
            this.mSources.add(imageSource);
            if (Uri.EMPTY.equals(imageSource.getUri())) {
                warnImageSource(str);
            }
        }
        onSourceSetted();
        this.mIsDirty = true;
    }

    private float[] adjustBorderRadiusArrayWithPadding(float[] fArr) {
        if (fArr != null && fArr.length == 8) {
            float[] fArr2 = new float[8];
            int i = 0;
            fArr2[0] = getPaddingLeft();
            fArr2[1] = getPaddingTop();
            fArr2[2] = getPaddingRight();
            fArr2[3] = getPaddingTop();
            fArr2[4] = getPaddingRight();
            fArr2[5] = getPaddingBottom();
            fArr2[6] = getPaddingLeft();
            fArr2[7] = getPaddingBottom();
            do {
                fArr2[i] = Math.max(0.0f, fArr[i] - fArr2[i]);
                i++;
            } while (i < 8);
            return fArr2;
        }
        return null;
    }

    public void setSource(ReadableArray readableArray) {
        this.mSources.clear();
        if (readableArray != null && readableArray.size() != 0) {
            if (readableArray.size() == 1) {
                String string = readableArray.getMap(0).getString("uri");
                ImageSource imageSource = new ImageSource(getContext(), string);
                this.mSources.add(imageSource);
                if (Uri.EMPTY.equals(imageSource.getUri())) {
                    warnImageSource(string);
                }
            } else {
                for (int i = 0; i < readableArray.size(); i++) {
                    ReadableMap map = readableArray.getMap(i);
                    String string2 = map.getString("uri");
                    ImageSource imageSource2 = new ImageSource(getContext(), string2, map.getDouble("width"), map.getDouble("height"));
                    this.mSources.add(imageSource2);
                    if (Uri.EMPTY.equals(imageSource2.getUri())) {
                        warnImageSource(string2);
                    }
                }
            }
        }
        onSourceSetted();
        this.mIsDirty = true;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        IHybridLynxHostService iHybridLynxHostServiceLIZLLL;
        Bitmap underlyingBitmap;
        ImageLoaderCallback imageLoaderCallback = this.mLoaderCallback;
        if (imageLoaderCallback != null) {
            imageLoaderCallback.onImageDstSize(getWidth(), getHeight());
            if (this.mLoaderCallback.isPendingLoad()) {
                return;
            }
        }
        CloseableReference<?> closeableReference = this.mRef;
        if (closeableReference != null && closeableReference.isValid() && this.mUseLocalCache) {
            Object obj = this.mRef.get();
            if (obj instanceof CloseableBitmap) {
                underlyingBitmap = ((CloseableBitmap) obj).getUnderlyingBitmap();
            } else if (obj instanceof Bitmap) {
                underlyingBitmap = (Bitmap) obj;
            }
            if (underlyingBitmap != null) {
                LLog.i("Lynx Android Image", "draw image from local cache");
                if (BaseRoundedCornerPostprocessor.customDraw(canvas.getWidth(), canvas.getHeight(), underlyingBitmap.getWidth(), underlyingBitmap.getHeight(), this.mScaleType, this.mCapInsets, this.mCapInsetsScale, canvas, underlyingBitmap)) {
                    return;
                }
            }
        }
        if (!this.mFrescoNinePatch && this.mCapInsets != null) {
            LLog.i("Lynx Android Image", "load origin bitmap to draw image with cap-insets");
            if (this.mBigImageHelper == null) {
                this.mBigImageHelper = new BigImageDrawingHelper(new ImageHelperCallback(), this.mShowCnt);
            }
            if (this.mBigImageHelper.drawImageWithCapInsets(getContext(), canvas, this.mCurImageRequest, new BigImageDrawingHelper.ImageBaseData(this.mShowCnt, getWidth(), getHeight(), this.mRepeat, this.mScaleType, getSrc(), BigImageDrawingHelper.getMaxBitmapDimensions(canvas), this.mCapInsets, this.mCapInsetsScale))) {
                return;
            }
        }
        TraceEvent.beginSection("EcFrescoImageView.onDraw");
        if (this.mIsNoSubSampleMode || (getController() != null && getController().getAnimatable() == null && this.mCapInsets == null)) {
            if (this.mBigImageHelper == null) {
                this.mBigImageHelper = new BigImageDrawingHelper(new ImageHelperCallback(), this.mShowCnt);
            }
            BigImageDrawingHelper.ImageBaseData imageBaseData = new BigImageDrawingHelper.ImageBaseData(this.mShowCnt, getWidth(), getHeight(), this.mRepeat, this.mScaleType, getSrc(), BigImageDrawingHelper.getMaxBitmapDimensions(canvas), this.mCapInsets, this.mCapInsetsScale);
            if (this.mIsNoSubSampleMode && this.mBigImageHelper.drawImageWithoutSubSample(getContext(), canvas, this.mCurImageRequest, imageBaseData)) {
                TraceEvent.endSection("EcFrescoImageView.onDraw");
                return;
            }
            if (C1893360zGF.LIZ()) {
                if (this.displayMetrics == null) {
                    this.displayMetrics = DisplayMetricsHolder.getRealScreenDisplayMetrics(getContext());
                }
                try {
                    iHybridLynxHostServiceLIZLLL = ECHybrid.INSTANCE.LIZLLL();
                } catch (Exception e) {
                    e = e;
                }
                try {
                    if (iHybridLynxHostServiceLIZLLL != null) {
                        if (iHybridLynxHostServiceLIZLLL.drawBigImage(this.mBigImageHelper, getContext(), canvas, this.mCurImageRequest, imageBaseData, this.displayMetrics)) {
                            TraceEvent.endSection("EcFrescoImageView.onDraw");
                            return;
                        }
                    } else if (this.mBigImageHelper.drawBigImage(getContext(), canvas, this.mCurImageRequest, imageBaseData)) {
                        TraceEvent.endSection("EcFrescoImageView.onDraw");
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    CatcherTrace.reportThrowable(e, "c.b.a.e.hy.xe.eco56.ECFrescoImageView", "odra", "java/lang/Exception", ProfileManager.VERSION);
                    LLog.e("EcFrescoImageView#drawBigImage", e.getMessage());
                    if (this.mBigImageHelper.drawBigImage(getContext(), canvas, this.mCurImageRequest, imageBaseData)) {
                        TraceEvent.endSection("EcFrescoImageView.onDraw");
                        return;
                    }
                    super.onDraw(canvas);
                    TraceEvent.endSection("EcFrescoImageView.onDraw");
                }
            } else if (this.mBigImageHelper.drawBigImage(getContext(), canvas, this.mCurImageRequest, imageBaseData)) {
                TraceEvent.endSection("EcFrescoImageView.onDraw");
                return;
            }
        }
        try {
            super.onDraw(canvas);
        } catch (OutOfMemoryError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.e.hy.xe.eco56.ECFrescoImageView", "odra", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
            LLog.e("EcFrescoImageView", e3.getMessage());
        }
        TraceEvent.endSection("EcFrescoImageView.onDraw");
    }

    public int bitmapMemorySize(int i, int i2) {
        Bitmap.Config config = this.mBitmapConfig;
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        return BitmapUtil.getSizeInByteForBitmap(i, i2, config);
    }

    /* loaded from: classes30.dex */
    public static class RoundedCornerPostprocessor extends BaseRoundedCornerPostprocessor {
        public final String mUrl;

        @Override // com.lynx.tasm.ui.image.fresco.BaseRoundedCornerPostprocessor, com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
        public CloseableReference<Bitmap> process(Bitmap bitmap, PlatformBitmapFactory platformBitmapFactory) {
            ConcurrentHashMap<String, C1780770wKe> concurrentHashMap = ECFrescoImageView.sUrlImageSizeMap;
            if (!concurrentHashMap.containsKey(this.mUrl)) {
                concurrentHashMap.put(this.mUrl, new C1780770wKe(bitmap.getWidth(), bitmap.getHeight()));
            }
            return super.process(bitmap, platformBitmapFactory);
        }

        public RoundedCornerPostprocessor(String str, int i, int i2, int i3, int i4, int i5, int i6, float[] fArr, ScalingUtils.ScaleType scaleType, String str2, String str3, Bitmap.Config config) {
            super(str, i, i2, i3, i4, i5, i6, fArr, scaleType, str2, str3, config);
            this.mUrl = str;
        }
    }

    public static boolean com_bytedance_android_ec_hybrid_xelement_ecomimage_ECFrescoImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(ECFrescoImageView eCFrescoImageView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(eCFrescoImageView.com_bytedance_android_ec_hybrid_xelement_ecomimage_ECFrescoImageView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, eCFrescoImageView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.hy.xe.eco56.ECFrescoImageView", "com_bytedance_android_ec_hybrid_xelement_ecomimage_ECFrescoImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private String conversionUrlToGeckoUrl(String str, String str2) {
        IExternalHybridServiceAdapter iExternaHybridService;
        LynxContext lynxContext = ContextUtils.toLynxContext(getContext());
        if (lynxContext == null) {
            return "";
        }
        String templateUrl = lynxContext.getTemplateUrl();
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService == null || (iExternaHybridService = iAdapterService.getIExternaHybridService()) == null) {
            return "";
        }
        return iExternaHybridService.tranceUrlToGeckoUrl(templateUrl, str, str2);
    }

    public void setPlaceholder(String str, boolean z) {
        if (z) {
            str = ImageUrlRedirectUtils.redirectUrl(getContext(), str);
        }
        if (str != null && !str.isEmpty()) {
            ImageSource imageSource = new ImageSource(getContext(), str);
            this.mImagePlaceholder = imageSource;
            if (Uri.EMPTY.equals(imageSource.getUri())) {
                warnImageSource(str);
            }
        }
        this.mIsDirty = true;
    }

    public void tryFetchImageFromLocalCache(int i, int i2) {
        ImageSource imageSource = this.mImageSource;
        if (imageSource != null && imageSource.getSource() != null && this.mUseLocalCache && getContext() != null) {
            String source = this.mImageSource.getSource();
            ImageUrlRedirectUtils.loadImage(getContext(), null, source, i, i2, null, new C1893350zGE(this, source));
        }
    }

    private C1886380z4z constructContext(int i, int i2) {
        C1886380z4z c1886380z4z = new C1886380z4z(this.mBizTag, this.mSceneTag);
        c1886380z4z.LIZLLL = "lynx";
        for (String str : this.monitorParams.keySet()) {
            Object obj = this.monitorParams.get(str);
            if (obj != null) {
                c1886380z4z.recordBizCategory(str, obj);
            }
        }
        c1886380z4z.LJ("height", String.valueOf(i));
        c1886380z4z.LJ("width", String.valueOf(i2));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append("*");
        sb.append(i2);
        c1886380z4z.LJ("image-size", StringBuilderCache.release(sb));
        Object obj2 = this.monitorParams.get("use_image_sr");
        if (obj2 != null) {
            c1886380z4z.LJ("use_image_sr", obj2);
        }
        return c1886380z4z;
    }

    private ECUrlModel constructEcImageModel(int i, int i2) {
        ECUrlModel eCUrlModel = new ECUrlModel();
        LinkedList linkedList = new LinkedList();
        ImageSource imageSource = this.mImageSource;
        if (imageSource != null) {
            if (imageSource.getUri() != null) {
                String string = this.mImageSource.getUri().toString();
                C784160Uih c784160Uih = this.mGeckoSource;
                if (c784160Uih != null && !c784160Uih.LIZ.isEmpty() && !this.mGeckoSource.LIZIZ.isEmpty()) {
                    C784160Uih c784160Uih2 = this.mGeckoSource;
                    String strConversionUrlToGeckoUrl = conversionUrlToGeckoUrl(c784160Uih2.LIZ, c784160Uih2.LIZIZ);
                    if (!strConversionUrlToGeckoUrl.isEmpty()) {
                        string = Uri.fromFile(new File(strConversionUrlToGeckoUrl)).toString();
                    }
                }
                linkedList.add(string);
                eCUrlModel.setUrlList(linkedList);
                eCUrlModel.setUri(string);
            }
            eCUrlModel.setSize(Double.valueOf(this.mImageSource.getSize()).longValue());
        }
        eCUrlModel.setHeight(i);
        eCUrlModel.setWidth(i2);
        return eCUrlModel;
    }

    private void setSrc(String str, boolean z) {
        if (z) {
            str = ImageUrlRedirectUtils.redirectUrl(getContext(), str);
        }
        this.mSources.clear();
        if (str != null && !str.isEmpty()) {
            ImageSource imageSource = new ImageSource(getContext(), str);
            this.mSources.add(imageSource);
            if (Uri.EMPTY.equals(imageSource.getUri())) {
                warnImageSource(str);
            }
        } else {
            setController(null);
        }
        onSourceSetted();
        CloseableReference<?> closeableReference = this.mRef;
        if (closeableReference != null) {
            closeableReference.close();
            this.mRef = null;
        }
        if (this.mTempPlaceHolder != null) {
            GenericDraweeHierarchy hierarchy = getHierarchy();
            if (hierarchy != null) {
                hierarchy.setPlaceholderImage((Drawable) null);
            }
            this.mTempPlaceHolder.close();
            this.mTempPlaceHolder = null;
        }
        this.mIsDirty = true;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        boolean z;
        super.onSizeChanged(i, i2, i3, i4);
        if (i > 0 && i2 > 0) {
            if (!this.mIsDirty && !hasMultipleSources()) {
                z = false;
            } else {
                z = true;
            }
            this.mIsDirty = z;
            maybeUpdateView();
        }
    }

    private JSONObject getSizeInfo(int i, int i2, int i3, int i4) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("viewWidth", i);
            jSONObject.put("viewHeight", i2);
            jSONObject.put("width", i3);
            jSONObject.put("height", i4);
            Bitmap.Config config = this.mBitmapConfig;
            if (config == null) {
                config = Bitmap.Config.ARGB_8888;
            }
            jSONObject.put("config", config);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.hy.xe.eco56.ECFrescoImageView", "getSizeInfo", "org/json/JSONException", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return null;
        }
    }

    public ECFrescoImageView(Context context, AbstractDraweeControllerBuilder abstractDraweeControllerBuilder, GlobalImageLoadListener globalImageLoadListener, Object obj, LynxBaseUI lynxBaseUI) {
        super(context, buildHierarchy(context));
        this.mResizeMethod = ImageResizeMethod.RESIZE;
        this.mLoopCount = 0;
        this.mSourceImageWidth = 0;
        this.mSourceImageHeight = 0;
        this.mPreFetchWidth = -1.0f;
        this.mPreFetchHeight = -1.0f;
        this.mUseLocalCache = false;
        this.ignoreRoundedCorner = false;
        this.mIsFrescoVisible = false;
        this.mIsFrescoAttach = false;
        this.mFrescoNinePatch = false;
        this.mBizTag = "";
        this.mSceneTag = "";
        this.mGeckoSource = null;
        this.displayMetrics = null;
        this.isUseRadiusBitmap = Boolean.TRUE;
        this.mFadeDurationMs = -1;
        this.mBorderRadii = null;
        this.mCapInsets = null;
        this.mCapInsetsScale = null;
        this.mIsNoSubSampleMode = false;
        this.mRef = null;
        this.mBitmapConfig = null;
        this.monitorParams = new HashMap<>();
        this.mDisableDefaultPlaceholder = false;
        this.mTempPlaceHolder = null;
        this.mLynxContext = null;
        this.mLynxBaseUI = null;
        this.mLynxContext = ContextUtils.toLynxContext(context);
        this.mScaleType = ImageResizeMode.defaultValue();
        this.mDraweeControllerBuilder = abstractDraweeControllerBuilder;
        this.mGlobalImageLoadListener = globalImageLoadListener;
        this.mCallerContext = obj;
        this.mSources = new LinkedList();
        this.mShowCnt = 0;
        this.mRepeat = false;
        this.mCoverStart = false;
        this.mLynxBaseUI = lynxBaseUI;
    }

    public void tryFetchImage(int i, int i2, int i3, int i4, int i5, int i6) {
        maybeUpdateViewInternal(i, i2, i3, i4, i5, i6);
    }

    private void maybeUpdateViewInternal(int i, int i2, int i3, int i4, int i5, int i6) {
        boolean z;
        float[] fArrAdjustBorderRadiusArrayWithPadding;
        Postprocessor postprocessor;
        int i7;
        int i8;
        ECImageLoadConfig value;
        ImageSource imageSource;
        RoundingParams roundingParamsFromCornersRadius;
        setSourceImage();
        ImageSource imageSource2 = this.mImageSource;
        if (imageSource2 == null && this.mImagePlaceholder == null) {
            return;
        }
        boolean zShouldResize = shouldResize(imageSource2);
        if (zShouldResize && (i <= 0 || i2 <= 0)) {
            return;
        }
        tryFetchImageFromLocalCache(i, i2);
        GenericDraweeHierarchy hierarchy = getHierarchy();
        if (!this.mFixFrescoBug) {
            hierarchy.setActualImageScaleType(this.mScaleType);
        }
        ScalingUtils.ScaleType scaleType = this.mScaleType;
        ScalingUtils.ScaleType scaleType2 = ScalingUtils.ScaleType.CENTER_CROP;
        if (scaleType == scaleType2 && this.mCoverStart) {
            LynxCoverStartScaleType lynxCoverStartScaleType = new LynxCoverStartScaleType();
            this.mScaleType = lynxCoverStartScaleType;
            hierarchy.setActualImageScaleType(lynxCoverStartScaleType);
        }
        Drawable drawable = this.mLoadingImageDrawable;
        if (drawable != null) {
            hierarchy.setPlaceholderImage(drawable, ScalingUtils.ScaleType.CENTER);
        }
        ScalingUtils.ScaleType scaleType3 = this.mScaleType;
        if (scaleType3 != scaleType2 && scaleType3 != ScalingUtils.ScaleType.FOCUS_CROP) {
            z = true;
        } else {
            z = false;
        }
        BorderRadius borderRadius = this.mBorderRadii;
        if (borderRadius != null) {
            if (borderRadius.updateSize(i + i3 + i5, i2 + i4 + i6)) {
                this.mIsBorderRadiusDirty = true;
            }
            fArrAdjustBorderRadiusArrayWithPadding = adjustBorderRadiusArrayWithPadding(this.mBorderRadii.getArray());
        } else {
            fArrAdjustBorderRadiusArrayWithPadding = null;
        }
        if (this.mIsBorderRadiusDirty) {
            if (!z && fArrAdjustBorderRadiusArrayWithPadding != null) {
                roundingParamsFromCornersRadius = RoundingParams.fromCornersRadii(fArrAdjustBorderRadiusArrayWithPadding);
            } else {
                roundingParamsFromCornersRadius = RoundingParams.fromCornersRadius(0.0f);
            }
            int i9 = this.mOverlayColor;
            if (i9 != 0) {
                roundingParamsFromCornersRadius.setOverlayColor(i9);
            } else {
                roundingParamsFromCornersRadius.setRoundingMethod(RoundingParams.RoundingMethod.BITMAP_ONLY);
            }
            hierarchy.setRoundingParams(roundingParamsFromCornersRadius);
            this.mIsBorderRadiusDirty = true;
        }
        int i10 = this.mFadeDurationMs;
        if (i10 < 0) {
            i10 = 0;
        }
        hierarchy.setFadeDuration(i10);
        ImageRequest imageRequestCreateImageRequest = createImageRequest(this.mImageSource, i, i2, 0, 0, 0, 0, fArrAdjustBorderRadiusArrayWithPadding, this.mScaleType);
        this.mCurImageRequest = imageRequestCreateImageRequest;
        ImageRequest imageRequestCreateImageRequest2 = createImageRequest(this.mCachedImageSource, i, i2, 0, 0, 0, 0, fArrAdjustBorderRadiusArrayWithPadding, this.mScaleType);
        ImageRequest imageRequestCreateImageRequest3 = createImageRequest(this.mImagePlaceholder, i, i2, 0, 0, 0, 0, fArrAdjustBorderRadiusArrayWithPadding, this.mScaleType);
        if (imageRequestCreateImageRequest2 == null) {
            imageRequestCreateImageRequest2 = imageRequestCreateImageRequest3;
        }
        GlobalImageLoadListener globalImageLoadListener = this.mGlobalImageLoadListener;
        if (globalImageLoadListener != null && (imageSource = this.mImageSource) != null) {
            globalImageLoadListener.onLoadAttempt(imageSource.getUri());
        }
        final WeakReference weakReference = new WeakReference(this);
        final String str = this.mRawSrc;
        this.mStartTimeStamp = System.currentTimeMillis();
        this.mControllerListener = new BaseControllerListener<ImageInfo>() { // from class: X.0zFO
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onSubmit(String str2, Object obj) {
                LLog.e("EcFrescoImageView", "onFinalImageSet");
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str2, Throwable th) {
                if (this.LIZJ.retryWithRawSrc(str)) {
                    return;
                }
                ECFrescoImageView eCFrescoImageView = this.LIZJ;
                eCFrescoImageView.mIsDirty = true;
                if (eCFrescoImageView.mLoaderCallback != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Android EcFrescoImageView loading image failed, and the url is ");
                    sb.append(this.LIZJ.getSrc());
                    sb.append(". The Fresco throw error msg is ");
                    sb.append(th.getMessage());
                    this.LIZJ.mLoaderCallback.onImageLoadFailed(StringBuilderCache.release(sb));
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onFailed src:");
                sb2.append(str);
                sb2.append("with reason");
                sb2.append(th.getMessage());
                LLog.e("EcFrescoImageView", StringBuilderCache.release(sb2));
            }

            /* JADX WARN: Removed duplicated region for block: B:40:0x00f8  */
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onFinalImageSet(java.lang.String r12, java.lang.Object r13, android.graphics.drawable.Animatable r14) {
                /*
                    Method dump skipped, instructions count: 267
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1892830zFO.onFinalImageSet(java.lang.String, java.lang.Object, android.graphics.drawable.Animatable):void");
            }
        };
        if (imageRequestCreateImageRequest != null && imageRequestCreateImageRequest.getPostprocessor() != null) {
            postprocessor = imageRequestCreateImageRequest.getPostprocessor();
        } else {
            postprocessor = null;
        }
        if (zShouldResize) {
            i7 = i;
            i8 = i2;
        } else {
            i7 = 0;
            i8 = 0;
        }
        if (!this.isUseRadiusBitmap.booleanValue() && this.mScaleType != scaleType2) {
            value = null;
        } else {
            value = ECImageLoadConfig.LIZIZ.getValue();
        }
        ECUrlModel eCUrlModelConstructEcImageModel = constructEcImageModel(i2, i);
        Lazy lazy = ECImageCustomDiskCacheHelper.LIZ;
        String strLIZ = ECImageCustomDiskCacheHelper.LIZ(this.mBizTag, this.mSceneTag, eCUrlModelConstructEcImageModel.getUri());
        if (this.mControllerForTesting == null) {
            ImageExtensionsKt.LJIILLIIL(this, eCUrlModelConstructEcImageModel, imageRequestCreateImageRequest2, constructContext(i2, i), Integer.valueOf(i7), Integer.valueOf(i8), this.mBitmapConfig, postprocessor, this.mControllerListener, true, null, null, strLIZ, value);
        } else {
            ForwardingControllerListener forwardingControllerListener = new ForwardingControllerListener();
            forwardingControllerListener.addListener(this.mControllerListener);
            forwardingControllerListener.addListener(this.mControllerForTesting);
            ImageExtensionsKt.LJIILLIIL(this, eCUrlModelConstructEcImageModel, imageRequestCreateImageRequest2, constructContext(i2, i), Integer.valueOf(i7), Integer.valueOf(i8), this.mBitmapConfig, postprocessor, forwardingControllerListener, true, null, null, strLIZ, value);
        }
        this.mIsDirty = false;
    }

    public void sendLoadEventWithExtraInfo(int i, int i2, int i3, int i4, long j, long j2, boolean z) {
        String str;
        String str2;
        if (this.mLynxContext != null && this.mLynxBaseUI != null) {
            int iBitmapMemorySize = bitmapMemorySize(i3, i4);
            long j3 = j2 - j;
            if (this.mImageSource != null && (str2 = this.mRawSrc) != null) {
                if (str2.startsWith("data")) {
                    str = "base64";
                } else if (this.mRawSrc.startsWith("http") && this.mImageSource.getSource().equals(this.mRawSrc)) {
                    str = "cdn";
                } else {
                    str = "local resource";
                }
            } else {
                str = "";
            }
            JSONObject reportData = FrescoEventHelper.getReportData(this.mLynxContext, this.mRawSrc, true, z, j, j3, j3, j2, iBitmapMemorySize, getSizeInfo(i, i2, i3, i4));
            if (reportData != null) {
                LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(this.mLynxBaseUI.getSign(), TrackLoadSettingsAtom.TYPE);
                Iterator<String> itKeys = reportData.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    lynxDetailEvent.addDetail(next, reportData.opt(next));
                }
                lynxDetailEvent.addDetail("resourceFrom", str);
                lynxDetailEvent.addDetail("width", Integer.valueOf(i3));
                lynxDetailEvent.addDetail("height", Integer.valueOf(i4));
                this.mLynxContext.getEventEmitter().sendCustomEvent(lynxDetailEvent);
            }
        }
    }

    public ImageRequest createImageRequest(ImageSource imageSource, int i, int i2, int i3, int i4, int i5, int i6, float[] fArr, ScalingUtils.ScaleType scaleType) {
        boolean z;
        Postprocessor postprocessorFrom;
        ResizeOptions resizeOptions;
        Postprocessor postprocessorLJIIJJI;
        if (imageSource == null) {
            return null;
        }
        boolean zShouldResize = shouldResize(imageSource);
        if (scaleType != ScalingUtils.ScaleType.CENTER_CROP && scaleType != ScalingUtils.ScaleType.FOCUS_CROP) {
            z = true;
        } else {
            z = false;
        }
        LinkedList linkedList = new LinkedList();
        if (!this.ignoreRoundedCorner && z) {
            linkedList.add(new RoundedCornerPostprocessor(imageSource.getUri().toString(), i, i2, i3, i4, i5, i6, fArr, scaleType, this.mCapInsets, this.mCapInsetsScale, this.mBitmapConfig));
        }
        IterativeBoxBlurPostProcessor iterativeBoxBlurPostProcessor = this.mIterativeBoxBlurPostProcessor;
        if (iterativeBoxBlurPostProcessor != null) {
            linkedList.add(iterativeBoxBlurPostProcessor);
        }
        if (ImageExtensionsKt.LIZJ(imageSource.getSource(), this.mBizTag, this.mSceneTag) && (postprocessorLJIIJJI = ImageExtensionsKt.LJIIJJI()) != null) {
            linkedList.add(postprocessorLJIIJJI);
            this.monitorParams.put("use_image_sr", ProfileManager.VERSION);
        }
        onPostprocessorPreparing(linkedList);
        if (ProfileManager.VERSION.equals(this.monitorParams.get("use_image_sr"))) {
            postprocessorFrom = C1776740wE9.LIZ(linkedList);
        } else {
            postprocessorFrom = MultiPostprocessor.from(linkedList);
        }
        if (zShouldResize) {
            resizeOptions = new ResizeOptions(i, i2);
        } else {
            resizeOptions = null;
        }
        Bitmap.Config config = this.mBitmapConfig;
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        ImageRequestBuilder imageRequestBuilderCreateImageRequestBuilder = createImageRequestBuilder(imageSource.getUri());
        imageRequestBuilderCreateImageRequestBuilder.setResizeOptions(resizeOptions);
        imageRequestBuilderCreateImageRequestBuilder.setAutoRotateEnabled(true);
        ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
        imageDecodeOptionsBuilder.setBitmapConfig(config);
        imageRequestBuilderCreateImageRequestBuilder.setImageDecodeOptions(imageDecodeOptionsBuilder.build());
        imageRequestBuilderCreateImageRequestBuilder.setProgressiveRenderingEnabled(this.mProgressiveRenderingEnabled);
        if (isSupportPostProcess()) {
            imageRequestBuilderCreateImageRequestBuilder.setPostprocessor(postprocessorFrom);
        }
        return LynxNetworkImageRequest.fromBuilderWithHeaders(imageRequestBuilderCreateImageRequestBuilder, this.mHeaders);
    }
}
