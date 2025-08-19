package com.bytedance.android.live.ui;

import X.C0QA1;
import android.graphics.Path;
import android.graphics.drawable.Animatable;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageLoadListener;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ui.BackgroundLoadCallback;
import com.bytedance.android.live.ui.BaseLiveBackground;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IAnimatedBgInfo;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveThemeKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public abstract class BaseLiveBackground implements IThemeElement {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final HSImageView LIZJ;
    public final HSImageView LIZLLL;
    public final IVideoThemeView LJ;
    public final HSImageView LJFF;
    public final ImageView LJI;
    public final BackgroundLoadCallback LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL = true;
    public Animatable LJIILJJIL;
    public IVoiceLiveTheme LJIILL;
    public boolean LJIILLIIL;
    public IVoiceLiveTheme LJIIZILJ;

    public void LJII(Path clipPath) {
        Intrinsics.checkNotNullParameter(clipPath, "clipPath");
    }

    public abstract IVoiceLiveTheme getDefaultBackground();

    public abstract int getPlaceHolder();

    public abstract boolean useStaticBackground(IVoiceLiveTheme iVoiceLiveTheme);

    public final HSImageView getAnimateBackground() {
        return this.LIZLLL;
    }

    public final HSImageView getAuditingMaskView() {
        return this.LJFF;
    }

    public final HSImageView getStaticBackground() {
        return this.LIZJ;
    }

    public final boolean getStaticBgVisible() {
        return this.LJIIIIZZ;
    }

    public final IVideoThemeView getVideoBackground() {
        return this.LJ;
    }

    public final ImageView getVideoDarkMask() {
        return this.LJI;
    }

    public final boolean isAnchor() {
        return this.LIZ;
    }

    public final void LIZLLL() {
        if (!this.LJIILLIIL) {
            this.LJIILLIIL = true;
            if (this.LJIIJ) {
                IVideoThemeView iVideoThemeView = this.LJ;
                if (iVideoThemeView != null) {
                    iVideoThemeView.hide();
                }
                IVoiceLiveTheme iVoiceLiveTheme = this.LJIIZILJ;
                if (iVoiceLiveTheme != null) {
                    LIZJ(iVoiceLiveTheme);
                }
            }
        }
    }

    public final void LJI() {
        if (this.LJIILLIIL) {
            this.LJIILLIIL = false;
            if (this.LJIIJ) {
                IVideoThemeView iVideoThemeView = this.LJ;
                if (iVideoThemeView != null) {
                    iVideoThemeView.show();
                }
                LJ();
            }
        }
    }

    public final void LIZIZ() {
        IVideoThemeView iVideoThemeView;
        View view;
        if (this.LJIIJ && (iVideoThemeView = this.LJ) != null && iVideoThemeView.isVisible() && !this.LIZIZ && !this.LJIILIIL && this.LJ.isPlaying()) {
            Object obj = this.LJ;
            if ((obj instanceof View) && (view = (View) obj) != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0QA8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.getVideoBackground().LJIIIZ();
                    }
                });
            }
        }
    }

    public final void LJ() {
        ImageView imageView;
        HSImageView hSImageView;
        IVideoThemeView iVideoThemeView;
        HSImageView hSImageView2;
        if (!this.LJIIIIZZ && (hSImageView2 = this.LIZJ) != null) {
            hSImageView2.setVisibility(8);
        }
        if (!this.LJIIIZ) {
            HSImageView hSImageView3 = this.LIZLLL;
            if (hSImageView3 != null) {
                hSImageView3.setVisibility(8);
            }
            this.LJIILJJIL = null;
        }
        if (!this.LJIIJ && (iVideoThemeView = this.LJ) != null) {
            iVideoThemeView.hide();
        }
        if (!this.LJIIJJI && (hSImageView = this.LJFF) != null) {
            hSImageView.setVisibility(8);
        }
        if (!this.LJIIL && (imageView = this.LJI) != null) {
            imageView.setVisibility(8);
        }
    }

    public final void hide() {
        this.LJIILL = null;
        HSImageView hSImageView = this.LIZJ;
        if (hSImageView != null) {
            hSImageView.setVisibility(8);
        }
        this.LJIIIIZZ = false;
        HSImageView hSImageView2 = this.LIZLLL;
        if (hSImageView2 != null) {
            hSImageView2.setVisibility(8);
        }
        this.LJIILJJIL = null;
        this.LJIIIZ = false;
        HSImageView hSImageView3 = this.LJFF;
        if (hSImageView3 != null) {
            hSImageView3.setVisibility(8);
        }
        this.LJIIJJI = false;
        IVideoThemeView iVideoThemeView = this.LJ;
        if (iVideoThemeView != null) {
            iVideoThemeView.tryStopPlay();
        }
        IVideoThemeView iVideoThemeView2 = this.LJ;
        if (iVideoThemeView2 != null) {
            iVideoThemeView2.hide();
        }
        this.LJIIJ = false;
        ImageView imageView = this.LJI;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        this.LJIIL = false;
    }

    public final void setStaticBgVisible(boolean z) {
        this.LJIIIIZZ = z;
    }

    @Override // com.bytedance.android.live.ui.IThemeElement
    public void onLoad(IVoiceLiveTheme iVoiceLiveTheme) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoad.theme:");
        sb.append(iVoiceLiveTheme);
        ALogger.i("[VideoTalk]BaseLiveBackground", StringBuilderCache.release(sb));
        if (iVoiceLiveTheme != null) {
            LJFF(iVoiceLiveTheme);
        }
    }

    @Override // com.bytedance.android.live.ui.IThemeElement
    public void onThemeChanged(IVoiceLiveTheme iVoiceLiveTheme) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onThemeChanged.theme:");
        sb.append(iVoiceLiveTheme);
        ALogger.i("[VideoTalk]BaseLiveBackground", StringBuilderCache.release(sb));
        if (iVoiceLiveTheme != null) {
            hide();
            LJFF(iVoiceLiveTheme);
        }
    }

    @Override // com.bytedance.android.live.ui.IThemeElement
    public void onUnload(IVoiceLiveTheme iVoiceLiveTheme) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUnload.theme:");
        sb.append(iVoiceLiveTheme);
        ALogger.i("[VideoTalk]BaseLiveBackground", StringBuilderCache.release(sb));
        hide();
    }

    public void showStaticBackground(IVoiceLiveTheme theme) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        HSImageView hSImageView = this.LIZJ;
        if (hSImageView != null) {
            hSImageView.setVisibility(0);
        }
        HSImageView hSImageView2 = this.LIZJ;
        if (hSImageView2 != null) {
            FrescoCustomCacheUtilKt.showImage(hSImageView2, theme.getStaticBackground(), getPlaceHolder(), new C0QA1(this, theme));
        }
        this.LJIIIIZZ = true;
    }

    public final void LIZJ(IVoiceLiveTheme iVoiceLiveTheme) {
        IImageModel staticBackground;
        IImageModel singleStaticBackground = null;
        if (iVoiceLiveTheme != null) {
            staticBackground = iVoiceLiveTheme.getStaticBackground();
        } else {
            staticBackground = null;
        }
        if (IVoiceLiveThemeKt.LIZ(staticBackground)) {
            showStaticBackground(iVoiceLiveTheme);
            return;
        }
        if (iVoiceLiveTheme != null) {
            singleStaticBackground = iVoiceLiveTheme.getSingleStaticBackground();
        }
        if (IVoiceLiveThemeKt.LIZ(singleStaticBackground)) {
            HSImageView hSImageView = this.LIZJ;
            if (hSImageView != null) {
                hSImageView.setVisibility(0);
            }
            HSImageView hSImageView2 = this.LIZJ;
            if (hSImageView2 == null) {
                return;
            }
            FrescoCustomCacheUtilKt.showImage(hSImageView2, iVoiceLiveTheme.getSingleStaticBackground(), getPlaceHolder(), new C0QA1(this, iVoiceLiveTheme));
            return;
        }
        HSImageView hSImageView3 = this.LIZJ;
        if (hSImageView3 != null) {
            hSImageView3.setVisibility(0);
        }
        HSImageView hSImageView4 = this.LIZJ;
        if (hSImageView4 != null) {
            IImageModel staticBackground2 = getDefaultBackground().getStaticBackground();
            int placeHolder = getPlaceHolder();
            FlexModel flexOriginInstance = ModelXCastToKt.getFlexOriginInstance(getDefaultBackground());
            Intrinsics.checkNotNull(flexOriginInstance, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme");
            FrescoCustomCacheUtilKt.showImage(hSImageView4, staticBackground2, placeHolder, new C0QA1(this, (IVoiceLiveTheme) flexOriginInstance));
        }
        this.LJIIIIZZ = true;
    }

    @Override // com.bytedance.android.live.ui.IThemeElement
    public final void LIZ(boolean z) {
        IVideoThemeView iVideoThemeView;
        View view;
        HSImageView hSImageView;
        Animatable animatable;
        Animatable animatable2;
        IVoiceLiveTheme iVoiceLiveTheme;
        if (this.LJIILIIL != z && !this.LIZIZ) {
            this.LJIILIIL = z;
            if (!this.LJIIJ && !this.LJIIIZ) {
                if (z && (iVoiceLiveTheme = this.LJIILL) != null) {
                    LJFF(iVoiceLiveTheme);
                    return;
                }
                return;
            }
            if (this.LJIIIZ && (hSImageView = this.LIZLLL) != null && hSImageView.getVisibility() == 0) {
                if (z) {
                    Animatable animatable3 = this.LJIILJJIL;
                    if (animatable3 != null && !animatable3.isRunning() && (animatable2 = this.LJIILJJIL) != null) {
                        animatable2.start();
                    }
                } else {
                    Animatable animatable4 = this.LJIILJJIL;
                    if (animatable4 != null && animatable4.isRunning() && (animatable = this.LJIILJJIL) != null) {
                        animatable.stop();
                    }
                }
            }
            if (!this.LJIIJ || (iVideoThemeView = this.LJ) == null || !iVideoThemeView.isVisible()) {
                return;
            }
            if (z) {
                if (this.LJ.isPlaying()) {
                    return;
                }
                this.LJ.tryResumePlay();
            } else {
                Object obj = this.LJ;
                if (!(obj instanceof View) || (view = (View) obj) == null) {
                    return;
                }
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0QA9
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.getVideoBackground().LJIIIZ();
                    }
                });
            }
        }
    }

    public final void LJFF(final IVoiceLiveTheme iVoiceLiveTheme) {
        IImageModel animatedBackground;
        IAnimatedBgInfo animatedBgInfo;
        IImageModel animatedBg;
        List<String> urls;
        IAnimatedBgInfo animatedBgInfo2;
        IAnimatedBgInfo animatedBgInfo3;
        IImageModel animatedBg2;
        String fileFormat;
        this.LJIILL = iVoiceLiveTheme;
        HSImageView hSImageView = this.LJFF;
        if (hSImageView != null) {
            if (iVoiceLiveTheme.getBgStatus() == 1) {
                hSImageView.setVisibility(0);
                hSImageView.setActualImageResource(R.drawable.__res_0x7f085ffb);
                this.LJIIJJI = true;
            } else {
                hSImageView.setVisibility(8);
                this.LJIIJJI = false;
            }
        }
        if (this.LIZ && IVoiceLiveThemeKt.isLocalUgcTheme(iVoiceLiveTheme) && iVoiceLiveTheme.getFormatType() == 1) {
            HSImageView hSImageView2 = this.LIZJ;
            if (hSImageView2 != null) {
                hSImageView2.setVisibility(0);
            }
            ImageLoader.LJIJJLI(this.LIZJ, iVoiceLiveTheme.getLocalPath());
            this.LJIIIIZZ = true;
        }
        if (useStaticBackground(iVoiceLiveTheme) || (!this.LIZIZ && !this.LJIILIIL)) {
            LIZJ(iVoiceLiveTheme);
            LJ();
            return;
        }
        IImageModel staticBackground = null;
        if (this.LJ != null && (animatedBgInfo = iVoiceLiveTheme.getAnimatedBgInfo()) != null && (animatedBg = animatedBgInfo.getAnimatedBg()) != null && (urls = animatedBg.getUrls()) != null && (!urls.isEmpty() || IVoiceLiveThemeKt.isLocalUgcTheme(iVoiceLiveTheme))) {
            ImageView imageView = this.LJI;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            this.LJIIL = true;
            if (iVoiceLiveTheme.getAnimatedBgInfo() != null && (animatedBgInfo2 = iVoiceLiveTheme.getAnimatedBgInfo()) != null && animatedBgInfo2.getAnimatedBg() != null && (animatedBgInfo3 = iVoiceLiveTheme.getAnimatedBgInfo()) != null && (animatedBg2 = animatedBgInfo3.getAnimatedBg()) != null && animatedBg2.getUrls() != null) {
                IAnimatedBgInfo animatedBgInfo4 = iVoiceLiveTheme.getAnimatedBgInfo();
                if (animatedBgInfo4 != null) {
                    fileFormat = animatedBgInfo4.getFileFormat();
                } else {
                    fileFormat = null;
                }
                if (Intrinsics.areEqual("mp4", fileFormat)) {
                    if (this.LJIILLIIL) {
                        LIZJ(iVoiceLiveTheme);
                    } else {
                        this.LJ.show();
                    }
                    this.LJIIJ = true;
                    this.LJIIZILJ = iVoiceLiveTheme;
                    if (IVoiceLiveThemeKt.isLocalUgcTheme(iVoiceLiveTheme)) {
                        this.LJ.startPlay(iVoiceLiveTheme.getLocalPath(), "", new IVideoThemeLoadListener() { // from class: X.0Q9z
                            @Override // com.bytedance.android.live.ui.IVideoThemeLoadListener
                            public final void LIZ() {
                                this.LIZ.LIZIZ();
                            }

                            @Override // com.bytedance.android.live.ui.IVideoThemeLoadListener
                            public final void onLoadComplete(String str, String str2) {
                                BackgroundLoadCallback backgroundLoadCallback = this.LIZ.LJII;
                                if (backgroundLoadCallback != null) {
                                    backgroundLoadCallback.onComplete(true, iVoiceLiveTheme, null);
                                }
                            }
                        });
                    } else {
                        this.LJ.startPlay(urls.get(0), animatedBg.getUri(), new IVideoThemeLoadListener() { // from class: X.0QA0
                            @Override // com.bytedance.android.live.ui.IVideoThemeLoadListener
                            public final void LIZ() {
                                this.LIZ.LIZIZ();
                            }

                            @Override // com.bytedance.android.live.ui.IVideoThemeLoadListener
                            public final void onLoadComplete(String str, String str2) {
                                BackgroundLoadCallback backgroundLoadCallback = this.LIZ.LJII;
                                if (backgroundLoadCallback != null) {
                                    backgroundLoadCallback.onComplete(true, iVoiceLiveTheme, null);
                                }
                            }
                        });
                    }
                }
                LJ();
                return;
            }
            if (IVoiceLiveThemeKt.LIZ(animatedBgInfo.getAnimatedBg())) {
                HSImageView hSImageView3 = this.LIZLLL;
                if (hSImageView3 != null) {
                    hSImageView3.setVisibility(0);
                }
                HSImageView hSImageView4 = this.LIZLLL;
                if (hSImageView4 != null) {
                    FrescoCustomCacheUtilKt.showAnimation(hSImageView4, animatedBgInfo.getAnimatedBg(), new C0QA1(this, iVoiceLiveTheme), true);
                }
                this.LJIIIZ = true;
                LJ();
                return;
            }
        }
        ImageView imageView2 = this.LJI;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        this.LJIIL = false;
        if (iVoiceLiveTheme != null) {
            animatedBackground = iVoiceLiveTheme.getAnimatedBackground();
        } else {
            animatedBackground = null;
        }
        if (IVoiceLiveThemeKt.LIZ(animatedBackground)) {
            HSImageView hSImageView5 = this.LIZLLL;
            if (hSImageView5 != null) {
                hSImageView5.setVisibility(0);
            }
            HSImageView hSImageView6 = this.LIZLLL;
            if (hSImageView6 != null) {
                FrescoCustomCacheUtilKt.showAnimation(hSImageView6, iVoiceLiveTheme.getAnimatedBackground(), new C0QA1(iVoiceLiveTheme) { // from class: X.0QA6
                    @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter, com.bytedance.android.live.core.utils.ImageLoadListener
                    public final void onImageInfo(ImageInfo imageInfo, boolean z) {
                        ImageLoadListener.CC.$default$onImageInfo(this, imageInfo, z);
                        this.LIZJ.getAnimateBackground().setTag(imageInfo);
                    }

                    @Override // X.C0QA1, com.bytedance.android.live.core.utils.ImageLoadListenerAdapter, com.bytedance.android.live.core.utils.ImageLoadListener
                    public final void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
                        ImageLoadListener.CC.$default$onFinalImageSet(this, str, imageInfo, animatable);
                        BaseLiveBackground baseLiveBackground = this.LIZJ;
                        baseLiveBackground.LJIILJJIL = animatable;
                        HSImageView animateBackground = baseLiveBackground.getAnimateBackground();
                        final BaseLiveBackground baseLiveBackground2 = this.LIZJ;
                        TimonTransmit.android_view_View_post(animateBackground, new Runnable() { // from class: X.0QA7
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Animatable animatable2;
                                BaseLiveBackground baseLiveBackground3 = baseLiveBackground2;
                                if (!baseLiveBackground3.LIZIZ && !baseLiveBackground3.LJIILIIL) {
                                    Animatable animatable3 = baseLiveBackground3.LJIILJJIL;
                                    if (animatable3 != null) {
                                        animatable3.stop();
                                        return;
                                    }
                                    return;
                                }
                                Animatable animatable4 = baseLiveBackground3.LJIILJJIL;
                                if (animatable4 == null || animatable4.isRunning() || (animatable2 = baseLiveBackground2.LJIILJJIL) == null) {
                                    return;
                                }
                                animatable2.start();
                            }
                        });
                    }
                }, true);
            }
            this.LJIIIZ = true;
        }
        if (iVoiceLiveTheme != null) {
            staticBackground = iVoiceLiveTheme.getStaticBackground();
        }
        if (IVoiceLiveThemeKt.LIZ(staticBackground)) {
            showStaticBackground(iVoiceLiveTheme);
        }
        LJ();
    }

    public BaseLiveBackground(boolean z, boolean z2, HSImageView hSImageView, HSImageView hSImageView2, IVideoThemeView iVideoThemeView, HSImageView hSImageView3, ImageView imageView, BackgroundLoadCallback backgroundLoadCallback) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = hSImageView;
        this.LIZLLL = hSImageView2;
        this.LJ = iVideoThemeView;
        this.LJFF = hSImageView3;
        this.LJI = imageView;
        this.LJII = backgroundLoadCallback;
    }
}
