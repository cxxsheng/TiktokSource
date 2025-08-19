package com.bytedance.android.ec.hybrid.xelement.ecomimage;

import X.C1516360pSB;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.ec.hybrid.xelement.ecomimage.ECFrescoImageView;
import com.bytedance.android.ec.hybrid.xelement.ecomimage.ECLynxImage;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.controller.AbstractDraweeControllerBuilder;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.lynx.react.bridge.Dynamic;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.ScrollStateChangeListener;
import com.lynx.tasm.behavior.ui.image.AbsUIImage;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxDetailEvent;
import com.lynx.tasm.event.LynxInternalEvent;
import com.lynx.tasm.ui.image.ImageLoaderCallback;
import com.lynx.tasm.ui.image.ImageResizeMode;
import com.lynx.tasm.utils.UnitUtils;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.Map;

/* loaded from: classes32.dex */
public class ECLynxImage<T extends ECFrescoImageView> extends AbsUIImage<T> {
    public AbstractDraweeControllerBuilder mDraweeControllerBuilder;
    public boolean mHasPendingPlaceholder;
    public boolean mHasPendingSource;
    public int mImageDstHeight;
    public int mImageDstWidth;
    public boolean mIsNoSubSampleMode;
    public String mOriginPlaceholder;
    public boolean mPendingLoad;
    public int mScrollState;
    public ScrollStateChangeListener mScrollStateChangeListener;
    public boolean mSkipRedirection;
    public String mSources;
    public boolean mSuspendable;

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void renderIfNeeded() {
        reloadImage();
    }

    public class InnerLoaderCallback extends ImageLoaderCallback {
        @Override // com.lynx.tasm.ui.image.ImageLoaderCallback
        public boolean isPendingLoad() {
            return ECLynxImage.this.mPendingLoad;
        }

        public InnerLoaderCallback() {
        }

