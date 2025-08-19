package X;

import Y.ACListenerS44S0200000_32;
import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.NinePatchDrawable;
import android.net.Uri;
import android.text.Spannable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ImageLoadListener;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.utils.ResizableImageLoader;
import com.bytedance.android.livesdk.gift.effect.normal.utils.BitmapTranslateUtils;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager;
import com.bytedance.android.livesdk.interactivity.InteractivityPlatformContext;
import com.bytedance.android.livesdk.interactivity.api.base.utils.InteractivityOpt;
import com.bytedance.android.livesdk.interactivity.api.enteranim.model.BaseEnterUserMessage;
import com.bytedance.android.livesdk.interactivity.common.utils.AsyncInflateUtils;
import com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer.AnimPlayer;
import com.bytedance.android.livesdk.interactivity.enteranim.view.UserEnterLevelView;
import com.bytedance.android.livesdk.interactivity.service.settings.LiveRoomVisionDegradeConfigHelper;
import com.bytedance.android.livesdk.message.model.IMemberMessage;
import com.bytedance.android.livesdk.message.model.IPrizeNoticeMessage;
import com.bytedance.common.utility.JsonUtils;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.inflater.AsyncLayoutInflater;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.view.DraweeView;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0rjO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1603910rjO extends AnimPlayer<BaseEnterUserMessage> {
    public static final int LIZLLL = C1621630sBy.LIZJ(157.0f);
    public final boolean LIZJ;

    @Override // com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer.AnimPlayer
    public final AnimPlayer.PlayerType LIZIZ() {
        return AnimPlayer.PlayerType.CustomEnter;
    }

    static {
        C1621630sBy.LIZJ(12.0f);
    }

    public C1603910rjO(InteractivityPlatformContext interactivityPlatformContext, DataCenter dataCenter) {
        super(interactivityPlatformContext, dataCenter);
        this.LIZJ = C1414500mnt.LIZ.getValue().booleanValue();
    }

    @Override // com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer.AnimPlayer
    public final void LIZJ(final BaseEnterUserMessage baseEnterUserMessage, final Context context, final C1604150rjm c1604150rjm, final ViewGroup viewGroup, final InterfaceC1604510rkM interfaceC1604510rkM) throws Throwable {
        if (baseEnterUserMessage.LJIIJ == null) {
            return;
        }
        viewGroup.setAlpha(0.0f);
        if (!InteractivityOpt.LIZ) {
            LJ(baseEnterUserMessage, context, c1604150rjm, viewGroup, interfaceC1604510rkM, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d4319, viewGroup, false));
        } else {
            ((AsyncLayoutInflater) AsyncInflateUtils.LIZ.getValue()).inflate(R.layout.__res_0x7f0d4319, viewGroup, new AsyncLayoutInflater.OnInflateFinishedListener() { // from class: X.0rjl
                @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
                public final /* synthetic */ void onCancel(int i) {
                    AsyncLayoutInflater.OnInflateFinishedListener.CC.$default$onCancel(this, i);
                }

                @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
                public final void onInflateFinished(View view, int i, ViewGroup viewGroup2) throws Throwable {
                    C1603910rjO c1603910rjO = this.LIZ;
                    BaseEnterUserMessage baseEnterUserMessage2 = baseEnterUserMessage;
                    Context context2 = context;
                    C1604150rjm c1604150rjm2 = c1604150rjm;
                    ViewGroup viewGroup3 = viewGroup;
                    InterfaceC1604510rkM interfaceC1604510rkM2 = interfaceC1604510rkM;
                    c1603910rjO.getClass();
                    c1603910rjO.LJ(baseEnterUserMessage2, context2, c1604150rjm2, viewGroup3, interfaceC1604510rkM2, (ViewGroup) view);
                }
            });
        }
    }

    public final void LJFF(final View view, final View view2, final BaseEnterUserMessage baseEnterUserMessage, IMemberMessage.IEffectConfigBean iEffectConfigBean, final ViewGroup viewGroup, final InterfaceC1604510rkM interfaceC1604510rkM) throws JSONException {
        final JSONObject jSONObject = new JSONObject();
        JsonUtils.optPut(jSONObject, "enter_type", "8");
        JsonUtils.optPut(jSONObject, "dress_id", iEffectConfigBean.getDressId());
        JsonUtils.optPut(jSONObject, "resource_id", Long.valueOf(iEffectConfigBean.getCenterMP4AnimAssetId()));
        C1604560rkR.LIZLLL(baseEnterUserMessage, "user_enter_play", false, null, jSONObject);
        Animator animatorLIZIZ = C1604290rk0.LIZIZ(view, new C1604270rjy() { // from class: X.0rjP
            public DelegateAnimatorListener _d_p;

            @Override // X.C1604270rjy
            public final void LIZ() throws Resources.NotFoundException {
                UserEnterLevelView userEnterLevelView = (UserEnterLevelView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4tj_res_0x7f0ac7bd);
                if (userEnterLevelView != null) {
                    userEnterLevelView.LIZJ();
                }
            }

            @Override // X.C1604270rjy, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                InterfaceC1604510rkM interfaceC1604510rkM2 = interfaceC1604510rkM;
                if (interfaceC1604510rkM2 != null) {
                    ((C1603750rj8) interfaceC1604510rkM2).LIZIZ();
                }
            }

            @Override // X.C1604270rjy, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view2);
                ((C1603750rj8) interfaceC1604510rkM).LIZ();
                C1604560rkR.LIZLLL(baseEnterUserMessage, "user_enter_finish", false, null, jSONObject);
            }
        }, -1, -1, iEffectConfigBean.getStayTime(), LIZLLL(), true);
        animatorLIZIZ.start();
        ((C1603750rj8) interfaceC1604510rkM).LIZ.i = animatorLIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    public final void LJ(final BaseEnterUserMessage baseEnterUserMessage, final Context context, final C1604150rjm c1604150rjm, final ViewGroup viewGroup, final InterfaceC1604510rkM interfaceC1604510rkM, final ViewGroup viewGroup2) throws Throwable {
        ?? r6;
        ViewGroup.LayoutParams layoutParams;
        String strRelease;
        DataCenter dataCenter;
        boolean z;
        int i;
        View view;
        String str;
        C1604570rkS c1604570rkS;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewGroup2.getLayoutParams();
        marginLayoutParams.bottomMargin = c1604150rjm.LIZ;
        if (this.LIZJ) {
            marginLayoutParams.height = -2;
            viewGroup2.setClipChildren(true);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, marginLayoutParams);
        final IMemberMessage.IEffectConfigBean iEffectConfigBean = baseEnterUserMessage.LJIIJ;
        if (iEffectConfigBean == null) {
            return;
        }
        if (((Boolean) InteractivityOpt.LIZJ(new SettingKey<Boolean>() { // from class: X.081W
            {
                Boolean bool = Boolean.TRUE;
            }
        })).booleanValue() && (c1604570rkS = (C1604570rkS) C1635900sYz.LIZ().getDressData(iEffectConfigBean.getDressId(), 2, "CustomEnterAnimPlayer")) != null) {
            iEffectConfigBean.setType((int) c1604570rkS.LIZ);
            iEffectConfigBean.setIcon(c1604570rkS.LIZIZ);
            iEffectConfigBean.setAvatarPos((int) c1604570rkS.LIZJ);
            iEffectConfigBean.setTextIcon(c1604570rkS.LJ);
            iEffectConfigBean.setAnimAssetId(c1604570rkS.LJFF);
            iEffectConfigBean.setTextIconOverlay(c1604570rkS.LJI);
            iEffectConfigBean.setCenterAnimAssetId(c1604570rkS.LJII);
            iEffectConfigBean.setDynamicImage(c1604570rkS.LJIIIIZZ);
            iEffectConfigBean.setCenterMP4AnimAssetId(c1604570rkS.LJIIIZ);
            iEffectConfigBean.setAlignment(c1604570rkS.LJIIJ);
            iEffectConfigBean.setAlignmentOffset(c1604570rkS.LJIIJJI);
        }
        Spannable spannable = C1596160rWt.LJFF(iEffectConfigBean.getText(), C1588260rK9.LIZ(this.LIZIZ)).LIZ;
        final UserEnterLevelView userEnterLevelView = (UserEnterLevelView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._4tj_res_0x7f0ac7bd);
        final HSImageView hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._4tk_res_0x7f0ac7be);
        if (iEffectConfigBean.getTextIconOverlay() != null && !Lists.isEmpty(iEffectConfigBean.getTextIconOverlay().getUrls())) {
            hSImageView.setVisibility(0);
            ImageUtil.LIZLLL(-1, -1, 0, hSImageView, iEffectConfigBean.getTextIconOverlay(), new ImageLoadListener() { // from class: X.0QFJ
                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final /* synthetic */ void onFailed(IImageModel iImageModel, Exception exc) {
                    ImageLoadListener.CC.$default$onFailed(this, iImageModel, exc);
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final /* synthetic */ void onFinalImageSet(String str2, ImageInfo imageInfo, Animatable animatable) {
                    ImageLoadListener.CC.$default$onFinalImageSet(this, str2, imageInfo, animatable);
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final /* synthetic */ void onImageInfo(ImageInfo imageInfo, boolean z2) {
                    ImageLoadListener.CC.$default$onImageInfo(this, imageInfo, z2);
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final /* synthetic */ void onStarted(IImageModel iImageModel) {
                    ImageLoadListener.CC.$default$onStarted(iImageModel, this);
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final void onSuccess(IImageModel iImageModel, int i2, int i3, boolean z2) {
                    ViewGroup.LayoutParams layoutParams2 = hSImageView.getLayoutParams();
                    int height = hSImageView.getHeight();
                    layoutParams2.height = height;
                    layoutParams2.width = (i2 * height) / i3;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView, layoutParams2);
                }
            }, true);
        }
        final HSImageView hSImageView2 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._4tl_res_0x7f0ac7bf);
        if (iEffectConfigBean.getDynamicImage() != null && !Lists.isEmpty(iEffectConfigBean.getDynamicImage().getUrls())) {
            hSImageView2.setVisibility(0);
            r6 = 0;
            ImageUtil.LJIIIZ(hSImageView2, iEffectConfigBean.getDynamicImage(), new ImageLoadListener() { // from class: X.0QFs
                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final /* synthetic */ void onFailed(IImageModel iImageModel, Exception exc) {
                    ImageLoadListener.CC.$default$onFailed(this, iImageModel, exc);
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final /* synthetic */ void onFinalImageSet(String str2, ImageInfo imageInfo, Animatable animatable) {
                    ImageLoadListener.CC.$default$onFinalImageSet(this, str2, imageInfo, animatable);
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final /* synthetic */ void onImageInfo(ImageInfo imageInfo, boolean z2) {
                    ImageLoadListener.CC.$default$onImageInfo(this, imageInfo, z2);
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final /* synthetic */ void onStarted(IImageModel iImageModel) {
                    ImageLoadListener.CC.$default$onStarted(iImageModel, this);
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final void onSuccess(IImageModel iImageModel, int i2, int i3, boolean z2) {
                    HSImageView hSImageView3;
                    if (viewGroup2 != null && (hSImageView3 = hSImageView2) != null && (hSImageView3.getLayoutParams() instanceof ConstraintLayout.LayoutParams)) {
                        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) hSImageView2.getLayoutParams();
                        if (new SettingKey<Boolean>() { // from class: X.081Z
                            {
                                Boolean bool = Boolean.TRUE;
                            }
                        }.getValue().booleanValue()) {
                            float f = context.getResources().getDisplayMetrics().density / 3.0f;
                            ((ViewGroup.MarginLayoutParams) layoutParams2).height = (int) (i3 * f);
                            ((ViewGroup.MarginLayoutParams) layoutParams2).width = (int) (i2 * f);
                        } else {
                            ((ViewGroup.MarginLayoutParams) layoutParams2).height = i3;
                            ((ViewGroup.MarginLayoutParams) layoutParams2).width = i2;
                        }
                        if (iEffectConfigBean.getAlignment() == 1) {
                            int iLIZIZ = (int) C1621630sBy.LIZIZ(iEffectConfigBean.getAlignmentOffset());
                            layoutParams2.endToEnd = R.id._4tj_res_0x7f0ac7bd;
                            viewGroup2.setPadding(0, 0, iLIZIZ, 0);
                            hSImageView2.setTranslationX(iLIZIZ);
                        }
                        if (this.LJ.LIZJ && viewGroup2.getHeight() > 0 && ((ViewGroup.MarginLayoutParams) layoutParams2).height > viewGroup2.getHeight()) {
                            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) viewGroup2.getLayoutParams();
                            marginLayoutParams2.bottomMargin -= (((ViewGroup.MarginLayoutParams) layoutParams2).height - viewGroup2.getHeight()) / 2;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, marginLayoutParams2);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView2, layoutParams2);
                    }
                }
            });
        } else {
            r6 = 0;
        }
        HSImageView hSImageView3 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.awk);
        if (iEffectConfigBean.getIcon() != null && !Lists.isEmpty(iEffectConfigBean.getIcon().getUrls())) {
            hSImageView3.setVisibility(r6);
            ImageLoader.LIZJ(hSImageView3, iEffectConfigBean.getIcon());
        } else if (!((Boolean) InteractivityOpt.LIZJ(new SettingKey<Boolean>() { // from class: X.081X
            {
                Boolean bool = Boolean.TRUE;
            }
        })).booleanValue() && (layoutParams = viewGroup2.getLayoutParams()) != null) {
            layoutParams.height = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, layoutParams);
        }
        final IImageModel animatedBadge = iEffectConfigBean.getAnimatedBadge();
        if ((animatedBadge != null && animatedBadge.isAnimated()) || iEffectConfigBean.getTextIcon() != null) {
            userEnterLevelView.setEnableBitmap(r6);
        }
        IImageModel textIcon = iEffectConfigBean.getTextIcon();
        if (userEnterLevelView.a != null && !TextUtils.isEmpty(spannable) && textIcon != null) {
            final C1602600rhH c1602600rhH = userEnterLevelView.a;
            if (c1602600rhH.e != null && !TextUtils.isEmpty(spannable)) {
                ViewGroup.LayoutParams layoutParams2 = c1602600rhH.e.getLayoutParams();
                layoutParams2.height = -2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1602600rhH.e, layoutParams2);
                ViewGroup.LayoutParams layoutParams3 = c1602600rhH.a.getLayoutParams();
                layoutParams3.height = InteractivityOpt.LIZ(16.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1602600rhH.a, layoutParams3);
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) c1602600rhH.b.getLayoutParams();
                marginLayoutParams2.rightMargin = InteractivityOpt.LIZ(4.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1602600rhH.b, marginLayoutParams2);
                c1602600rhH.c.setVisibility(8);
                c1602600rhH.d.setVisibility(8);
                c1602600rhH.b.setEllipsize(null);
                c1602600rhH.b.setMaxWidth(c1602600rhH.e.getWidth());
                C1603060ri1 c1603060ri1 = (C1603060ri1) LiveRoomVisionDegradeConfigHelper.LIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(c1603060ri1, "<get-config>(...)");
                if (c1603060ri1.LJI) {
                    TextView textView = c1602600rhH.b;
                    textView.getPaint().setFakeBoldText(true);
                    textView.setTextSize(2, 13.0f);
                    textView.postInvalidate();
                    TextView textView2 = c1602600rhH.c;
                    textView2.getPaint().setFakeBoldText(true);
                    textView2.setTextSize(2, 13.0f);
                    textView2.postInvalidate();
                }
                c1602600rhH.b.setText(spannable);
                ResizableImageLoader.Companion companion = ResizableImageLoader.LIZLLL;
                View view2 = c1602600rhH.e;
                InterfaceC1606730rnw interfaceC1606730rnw = new InterfaceC1606730rnw() { // from class: X.0rhE
                    @Override // X.InterfaceC1606730rnw
                    public final void onFail() {
                        ALogger.d("BaseEnterView", "error load nine patch");
                    }

                    @Override // X.InterfaceC1606730rnw
                    public final void LIZ(NinePatchDrawable ninePatchDrawable) {
                        HSImageView hSImageView4;
                        if (c1602600rhH.e.getPaddingLeft() > InteractivityOpt.LIZ(6.0f) && (hSImageView4 = c1602600rhH.a) != null && (hSImageView4.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) c1602600rhH.a.getLayoutParams();
                            marginLayoutParams3.leftMargin = 0;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1602600rhH.a, marginLayoutParams3);
                        } else if (new SettingKey<Boolean>() { // from class: X.0Ung
                            {
                                Boolean bool = Boolean.TRUE;
                            }
                        }.getValue().booleanValue()) {
                            View view3 = c1602600rhH.e;
                            view3.setPadding(0, view3.getPaddingTop(), c1602600rhH.e.getPaddingRight(), c1602600rhH.e.getPaddingBottom());
                        }
                        C1602600rhH c1602600rhH2 = c1602600rhH;
                        InterfaceC1602610rhI interfaceC1602610rhI = c1602600rhH2.f;
                        if (interfaceC1602610rhI != null) {
                            ((UserEnterLevelView) interfaceC1602610rhI).LJ(c1602600rhH2);
                        }
                    }
                };
                companion.getClass();
                ResizableImageLoader.Companion.LIZ(view2, textIcon, interfaceC1606730rnw, 0.0f);
                if (animatedBadge != null && !CollectionUtils.isEmpty(animatedBadge.getUrls()) && animatedBadge.isAnimated()) {
                    ImageUtil.LIZLLL(-1, -1, 0, c1602600rhH.a, animatedBadge, new ImageLoadListener() { // from class: X.0ZM0
                        @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                        public final /* synthetic */ void onFailed(IImageModel iImageModel, Exception exc) {
                            ImageLoadListener.CC.$default$onFailed(this, iImageModel, exc);
                        }

                        @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                        public final /* synthetic */ void onFinalImageSet(String str2, ImageInfo imageInfo, Animatable animatable) {
                            ImageLoadListener.CC.$default$onFinalImageSet(this, str2, imageInfo, animatable);
                        }

                        @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                        public final /* synthetic */ void onImageInfo(ImageInfo imageInfo, boolean z2) {
                            ImageLoadListener.CC.$default$onImageInfo(this, imageInfo, z2);
                        }

                        @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                        public final /* synthetic */ void onStarted(IImageModel iImageModel) {
                            ImageLoadListener.CC.$default$onStarted(iImageModel, this);
                        }

                        @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                        public final void onSuccess(IImageModel iImageModel, int i2, int i3, boolean z2) {
                            C1602600rhH c1602600rhH2 = c1602600rhH;
                            ViewGroup.LayoutParams layoutParams4 = c1602600rhH2.a.getLayoutParams();
                            int height = c1602600rhH2.a.getHeight();
                            layoutParams4.height = height;
                            layoutParams4.width = (i2 * height) / i3;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1602600rhH2.a, layoutParams4);
                        }
                    }, true);
                } else {
                    ((InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class)).convertHonorImageModel(animatedBadge);
                    ImageLoader.LJIJJ(ImageLoader.LJIIZILJ(animatedBadge, null, null, false), new InterfaceC1611690rvw() { // from class: X.0rhD
                        @Override // X.InterfaceC1611690rvw
                        public final void onFailed() {
                        }

                        @Override // X.InterfaceC1611690rvw
                        public final void onSuccess(Bitmap bitmap) {
                            if (bitmap == null) {
                                return;
                            }
                            Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
                            IImageModel iImageModel = animatedBadge;
                            if (iImageModel != null && iImageModel.getImageType() == 7 && IImageModel.IContent.CC.isValid(animatedBadge.getImageContent())) {
                                String name = animatedBadge.getImageContent().getName();
                                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(animatedBadge.getImageContent().getFontColor());
                                Paint paint = C838930Woq.LIZ;
                                float width = bitmap.getWidth();
                                float height = bitmap.getHeight();
                                Paint paint2 = C838930Woq.LIZ;
                                paint2.setTextSize(0.57f * height);
                                paint2.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                                float fMeasureText = paint2.measureText(name);
                                float f = width - height;
                                if (fMeasureText > f) {
                                    fMeasureText = f;
                                }
                                Canvas canvas = new Canvas(bitmapCopy);
                                Paint.FontMetrics fontMetrics = paint2.getFontMetrics();
                                float f2 = fontMetrics.descent;
                                float f3 = fontMetrics.ascent;
                                float fAbs = ((height - (f2 - f3)) / 2.0f) + Math.abs(f3);
                                float f4 = ((f - fMeasureText) / 2.0f) + height;
                                if (f4 - height >= 4.0f) {
                                    f4 -= 4.0f;
                                }
                                canvas.drawText(name, f4, fAbs, paint2);
                            }
                            if (c1602600rhH.a != null && bitmapCopy != null && bitmapCopy.getHeight() > 0 && bitmapCopy.getWidth() > 0) {
                                ViewGroup.LayoutParams layoutParams4 = c1602600rhH.a.getLayoutParams();
                                int height2 = c1602600rhH.a.getHeight();
                                if (C649420PSn.LIZJ()) {
                                    height2 = (int) (height2 * 1.13d);
                                }
                                layoutParams4.height = height2;
                                layoutParams4.width = (bitmapCopy.getWidth() * height2) / bitmapCopy.getHeight();
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1602600rhH.a, layoutParams4);
                                c1602600rhH.a.setScaleType(ImageView.ScaleType.FIT_XY);
                                c1602600rhH.a.setImageBitmap(bitmapCopy);
                                c1602600rhH.invalidate();
                                C1602600rhH c1602600rhH2 = c1602600rhH;
                                InterfaceC1602610rhI interfaceC1602610rhI = c1602600rhH2.f;
                                if (interfaceC1602610rhI != null) {
                                    ((UserEnterLevelView) interfaceC1602610rhI).LJ(c1602600rhH2);
                                }
                            }
                        }
                    });
                }
            }
            userEnterLevelView.b = BitmapTranslateUtils.LIZ(userEnterLevelView.a);
            userEnterLevelView.r = userEnterLevelView.a.getWidth();
            userEnterLevelView.s = userEnterLevelView.a.getHeight();
            userEnterLevelView.addView(userEnterLevelView.a);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(userEnterLevelView, new ACListenerS44S0200000_32(c1604150rjm, baseEnterUserMessage, 8));
        userEnterLevelView.setEnableShader(iEffectConfigBean.hasSweepLight());
        userEnterLevelView.setEnableShader(false);
        viewGroup2.setX(0.0f);
        viewGroup2.setY(0.0f);
        viewGroup.addView(viewGroup2);
        C1603950rjS c1603950rjS = baseEnterUserMessage.LJIIJJI;
        if (c1603950rjS != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c1603950rjS.LIZ);
            if (context.getResources().getConfiguration().orientation == 1) {
                str = c1603950rjS.LIZIZ;
            } else {
                str = c1603950rjS.LIZJ;
            }
            sb.append(str);
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = null;
        }
        Uri uriBuild = new Uri.Builder().scheme("file").path(strRelease).build();
        if (!TextUtils.isEmpty(strRelease)) {
            if (iEffectConfigBean.getCenterAnimAssetId() != 0) {
                final HSImageView hSImageView4 = new HSImageView(context);
                final FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -2, 80);
                viewGroup.addView(hSImageView4, layoutParams4);
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(uriBuild);
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0rjX
                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onFinalImageSet(String str2, Object obj, Animatable animatable) {
                        if (((ImageInfo) obj) != null) {
                            int iRound = Math.round(hSImageView4.getWidth() / (r8.getWidth() / r8.getHeight()));
                            int[] iArr = new int[2];
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewGroup2, iArr);
                            int i2 = iArr[1];
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(userEnterLevelView, iArr);
                            int i3 = iArr[1] - i2;
                            int height = userEnterLevelView.getHeight();
                            int height2 = c1604150rjm.LIZ - ((viewGroup2.getHeight() - height) - i3);
                            FrameLayout.LayoutParams layoutParams5 = layoutParams4;
                            layoutParams5.height = iRound;
                            layoutParams5.bottomMargin = height2 - ((iRound - height) / 2);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView4, layoutParams5);
                        }
                    }
                });
                hSImageView4.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                view = hSImageView4;
            } else {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d431b, viewGroup, false);
                FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-1, -2);
                layoutParams5.gravity = 8388691;
                if (context.getResources().getConfiguration().orientation == 1) {
                    z = true;
                } else {
                    z = false;
                    layoutParams5.width = C1752906my.LIZJ(context);
                }
                viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams5);
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
                if (z) {
                    i = c1604150rjm.LIZ - LIZLLL;
                } else {
                    i = 0;
                }
                marginLayoutParams3.bottomMargin = i;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, marginLayoutParams3);
                DraweeView draweeView = (DraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4_m_res_0x7f0aca73);
                FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) draweeView.getLayoutParams();
                layoutParams6.height = C1621630sBy.LIZJ(255.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(draweeView, layoutParams6);
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder2 = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setUri(uriBuild);
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setAutoPlayAnimations(true);
                draweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.build());
                view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
            LJFF(viewGroup2, view, baseEnterUserMessage, iEffectConfigBean, viewGroup, interfaceC1604510rkM);
            return;
        }
        long centerMP4AnimAssetId = iEffectConfigBean.getCenterMP4AnimAssetId();
        IAssetsManager mgr = ((InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class)).mo306getAssetsManager();
        Intrinsics.checkNotNullParameter(mgr, "mgr");
        IAssetsModel iAssetsModelWa = mgr.Wa(centerMP4AnimAssetId);
        if (iAssetsModelWa != null && iAssetsModelWa.getResourceType() == 4 && (dataCenter = this.LIZIZ) != null) {
            IMessageManager iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null);
            if (iMessageManager == null || !(context instanceof Activity)) {
                return;
            }
            IPrizeNoticeMessage iPrizeNoticeMessage = (IPrizeNoticeMessage) C21248617yr.LIZLLL(IPrizeNoticeMessage.class);
            iPrizeNoticeMessage.setAssetId(centerMP4AnimAssetId);
            iPrizeNoticeMessage.setVideoCallback(new InterfaceC1626680sK7() { // from class: X.0rjT
                public int LIZ;
                public int LIZIZ;

                @Override // X.InterfaceC1626680sK7
                public final void LIZLLL() {
                }

                @Override // X.InterfaceC1626680sK7
                public final void onError(Throwable th) {
                }

                @Override // X.InterfaceC1626680sK7
                public final void LIZ() throws JSONException {
                    this.LJIIIIZZ.LJFF(viewGroup2, null, baseEnterUserMessage, iEffectConfigBean, viewGroup, interfaceC1604510rkM);
                }

                @Override // X.InterfaceC1626680sK7
                public final void LIZJ(C1604210rjs c1604210rjs) {
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(userEnterLevelView, iArr);
                    int iLJJI = C1621630sBy.LJJI();
                    int i2 = (this.LIZIZ * iLJJI) / this.LIZ;
                    int height = ((iArr[1] + (userEnterLevelView.getHeight() / 2)) - C1621630sBy.LJJII()) - (i2 / 2);
                    c1604210rjs.LIZ = iLJJI;
                    c1604210rjs.LIZIZ = i2;
                    c1604210rjs.LIZJ = 0;
                    c1604210rjs.LIZLLL = height;
                }

                @Override // X.InterfaceC1626680sK7
                public final void LIZIZ(int i2, int i3) {
                    this.LIZ = i2;
                    this.LIZIZ = i3;
                }
            });
            iMessageManager.insertMessage((IMessage) iPrizeNoticeMessage, true);
            return;
        }
        LJFF(viewGroup2, null, baseEnterUserMessage, iEffectConfigBean, viewGroup, interfaceC1604510rkM);
    }
}
