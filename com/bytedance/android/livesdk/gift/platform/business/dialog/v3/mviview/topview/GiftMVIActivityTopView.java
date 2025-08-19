package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.topview;

import X.C1621630sBy;
import X.C1641050shI;
import X.C1646760sqV;
import X.C21108817cJ;
import X.C21108917cK;
import X.C21111217ch;
import X.InterfaceC21118517ds;
import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ScaleDrawable;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageLoadListener;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopActivityState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.PageProgressBarData;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftMVIActivityTopView extends BaseGiftMVIViewChildNode<GiftTopViewState, GiftTopActivityState, GiftAction> {
    public TextView LJIIL;
    public TextView LJIILIIL;
    public HSImageView LJIILJJIL;
    public TextView LJIILL;
    public HSImageView LJIILLIIL;
    public HSImageView LJIIZILJ;
    public ProgressBar LJIJ;
    public String LJIJI;

    @Override // com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode
    public final int LJIJ() {
        if (C1646760sqV.LIZLLL()) {
            return R.layout.__res_0x7f0d3c1f;
        }
        return R.layout.__res_0x7f0d3c1e;
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJI() {
        this.LJIILL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.zc9);
        this.LJIILIIL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.vz6);
        this.LJIILJJIL = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id._0o4_res_0x7f0aadc4);
        this.LJIIL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.fyc);
        this.LJIILLIIL = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.bln);
        TextView textView = this.LJIIL;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS43S0100000_6(this, 261));
        }
        this.LJIIZILJ = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.oog);
        this.LJIJ = (ProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.progress_bar);
    }

    @Override // X.InterfaceC21107417c5
    public final void LIZ(C21108917cK<GiftTopViewState> c21108917cK) {
        Intrinsics.checkNotNullParameter(c21108917cK, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(54);
        ((ArrayList) c21108917cK.LIZ).add(new C21108817cJ(this, aFLambdaS458S0000000_43));
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LIZIZ(C21111217ch c21111217ch, MVIState mVIState) {
        Drawable progressDrawable;
        Drawable drawableFindDrawableByLayerId;
        GradientDrawable gradientDrawable;
        DrawableWrapper drawableWrapper;
        LayerDrawable layerDrawable;
        GiftTopActivityState state = (GiftTopActivityState) mVIState;
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC21118517ds<GiftTopActivityState, String> title = state.getTitle();
        Object objLIZ = c21111217ch.LIZJ.LIZ(title);
        if (objLIZ != null) {
            c21111217ch.LIZIZ.LIZ.invoke(title);
            String str = (String) objLIZ;
            HSImageView hSImageView = this.LJIILJJIL;
            if (hSImageView != null) {
                UtilityKotlinExtentionsKt.LJIJJ(hSImageView);
            }
            TextView textView = this.LJIILIIL;
            if (textView != null) {
                UtilityKotlinExtentionsKt.LJIL(textView);
            }
            TextView textView2 = this.LJIILIIL;
            if (textView2 != null) {
                textView2.setText(str);
            }
        }
        InterfaceC21118517ds<GiftTopActivityState, String> text = state.getText();
        Object objLIZ2 = c21111217ch.LIZJ.LIZ(text);
        if (objLIZ2 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(text);
            String str2 = (String) objLIZ2;
            TextView textView3 = this.LJIILL;
            if (textView3 != null) {
                textView3.setText(str2);
            }
        }
        InterfaceC21118517ds<GiftTopActivityState, String> buttonText = state.getButtonText();
        Object objLIZ3 = c21111217ch.LIZJ.LIZ(buttonText);
        if (objLIZ3 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(buttonText);
            String str3 = (String) objLIZ3;
            TextView textView4 = this.LJIIL;
            if (textView4 != null) {
                textView4.setText(str3);
            }
        }
        InterfaceC21118517ds<GiftTopActivityState, IImageModel> titleImg = state.getTitleImg();
        Object objLIZ4 = c21111217ch.LIZJ.LIZ(titleImg);
        if (objLIZ4 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(titleImg);
            IImageModel iImageModel = (IImageModel) objLIZ4;
            if (!Intrinsics.areEqual(iImageModel, GiftTopActivityState.Companion.getDefaultImg())) {
                TextView textView5 = this.LJIILIIL;
                if (textView5 != null) {
                    UtilityKotlinExtentionsKt.LJIJJ(textView5);
                }
                HSImageView hSImageView2 = this.LJIILJJIL;
                if (hSImageView2 != null) {
                    UtilityKotlinExtentionsKt.LJIL(hSImageView2);
                }
                ImageLoader.LJII(this.LJIILJJIL, iImageModel, (int) C1641050shI.LIZ(15), (int) C1641050shI.LIZ(91), new ImageLoadListener() { // from class: X.0ZMK
                    @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                    public final /* synthetic */ void onFailed(IImageModel iImageModel2, Exception exc) {
                        ImageLoadListener.CC.$default$onFailed(this, iImageModel2, exc);
                    }

                    @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                    public final /* synthetic */ void onFinalImageSet(String str4, ImageInfo imageInfo, Animatable animatable) {
                        ImageLoadListener.CC.$default$onFinalImageSet(this, str4, imageInfo, animatable);
                    }

                    @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                    public final /* synthetic */ void onImageInfo(ImageInfo imageInfo, boolean z) {
                        ImageLoadListener.CC.$default$onImageInfo(this, imageInfo, z);
                    }

                    @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                    public final /* synthetic */ void onStarted(IImageModel iImageModel2) {
                        ImageLoadListener.CC.$default$onStarted(iImageModel2, this);
                    }

                    @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                    public final void onSuccess(IImageModel iImageModel2, int i, int i2, boolean z) {
                        ViewGroup.LayoutParams layoutParams;
                        if (i != 0 && i2 != 0) {
                            HSImageView hSImageView3 = this.LIZ.LJIILJJIL;
                            if (hSImageView3 != null) {
                                layoutParams = hSImageView3.getLayoutParams();
                            } else {
                                layoutParams = null;
                            }
                            int iLIZ = (int) C1641050shI.LIZ(15);
                            if (layoutParams != null) {
                                layoutParams.height = iLIZ;
                                layoutParams.width = (int) ((iLIZ / i2) * i);
                            }
                            HSImageView hSImageView4 = this.LIZ.LJIILJJIL;
                            if (hSImageView4 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView4, layoutParams);
                            }
                        }
                    }
                });
            }
        }
        InterfaceC21118517ds<GiftTopActivityState, IImageModel> backgroundImg = state.getBackgroundImg();
        Object objLIZ5 = c21111217ch.LIZJ.LIZ(backgroundImg);
        Drawable drawable = null;
        if (objLIZ5 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(backgroundImg);
            IImageModel iImageModel2 = (IImageModel) objLIZ5;
            if (C1646760sqV.LIZLLL() && this.LJIILLIIL != null) {
                if (!Intrinsics.areEqual(iImageModel2, GiftTopActivityState.Companion.getDefaultImg())) {
                    ImageLoader.LJFF(this.LJIILLIIL, iImageModel2);
                } else {
                    HSImageView hSImageView3 = this.LJIILLIIL;
                    if (hSImageView3 != null) {
                        hSImageView3.setController(null);
                        hSImageView3.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08602b));
                    }
                }
            } else {
                return;
            }
        }
        InterfaceC21118517ds<GiftTopActivityState, IImageModel> iconImage = state.getIconImage();
        Object objLIZ6 = c21111217ch.LIZJ.LIZ(iconImage);
        int i = 0;
        if (objLIZ6 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(iconImage);
            IImageModel iImageModel3 = (IImageModel) objLIZ6;
            if (C1646760sqV.LIZLLL() && this.LJIIZILJ != null) {
                if (!Intrinsics.areEqual(iImageModel3, GiftTopActivityState.Companion.getDefaultImg())) {
                    HSImageView hSImageView4 = this.LJIIZILJ;
                    if (hSImageView4 != null) {
                        hSImageView4.setVisibility(0);
                    }
                    float f = 32;
                    ImageLoader.LJI(this.LJIIZILJ, iImageModel3, (int) C1641050shI.LIZ(f), (int) C1641050shI.LIZ(f));
                } else {
                    HSImageView hSImageView5 = this.LJIIZILJ;
                    if (hSImageView5 != null) {
                        hSImageView5.setVisibility(8);
                    }
                }
            }
        }
        InterfaceC21118517ds<GiftTopActivityState, String> currentPageName = state.getCurrentPageName();
        Object objLIZ7 = c21111217ch.LIZJ.LIZ(currentPageName);
        if (objLIZ7 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(currentPageName);
            this.LJIJI = (String) objLIZ7;
        }
        InterfaceC21118517ds<GiftTopActivityState, PageProgressBarData> progressBarData = state.getProgressBarData();
        Object objLIZ8 = c21111217ch.LIZJ.LIZ(progressBarData);
        if (objLIZ8 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(progressBarData);
            PageProgressBarData pageProgressBarData = (PageProgressBarData) objLIZ8;
            ProgressBar progressBar = this.LJIJ;
            if (progressBar != null) {
                if (!pageProgressBarData.getShow()) {
                    i = 8;
                }
                progressBar.setVisibility(i);
                progressBar.setProgress((int) (100 * pageProgressBarData.getPercentage()));
                int color = pageProgressBarData.getColor();
                ProgressBar progressBar2 = this.LJIJ;
                if (progressBar2 != null) {
                    progressDrawable = progressBar2.getProgressDrawable();
                } else {
                    progressDrawable = null;
                }
                if ((progressDrawable instanceof LayerDrawable) && (layerDrawable = (LayerDrawable) progressDrawable) != null) {
                    drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.progress);
                } else {
                    drawableFindDrawableByLayerId = null;
                }
                if ((drawableFindDrawableByLayerId instanceof ScaleDrawable) && (drawableWrapper = (DrawableWrapper) drawableFindDrawableByLayerId) != null) {
                    drawable = drawableWrapper.getDrawable();
                }
                if ((drawable instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawable) != null) {
                    gradientDrawable.setColor(color);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftMVIActivityTopView(Context context, ViewGroup containerView, DataCenter dataCenter) {
        super(context, containerView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LJIJI = "";
    }
}