        @Override // com.lynx.tasm.ui.image.ImageLoaderCallback
        public void onImageLoadFailed(String str) {
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(ECLynxImage.this.getSign(), "error");
            lynxDetailEvent.addDetail(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
            ECLynxImage.this.getLynxContext().getEventEmitter().sendCustomEvent(lynxDetailEvent);
            ECLynxImage.this.getLynxContext().getEventEmitter().sendInternalEvent(new LynxInternalEvent(ECLynxImage.this.getSign(), 0));
            ECLynxImage.this.getLynxContext().reportResourceError(ECLynxImage.this.mSources, "image", str);
        }

        @Override // com.lynx.tasm.ui.image.ImageLoaderCallback
        public void onImageDstSize(int i, int i2) {
            ECLynxImage eCLynxImage = ECLynxImage.this;
            eCLynxImage.mImageDstWidth = i;
            eCLynxImage.mImageDstHeight = i2;
        }

        @Override // com.lynx.tasm.ui.image.ImageLoaderCallback
        public void onImageLoadSuccess(int i, int i2) {
            Map<String, EventsListener> map = ECLynxImage.this.mEvents;
            if (map != null && map.containsKey(TrackLoadSettingsAtom.TYPE)) {
                LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(ECLynxImage.this.getSign(), TrackLoadSettingsAtom.TYPE);
                lynxDetailEvent.addDetail("height", Integer.valueOf(i2));
                lynxDetailEvent.addDetail("width", Integer.valueOf(i));
                ECLynxImage.this.getLynxContext().getEventEmitter().sendCustomEvent(lynxDetailEvent);
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        super.destroy();
        ((ECFrescoImageView) this.mView).destroy();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onDetach() {
        super.onDetach();
        ((ECFrescoImageView) this.mView).destroy();
    }

    public void reloadImage() {
        if (this.mSuspendable && this.mScrollState != 0) {
            this.mPendingLoad = true;
        } else {
            ((ECFrescoImageView) this.mView).maybeUpdateView();
        }
    }

    @LynxUIMethod
    public void startAnimate() {
        T t2 = this.mView;
        if (t2 != 0) {
            ((ECFrescoImageView) t2).stopAnimate();
            ((ECFrescoImageView) this.mView).startAnimate();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onLayoutUpdated() {
        super.onLayoutUpdated();
        int i = this.mPaddingLeft + this.mBorderLeftWidth;
        int i2 = this.mPaddingRight + this.mBorderRightWidth;
        int i3 = this.mPaddingTop + this.mBorderTopWidth;
        int i4 = this.mPaddingBottom + this.mBorderBottomWidth;
        if ((this.mImageDstWidth < getWidth() || this.mImageDstHeight < getHeight()) && !hasAnimationRunning()) {
            ((ECFrescoImageView) this.mView).markDirty();
        }
        this.mView.setPadding(i, i3, i2, i4);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onPropsUpdated() {
        super.onPropsUpdated();
        if (this.mHasPendingSource) {
            if (this.mSkipRedirection) {
                ((ECFrescoImageView) this.mView).setSrcSkippingRedirection(this.mSources);
            } else {
                ((ECFrescoImageView) this.mView).setSrc(this.mSources);
                this.mView.invalidate();
            }
            this.mHasPendingSource = false;
        }
        if (this.mHasPendingPlaceholder) {
            this.mHasPendingPlaceholder = false;
            ((ECFrescoImageView) this.mView).setPlaceholder(this.mOriginPlaceholder, !this.mSkipRedirection);
        }
        reloadImage();
    }

    public ECLynxImage(LynxContext lynxContext) {
        super(lynxContext);
    }

    @Override // com.lynx.tasm.behavior.ui.image.AbsUIImage
    @LynxProp(name = "cap-insets")
    public void setCapInsetsBackUp(String str) {
        setCapInsets(str);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    @LynxProp(defaultBoolean = false, name = "skip-redirection")
    public void setSkipRedirection(boolean z) {
        this.mSkipRedirection = z;
    }

    public ECLynxImage(Context context) {
        this((LynxContext) context);
    }

    @Override // com.lynx.tasm.behavior.ui.image.AbsUIImage
    public void setCoverStart(boolean z) {
        ((ECFrescoImageView) this.mView).setCoverStart(z);
    }

    @Override // com.lynx.tasm.behavior.ui.image.AbsUIImage
    public void setPlaceholder(String str) {
        this.mHasPendingPlaceholder = true;
        this.mOriginPlaceholder = str;
    }

    @Override // com.lynx.tasm.behavior.ui.image.AbsUIImage
    public void setRepeat(boolean z) {
        ((ECFrescoImageView) this.mView).setRepeat(z);
    }

    @Override // com.lynx.tasm.behavior.ui.image.AbsUIImage
    public void setSource(String str) {
        this.mSources = str;
        this.mHasPendingSource = true;
    }

    @LynxProp(name = "fix-fresco-bug")
    public void fixFrescoWebPBug(boolean z) {
        T t2 = this.mView;
        if (t2 != 0) {
            ((ECFrescoImageView) t2).fixFrescoWebPBug(z);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onBorderRadiusUpdated(int i) {
        ((ECFrescoImageView) this.mView).setBorderRadius(getLynxBackground().getBorderRadius());
    }

    @LynxProp(name = "defer-src-invalidation")
    public void setDeferInvalidation(boolean z) {
        this.mView.setTag(R.id.mxs, Boolean.valueOf(z));
    }

    @Override // com.lynx.tasm.behavior.ui.image.AbsUIImage
    public void setDisableDefaultPlaceholder(boolean z) {
        T t2 = this.mView;
        if (t2 != 0) {
            ((ECFrescoImageView) t2).setDisableDefaultPlaceHolder(z);
        }
    }

    @LynxProp(defaultBoolean = false, name = "fresco-nine-patch")
    public void setFrescoNinePatch(boolean z) {
        T t2 = this.mView;
        if (t2 != 0) {
            ((ECFrescoImageView) t2).setFrescoNinePatch(z);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    @LynxProp(name = "image-config")
    public void setImageConfig(String str) {
        super.setImageConfig(str);
        ((ECFrescoImageView) this.mView).setBitmapConfig(this.mBitmapConfig);
        invalidate();
    }

    @Override // com.lynx.tasm.behavior.ui.image.AbsUIImage
    public void setLoopCount(int i) {
        if (i <= 0) {
            i = 0;
        }
        ((ECFrescoImageView) this.mView).setLoopCount(i);
    }

    @Override // com.lynx.tasm.behavior.ui.image.AbsUIImage
    public void setObjectFit(String str) {
        ((ECFrescoImageView) this.mView).setScaleType(ImageResizeMode.toScaleType(str));
    }

    @Override // com.lynx.tasm.behavior.ui.image.AbsUIImage
    public void setCapInsets(String str) {
        if (str != null && !"".equalsIgnoreCase(str)) {
            ((ECFrescoImageView) this.mView).setCapInsets(str);
        } else {
            ((ECFrescoImageView) this.mView).setCapInsets(null);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.image.AbsUIImage
    @LynxProp(name = "cap-insets-scale")
    public void setCapInsetsScale(String str) {
        if (str != null && !"".equalsIgnoreCase(str)) {
            ((ECFrescoImageView) this.mView).setCapInsetsScale(str);
        } else {
            ((ECFrescoImageView) this.mView).setCapInsetsScale(null);
        }
    }

    @LynxProp(name = "fresco-attach")
    public void setFrescoAttach(String str) {
        if ("true".equalsIgnoreCase(str) || "yes".equalsIgnoreCase(str)) {
            T t2 = this.mView;
            ((ECFrescoImageView) t2).mIsFrescoAttach = true;
            ((ECFrescoImageView) t2).setFrescoAttach();
        }
    }

    @LynxProp(name = "fresco-visible")
    public void setFrescoVisible(String str) {
        if ("true".equalsIgnoreCase(str) || "yes".equalsIgnoreCase(str)) {
            T t2 = this.mView;
            ((ECFrescoImageView) t2).mIsFrescoVisible = true;
            ((ECFrescoImageView) t2).setFrescoVisible();
        }
    }

    @LynxProp(name = "ignore-rounded-corner")
    public void setIgnoreRoundedCorner(Boolean bool) {
        T t2 = this.mView;
        if (t2 != 0 && bool != null) {
            ((ECFrescoImageView) t2).setIgnoreRoundedCorner(bool.booleanValue());
        }
    }

    @LynxProp(name = "local-cache")
    public void setLocalCache(Boolean bool) {
        T t2 = this.mView;
        if (t2 == 0) {
            return;
        }
        if (bool == null) {
            ((ECFrescoImageView) t2).setLocalCache(false);
        }
        ((ECFrescoImageView) this.mView).setLocalCache(bool.booleanValue());
    }

    @Override // com.lynx.tasm.behavior.ui.image.AbsUIImage
    public void setPreFetchHeight(String str) {
        ((ECFrescoImageView) this.mView).setPreFetchHeight(UnitUtils.toPxWithDisplayMetrics(str, 0.0f, 0.0f, 0.0f, 0.0f, -1.0f, this.mContext.getScreenMetrics()));
    }

    @Override // com.lynx.tasm.behavior.ui.image.AbsUIImage
    public void setPreFetchWidth(String str) {
        ((ECFrescoImageView) this.mView).setPreFetchWidth(UnitUtils.toPxWithDisplayMetrics(str, 0.0f, 0.0f, 0.0f, 0.0f, -1.0f, this.mContext.getScreenMetrics()));
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    @LynxProp(name = "visibility")
    public void setVisibility(int i) {
        super.setVisibility(i);
        T t2 = this.mView;
        if (((ECFrescoImageView) t2).mIsFrescoVisible) {
            ((ECFrescoImageView) t2).setFrescoVisible();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public T createView(Context context) {
        this.mDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        T t2 = (T) new ECFrescoImageView(context, this.mDraweeControllerBuilder, null, getLynxContext().getFrescoCallerContext(), this);
        t2.setNoSubSampleMode(this.mIsNoSubSampleMode);
        t2.setImageLoaderCallback(new InnerLoaderCallback());
        return t2;
    }

    @Override // com.lynx.tasm.behavior.ui.image.AbsUIImage
    public void setBlurRadius(String str) {
        ((ECFrescoImageView) this.mView).setBlurRadius(Math.round(UnitUtils.toPxWithDisplayMetrics(str, this.mContext.getUIBody().getFontSize(), this.mFontSize, r2.getWidth(), r2.getHeight(), this.mContext.getScreenMetrics())));
    }

    @LynxProp(name = "subsample")
    public void setSubSample(String str) {
        if (!"false".equalsIgnoreCase(str) && !"no".equalsIgnoreCase(str)) {
            this.mIsNoSubSampleMode = false;
        } else {
            this.mIsNoSubSampleMode = true;
        }
        T t2 = this.mView;
        if (t2 != 0) {
            ((ECFrescoImageView) t2).setNoSubSampleMode(this.mIsNoSubSampleMode);
        }
    }

    @LynxProp(name = "suspendable")
    public void setSuspendable(Dynamic dynamic) {
        this.mSuspendable = false;
        if (dynamic != null) {
            int i = C1516360pSB.LIZ[dynamic.getType().ordinal()];
            if (i != 1) {
                if (i == 2) {
                    this.mSuspendable = TextUtils.equals("true", dynamic.asString());
                }
            } else {
                this.mSuspendable = dynamic.asBoolean();
            }
        }
        if (!this.mSuspendable) {
            unRegisterScrollStateListener(this.mScrollStateChangeListener);
            return;
        }
        if (this.mScrollStateChangeListener == null) {
            this.mScrollStateChangeListener = new ScrollStateChangeListener() { // from class: X.0zGW
                @Override // com.lynx.tasm.behavior.ui.ScrollStateChangeListener
                public final void onScrollStateChanged(int i2) {
                    ECLynxImage eCLynxImage = this.LIZ;
                    eCLynxImage.mScrollState = i2;
                    if (eCLynxImage.mPendingLoad && i2 == 0) {
                        eCLynxImage.mPendingLoad = false;
                        eCLynxImage.reloadImage();
                    }
                }
            };
        }
        registerScrollStateListener(this.mScrollStateChangeListener);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onBeforeAnimation(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i3 > this.mImageDstWidth || i4 > this.mImageDstHeight) {
            ((ECFrescoImageView) this.mView).tryFetchImage(i3, i4, i5, i6, i7, i8);
        }
    }
}
