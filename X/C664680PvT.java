package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.AvatarType;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.dynamicelement.MultiLinkMicSeatGiftIconElement;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.layeraudio.guest.MultiLinkAudioFirstUserMicSeatEnlargeStageLayer;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridgeKt;
import com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext;
import com.bytedance.android.live.liveinteract.videotalk.quickinteract.QuickInteractTask;
import com.bytedance.android.live.liveinteract.videotalk.quickinteract.interactView.LinkMicQuickInteractView;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.SelfDisciplineContext;
import com.bytedance.android.liveinteract.multianchor.model.IMicDress;
import com.bytedance.android.liveinteract.multianchor.model.IVoiceWave;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.common.AnchorPauseTipsView;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.interact.VolumeAnimUtils;
import com.bytedance.android.livesdk.utils.LiveBlurProcessor;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* renamed from: X.0PvT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C664680PvT extends AbstractC663910PuE<C664550PvG> implements InterfaceC663300PtF, InterfaceC663280PtD, InterfaceC663270PtC, InterfaceC662920Psd<C664550PvG> {
    public C664550PvG e;
    public HSImageView f;
    public ConstraintLayout g;
    public HSImageView h;
    public HSImageView i;
    public AnchorPauseTipsView j;
    public TextView k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public MultiLinkMicSeatGiftIconElement f1981m;
    public FrameLayout n;
    public View o;
    public HSImageView p;
    public VolumeAnimUtils q;
    public AnimatorSet r;

    @Override // X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public void LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC663300PtF
    public void LIZLLL() {
    }

    @Override // X.InterfaceC663300PtF
    public boolean LJFF() {
        return true;
    }

    public boolean LJJII() {
        return this instanceof MultiLinkAudioFirstUserMicSeatEnlargeStageLayer;
    }

    public C665230PwM LJJIIJ() {
        return null;
    }

    public View LJJIIJZLJL() {
        return null;
    }

    public Integer LJJIIZ() {
        return null;
    }

    public void LJJIJIIJI() {
    }

    public void LJJIJIL(boolean z) {
    }

    @Override // X.InterfaceC663270PtC
    public void onEmojiAnimEvent(AbstractC659210Pme event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // X.InterfaceC663280PtD
    public final void LJIIIIZZ() {
        LJJ();
        LJJIJL();
    }

    @Override // X.InterfaceC663280PtD
    public final void LJII() {
        MultiLinkMicSeatGiftIconElement multiLinkMicSeatGiftIconElement = this.f1981m;
        if (multiLinkMicSeatGiftIconElement != null) {
            multiLinkMicSeatGiftIconElement.LJ(8);
        }
    }

    @Override // X.AbstractC663910PuE
    public final IVoiceLiveTheme LJIJI() {
        C664550PvG c664550PvG = this.e;
        if (c664550PvG != null) {
            return c664550PvG.LIZJ;
        }
        return null;
    }

    public final void LJJIJIIJIL() {
        C0CI6 c0ci6;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        C664550PvG c664550PvG = this.e;
        if (c664550PvG != null && (c0ci6 = c664550PvG.LJIIJ) != null && (iLinkPlayerInfoBridge = c0ci6.LIZ) != null && ILinkPlayerInfoBridgeKt.hasSpecialRadioEffect(iLinkPlayerInfoBridge)) {
            LJJIII();
            return;
        }
        HSImageView hSImageView = this.i;
        if (hSImageView != null) {
            hSImageView.setController(null);
        }
        HSImageView hSImageView2 = this.i;
        if (hSImageView2 == null) {
            return;
        }
        hSImageView2.setVisibility(4);
    }

    public void LJJIJL() {
        AnchorPauseTipsView anchorPauseTipsView;
        C0CI6 c0ci6;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        SelfDisciplineContext.i.getClass();
        if (!C311330C2e.LJI()) {
            C307130Bu8.e.getClass();
            if (!C307120Bu7.LJII() && ((anchorPauseTipsView = this.j) == null || anchorPauseTipsView.getVisibility() != 0)) {
                C664550PvG c664550PvG = this.e;
                if (c664550PvG != null && (c0ci6 = c664550PvG.LJIIJ) != null && (iLinkPlayerInfoBridge = c0ci6.LIZ) != null && iLinkPlayerInfoBridge.isOpenSendGift()) {
                    MultiLinkMicSeatGiftIconElement multiLinkMicSeatGiftIconElement = this.f1981m;
                    if (multiLinkMicSeatGiftIconElement == null) {
                        return;
                    }
                    multiLinkMicSeatGiftIconElement.LJ(0);
                    return;
                }
                MultiLinkMicSeatGiftIconElement multiLinkMicSeatGiftIconElement2 = this.f1981m;
                if (multiLinkMicSeatGiftIconElement2 == null) {
                    return;
                }
                multiLinkMicSeatGiftIconElement2.LJ(8);
                return;
            }
        }
        MultiLinkMicSeatGiftIconElement multiLinkMicSeatGiftIconElement3 = this.f1981m;
        if (multiLinkMicSeatGiftIconElement3 != null) {
            multiLinkMicSeatGiftIconElement3.LJ(8);
        }
    }

    public final void LJJIJLIJ() {
        C0CI6 c0ci6;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        C664550PvG c664550PvG = this.e;
        if (c664550PvG != null && (c0ci6 = c664550PvG.LJIIJ) != null && (iLinkPlayerInfoBridge = c0ci6.LIZ) != null) {
            ILinkPlayerInfoBridgeKt.hasSpecialRadioEffect(iLinkPlayerInfoBridge);
            if (!ILinkPlayerInfoBridgeKt.isTalking(iLinkPlayerInfoBridge) && ILinkPlayerInfoBridgeKt.hasSpecialRadioEffect(iLinkPlayerInfoBridge)) {
                HSImageView hSImageView = this.i;
                if (hSImageView != null) {
                    hSImageView.setController(null);
                }
                LJJIII();
                return;
            }
            if (ILinkPlayerInfoBridgeKt.isTalking(iLinkPlayerInfoBridge) || ILinkPlayerInfoBridgeKt.hasSpecialRadioEffect(iLinkPlayerInfoBridge)) {
                return;
            }
            HSImageView hSImageView2 = this.i;
            if (hSImageView2 != null) {
                hSImageView2.setController(null);
            }
            HSImageView hSImageView3 = this.i;
            if (hSImageView3 == null) {
                return;
            }
            hSImageView3.setVisibility(4);
        }
    }

    @Override // X.InterfaceC663300PtF
    public C659260Pmj LJI() {
        int width;
        int height;
        boolean z;
        String idString;
        C0CI6 c0ci6;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        IBaseUser user;
        IImageModel iImageModelLJIIIZ;
        List<String> urls;
        C0CI6 c0ci62;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge2;
        IBaseUser user2;
        String idString2;
        C0CI6 c0ci63;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge3;
        IBaseUser user3;
        IImageModel iImageModelLJIIIZ2;
        List<String> urls2;
        C0CI6 c0ci64;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge4;
        IBaseUser user4;
        ConstraintLayout constraintLayout;
        HSImageView hSImageView = this.h;
        if (hSImageView != null) {
            width = hSImageView.getWidth();
        } else {
            width = 0;
        }
        HSImageView hSImageView2 = this.h;
        if (hSImageView2 != null) {
            height = hSImageView2.getHeight();
        } else {
            height = 0;
        }
        if (width > 0 && height > 0 && (constraintLayout = this.g) != null && constraintLayout.getVisibility() == 0) {
            z = false;
        } else {
            z = true;
        }
        String str = null;
        if (z) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(LJIILLIIL(), new int[2]);
            float width2 = r4[0] + (LJIILLIIL().getWidth() / 2.0f);
            float height2 = r4[1] + (LJIILLIIL().getHeight() / 2.0f);
            HSImageView hSImageView3 = this.h;
            HSImageView hSImageView4 = this.f;
            C664550PvG c664550PvG = this.e;
            if (c664550PvG != null && (c0ci64 = c664550PvG.LJIIJ) != null && (iLinkPlayerInfoBridge4 = c0ci64.LIZ) != null && (user4 = iLinkPlayerInfoBridge4.getUser()) != null) {
                idString2 = user4.getIdString();
            } else {
                idString2 = null;
            }
            C664550PvG c664550PvG2 = this.e;
            if (c664550PvG2 != null && (c0ci63 = c664550PvG2.LJIIJ) != null && (iLinkPlayerInfoBridge3 = c0ci63.LIZ) != null && (user3 = iLinkPlayerInfoBridge3.getUser()) != null && (iImageModelLJIIIZ2 = C309430Bxq.LJIIIZ(AvatarType.AVATAR_THUMB.getValue(), user3)) != null && (urls2 = iImageModelLJIIIZ2.getUrls()) != null) {
                str = urls2.get(0);
            }
            return new C659260Pmj(hSImageView3, hSImageView4, idString2, true, width2, height2, str, false, null, null, null, 1920);
        }
        HSImageView hSImageView5 = this.h;
        HSImageView hSImageView6 = this.f;
        C664550PvG c664550PvG3 = this.e;
        if (c664550PvG3 != null && (c0ci62 = c664550PvG3.LJIIJ) != null && (iLinkPlayerInfoBridge2 = c0ci62.LIZ) != null && (user2 = iLinkPlayerInfoBridge2.getUser()) != null) {
            idString = user2.getIdString();
        } else {
            idString = null;
        }
        C664550PvG c664550PvG4 = this.e;
        if (c664550PvG4 != null && (c0ci6 = c664550PvG4.LJIIJ) != null && (iLinkPlayerInfoBridge = c0ci6.LIZ) != null && (user = iLinkPlayerInfoBridge.getUser()) != null && (iImageModelLJIIIZ = C309430Bxq.LJIIIZ(AvatarType.AVATAR_THUMB.getValue(), user)) != null && (urls = iImageModelLJIIIZ.getUrls()) != null) {
            str = urls.get(0);
        }
        return new C659260Pmj(hSImageView5, hSImageView6, idString, false, 0.0f, 0.0f, str, false, null, null, null, 1976);
    }

    public void LJJIII() {
        C0CI6 c0ci6;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        String str;
        IVoiceWave voiceWave;
        IImageModel mediumImg;
        List<String> urls;
        DraweeController controller;
        Animatable animatable;
        DraweeController controller2;
        C664550PvG c664550PvG = this.e;
        DraweeController controller3 = null;
        if (c664550PvG != null && (c0ci6 = c664550PvG.LJIIJ) != null && (iLinkPlayerInfoBridge = c0ci6.LIZ) != null && ILinkPlayerInfoBridgeKt.hasSpecialRadioEffect(iLinkPlayerInfoBridge)) {
            HSImageView hSImageView = this.i;
            if (hSImageView != null && hSImageView.getController() != null) {
                HSImageView hSImageView2 = this.i;
                if (hSImageView2 != null && (controller = hSImageView2.getController()) != null && controller.getAnimatable() != null) {
                    HSImageView hSImageView3 = this.i;
                    if (hSImageView3 != null && (controller2 = hSImageView3.getController()) != null) {
                        animatable = controller2.getAnimatable();
                    } else {
                        animatable = null;
                    }
                    if (animatable instanceof AnimatedDrawable2) {
                        HSImageView hSImageView4 = this.i;
                        if (hSImageView4 != null) {
                            controller3 = hSImageView4.getController();
                        }
                        Intrinsics.checkNotNull(controller3);
                        Animatable animatable2 = controller3.getAnimatable();
                        Intrinsics.checkNotNull(animatable2, "null cannot be cast to non-null type com.facebook.fresco.animation.drawable.AnimatedDrawable2");
                        AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable2;
                        animatedDrawable2.stop();
                        animatedDrawable2.jumpToFrame(1);
                        return;
                    }
                    return;
                }
                return;
            }
            try {
                IMicDress micDress = iLinkPlayerInfoBridge.getMicDress();
                if (micDress != null && (voiceWave = micDress.getVoiceWave()) != null && (mediumImg = voiceWave.getMediumImg()) != null && (urls = mediumImg.getUrls()) != null) {
                    str = urls.get(0);
                } else {
                    str = null;
                }
                BaseControllerListener<ImageInfo> baseControllerListener = new BaseControllerListener<ImageInfo>() { // from class: X.0Pvu
                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onFinalImageSet(String str2, Object obj, Animatable animatable3) {
                        AnimatedDrawable2 animatedDrawable22;
                        if ((animatable3 instanceof AnimatedDrawable2) && (animatedDrawable22 = (AnimatedDrawable2) animatable3) != null) {
                            animatedDrawable22.stop();
                            animatedDrawable22.jumpToFrame(1);
                        }
                    }
                };
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(str);
                HSImageView hSImageView5 = this.i;
                if (hSImageView5 != null) {
                    controller3 = hSImageView5.getController();
                }
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(controller3);
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(baseControllerListener);
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(false);
                AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
                Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
                HSImageView hSImageView6 = this.i;
                if (hSImageView6 != null) {
                    hSImageView6.setController(abstractDraweeControllerBuild);
                }
                HSImageView hSImageView7 = this.i;
                if (hSImageView7 == null) {
                    return;
                }
                hSImageView7.setVisibility(0);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.com29.lay1.gue9.mul108", "fre8rad2ef", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("MultiLinkGuestMicSeatBasicLayer", "get url fail. Exception type:".concat(e.getClass().getSimpleName()));
            }
        }
    }

    public void LJJ() {
        boolean z;
        IImageModel avatarMedium;
        C0CI6 c0ci6;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        IBaseUser user;
        Drawable background;
        int i;
        C0CI6 c0ci62;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge2;
        IBaseUser user2;
        C0CI6 c0ci63;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge3;
        String realNickName;
        C0CI6 c0ci64;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge4;
        IBaseUser user3;
        C0CI6 c0ci65;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge5;
        IBaseUser user4;
        String nickName;
        C0CI6 c0ci66;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge6;
        IBaseUser user5;
        String str;
        C0CI6 c0ci67;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge7;
        IBaseUser user6;
        IImageModel avatarMedium2;
        List<String> urls;
        C0CI6 c0ci68;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge8;
        C664550PvG c664550PvG = this.e;
        if (c664550PvG != null && (c0ci68 = c664550PvG.LJIIJ) != null && (iLinkPlayerInfoBridge8 = c0ci68.LIZ) != null && iLinkPlayerInfoBridge8.isAnonymous()) {
            z = true;
        } else {
            z = false;
        }
        IImageModel avatarMedium3 = null;
        if (z) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            C664550PvG c664550PvG2 = this.e;
            if (c664550PvG2 != null && (c0ci67 = c664550PvG2.LJIIJ) != null && (iLinkPlayerInfoBridge7 = c0ci67.LIZ) != null && (user6 = iLinkPlayerInfoBridge7.getUser()) != null && (avatarMedium2 = user6.getAvatarMedium()) != null && (urls = avatarMedium2.getUrls()) != null) {
                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls);
            } else {
                str = null;
            }
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(str);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0Pvr
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str2, Object obj, Animatable animatable) {
                    Drawable background2;
                    HSImageView hSImageView = this.LIZ.h;
                    if (hSImageView != null && (background2 = hSImageView.getBackground()) != null) {
                        background2.setAlpha(0);
                    }
                }
            });
            AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
            HSImageView hSImageView = this.h;
            if (hSImageView != null) {
                hSImageView.setController(abstractDraweeControllerBuild);
            }
        } else {
            HSImageView hSImageView2 = this.h;
            if (hSImageView2 != null && (background = hSImageView2.getBackground()) != null) {
                background.setAlpha(1);
            }
            HSImageView hSImageView3 = this.h;
            C664550PvG c664550PvG3 = this.e;
            if (c664550PvG3 != null && (c0ci6 = c664550PvG3.LJIIJ) != null && (iLinkPlayerInfoBridge = c0ci6.LIZ) != null && (user = iLinkPlayerInfoBridge.getUser()) != null) {
                avatarMedium = user.getAvatarMedium();
            } else {
                avatarMedium = null;
            }
            LiveImageUtils.LJJI(hSImageView3, avatarMedium);
        }
        C664550PvG c664550PvG4 = this.e;
        if (c664550PvG4 != null && (c0ci65 = c664550PvG4.LJIIJ) != null && (iLinkPlayerInfoBridge5 = c0ci65.LIZ) != null && (user4 = iLinkPlayerInfoBridge5.getUser()) != null && user4.isMysteryMan()) {
            TextView textView = this.k;
            if (textView != null) {
                C664550PvG c664550PvG5 = this.e;
                if (c664550PvG5 != null && (c0ci66 = c664550PvG5.LJIIJ) != null && (iLinkPlayerInfoBridge6 = c0ci66.LIZ) != null && (user5 = iLinkPlayerInfoBridge6.getUser()) != null) {
                    nickName = user5.getNickName();
                } else {
                    nickName = null;
                }
                textView.setText(nickName);
            }
            HSImageView hSImageView4 = this.f;
            if (hSImageView4 != null) {
                hSImageView4.setController(null);
            }
            HSImageView hSImageView5 = this.f;
            if (hSImageView5 != null) {
                hSImageView5.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffa393c8"));
                return;
            }
            return;
        }
        TextView textView2 = this.k;
        if (textView2 != null) {
            C664550PvG c664550PvG6 = this.e;
            if (c664550PvG6 != null && (c0ci64 = c664550PvG6.LJIIJ) != null && (iLinkPlayerInfoBridge4 = c0ci64.LIZ) != null && (user3 = iLinkPlayerInfoBridge4.getUser()) != null) {
                realNickName = user3.getRealNickName();
            } else {
                realNickName = null;
            }
            textView2.setText(realNickName);
        }
        C664550PvG c664550PvG7 = this.e;
        if (c664550PvG7 != null && (c0ci63 = c664550PvG7.LJIIJ) != null && (iLinkPlayerInfoBridge3 = c0ci63.LIZ) != null && iLinkPlayerInfoBridge3.isAnonymous()) {
            i = 50;
        } else {
            i = 15;
        }
        HSImageView hSImageView6 = this.f;
        C664550PvG c664550PvG8 = this.e;
        if (c664550PvG8 != null && (c0ci62 = c664550PvG8.LJIIJ) != null && (iLinkPlayerInfoBridge2 = c0ci62.LIZ) != null && (user2 = iLinkPlayerInfoBridge2.getUser()) != null) {
            avatarMedium3 = user2.getAvatarMedium();
        }
        ImageLoader.LJIIIZ(hSImageView6, avatarMedium3, new LiveBlurProcessor(i));
    }

    public final void LJJIFFI() {
        AnimatorSet.Builder builderPlay;
        AnimatorSet.Builder builderWith;
        AnimatorSet.Builder builderWith2;
        AnimatorSet animatorSet = this.r;
        if ((animatorSet != null && animatorSet.isRunning()) || this.h == null) {
            return;
        }
        this.r = new AnimatorSet();
        PropertyValuesHolder propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_X, 1.0f, 1.2f);
        PropertyValuesHolder propertyValuesHolderOfFloat2 = PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_Y, 1.0f, 1.2f);
        PropertyValuesHolder propertyValuesHolderOfFloat3 = PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_X, 1.2f, 1.0f);
        PropertyValuesHolder propertyValuesHolderOfFloat4 = PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_Y, 1.2f, 1.0f);
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this.h, propertyValuesHolderOfFloat, propertyValuesHolderOfFloat2);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder, "ofPropertyValuesHolder(...)");
        objectAnimatorOfPropertyValuesHolder.setDuration(160L);
        ObjectAnimator objectAnimatorOfPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(this.o, propertyValuesHolderOfFloat, propertyValuesHolderOfFloat2);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder2, "ofPropertyValuesHolder(...)");
        objectAnimatorOfPropertyValuesHolder2.setDuration(160L);
        ObjectAnimator objectAnimatorOfPropertyValuesHolder3 = ObjectAnimator.ofPropertyValuesHolder(this.p, propertyValuesHolderOfFloat, propertyValuesHolderOfFloat2);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder3, "ofPropertyValuesHolder(...)");
        objectAnimatorOfPropertyValuesHolder3.setDuration(160L);
        ObjectAnimator objectAnimatorOfPropertyValuesHolder4 = ObjectAnimator.ofPropertyValuesHolder(this.h, propertyValuesHolderOfFloat3, propertyValuesHolderOfFloat4);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder4, "ofPropertyValuesHolder(...)");
        objectAnimatorOfPropertyValuesHolder4.setDuration(300L);
        ObjectAnimator objectAnimatorOfPropertyValuesHolder5 = ObjectAnimator.ofPropertyValuesHolder(this.o, propertyValuesHolderOfFloat3, propertyValuesHolderOfFloat4);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder5, "ofPropertyValuesHolder(...)");
        objectAnimatorOfPropertyValuesHolder5.setDuration(300L);
        ObjectAnimator objectAnimatorOfPropertyValuesHolder6 = ObjectAnimator.ofPropertyValuesHolder(this.p, propertyValuesHolderOfFloat3, propertyValuesHolderOfFloat4);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder6, "ofPropertyValuesHolder(...)");
        objectAnimatorOfPropertyValuesHolder6.setDuration(300L);
        AnimatorSet animatorSet2 = new AnimatorSet();
        AnimatorSet.Builder builderPlay2 = animatorSet2.play(objectAnimatorOfPropertyValuesHolder);
        if (builderPlay2 != null && (builderWith2 = builderPlay2.with(objectAnimatorOfPropertyValuesHolder2)) != null) {
            builderWith2.with(objectAnimatorOfPropertyValuesHolder3);
        }
        AnimatorSet animatorSet3 = new AnimatorSet();
        AnimatorSet.Builder builderPlay3 = animatorSet3.play(objectAnimatorOfPropertyValuesHolder4);
        if (builderPlay3 != null && (builderWith = builderPlay3.with(objectAnimatorOfPropertyValuesHolder5)) != null) {
            builderWith.with(objectAnimatorOfPropertyValuesHolder6);
        }
        AnimatorSet animatorSet4 = this.r;
        if (animatorSet4 != null && (builderPlay = animatorSet4.play(animatorSet2)) != null) {
            builderPlay.before(animatorSet3);
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 1;
        AnimatorSet animatorSet5 = this.r;
        if (animatorSet5 != null) {
            TimonTransmit.android_animation_Animator_addListener(animatorSet5, new AnimatorListenerAdapter() { // from class: X.0PwI
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation, boolean z) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation, z);
                    HSImageView hSImageView = this.a.p;
                    if (hSImageView != null) {
                        hSImageView.setVisibility(0);
                    }
                    String value = new SSettingKey<String>() { // from class: X.0PwJ
                    }.getValue();
                    HSImageView hSImageView2 = this.a.p;
                    if (hSImageView2 != null) {
                        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
                        pipelineDraweeControllerBuilder.setUri(value);
                        final C664680PvT c664680PvT = this.a;
                        final Ref.IntRef intRef2 = intRef;
                        pipelineDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0PzC
                            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                                AnimatedDrawable2 animatedDrawable2;
                                super.onFinalImageSet(str, obj, animatable);
                                if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable) != null) {
                                    animatedDrawable2.setPrivateFrameScheduler(new C1890170zB6(((AnimatedDrawable2) animatable).getAnimationBackend()));
                                }
                                final C664680PvT c664680PvT2 = c664680PvT;
                                HSImageView hSImageView3 = c664680PvT2.p;
                                if (hSImageView3 != null) {
                                    final Ref.IntRef intRef3 = intRef2;
                                    TimonTransmit.android_view_View_postDelayed(hSImageView3, new Runnable() { // from class: X.0Pvp
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            HSImageView hSImageView4 = c664680PvT2.p;
                                            if (hSImageView4 != null) {
                                                hSImageView4.setController(null);
                                            }
                                            HSImageView hSImageView5 = c664680PvT2.p;
                                            if (hSImageView5 != null) {
                                                hSImageView5.setVisibility(8);
                                            }
                                            if (intRef3.element < 3) {
                                                AnimatorSet animatorSet6 = c664680PvT2.r;
                                                if (animatorSet6 != null) {
                                                    animatorSet6.start();
                                                }
                                                intRef3.element++;
                                            }
                                        }
                                    }, 500L);
                                }
                            }
                        });
                        hSImageView2.setController(pipelineDraweeControllerBuilder.build());
                    }
                }
            });
        }
        AnimatorSet animatorSet6 = this.r;
        if (animatorSet6 == null) {
            return;
        }
        animatorSet6.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJJIL(int r4) {
        /*
            r3 = this;
            X.0PvG r0 = r3.e
            r2 = 0
            if (r0 == 0) goto L58
            X.0CI6 r0 = r0.LJIIJ
            if (r0 == 0) goto L58
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = r0.LIZ
            if (r0 == 0) goto L58
            int r1 = r0.getRoomLinkSilenceStatus()
            r0 = 1
            if (r1 != r0) goto L58
        L14:
            if (r0 == 0) goto L31
            android.view.View r0 = r3.l
            if (r0 == 0) goto L1d
            r0.setVisibility(r2)
        L1d:
            android.view.View r1 = r3.l
            boolean r0 = r1 instanceof android.widget.ImageView
            if (r0 == 0) goto L2d
            android.widget.ImageView r1 = (android.widget.ImageView) r1
            if (r1 == 0) goto L2d
            r0 = 2131258515(0x7f086c93, float:1.8133876E38)
            r1.setImageResource(r0)
        L2d:
            r3.LJJIJIIJIL()
        L30:
            return
        L31:
            if (r4 == 0) goto L4e
            android.view.View r0 = r3.l
            if (r0 == 0) goto L3a
            r0.setVisibility(r2)
        L3a:
            android.view.View r1 = r3.l
            boolean r0 = r1 instanceof android.widget.ImageView
            if (r0 == 0) goto L4a
            android.widget.ImageView r1 = (android.widget.ImageView) r1
            if (r1 == 0) goto L4a
            r0 = 2131258647(0x7f086d17, float:1.8134143E38)
            r1.setImageResource(r0)
        L4a:
            r3.LJJIJIIJIL()
            return
        L4e:
            android.view.View r1 = r3.l
            if (r1 == 0) goto L30
            r0 = 8
            r1.setVisibility(r0)
            return
        L58:
            r0 = 0
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C664680PvT.LJJIL(int):void");
    }

    @Override // X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public void LIZ(Context context) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(context, "context");
        super.LIZ(context);
        this.f = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0_5_res_0x7f0ab175);
        this.g = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0_6_res_0x7f0ab176);
        this.h = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0_v_res_0x7f0ab16b);
        this.j = (AnchorPauseTipsView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0_m_res_0x7f0ab1b2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0_e_res_0x7f0ab182);
        this.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0_c_res_0x7f0ab180);
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0___res_0x7f0ab17b);
        this.i = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._1gp_res_0x7f0ab2cd);
        if (!(this instanceof C664750Pva) && !(this instanceof C664730PvY)) {
            this.f1981m = new MultiLinkMicSeatGiftIconElement((LinkMicQuickInteractView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0_7_res_0x7f0ab177), false);
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id.tis);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof FrameLayout) {
                viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            } else {
                viewGroup = null;
            }
            LinkMicQuickInteractView linkMicQuickInteractView = new LinkMicQuickInteractView(context, null, 6);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 19;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linkMicQuickInteractView, layoutParams);
            linkMicQuickInteractView.setId(R.id._0_9_res_0x7f0ab179);
            SceneContextHookUtil.setViewInvokePoint(linkMicQuickInteractView, "com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.guest.MultiLinkGuestMicSeatBasicLayer.onCreate()");
            if (viewGroup != null) {
                viewGroup.addView(linkMicQuickInteractView);
            }
            LinkMicQuickInteractView.LIZ(linkMicQuickInteractView, true, false, 2);
            linkMicQuickInteractView.x = "0";
            linkMicQuickInteractView.n.LJI();
            MultiLinkMicSeatGiftIconElement multiLinkMicSeatGiftIconElement = new MultiLinkMicSeatGiftIconElement(linkMicQuickInteractView, true);
            this.f1981m = multiLinkMicSeatGiftIconElement;
            multiLinkMicSeatGiftIconElement.LJ(8);
        }
        this.n = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._1hz_res_0x7f0ab2ff);
        this.q = new VolumeAnimUtils(this.i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C664680PvT(MicSeatScene scene, InterfaceC664060PuT interfaceC664060PuT) {
        super(scene, interfaceC664060PuT);
        Intrinsics.checkNotNullParameter(scene, "scene");
    }

    public final void LJJI(String score, String playerUid) throws NumberFormatException {
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        LinkMicQuickInteractView linkMicQuickInteractView;
        LinkMicQuickInteractView linkMicQuickInteractView2;
        C0CI6 c0ci6;
        Intrinsics.checkNotNullParameter(score, "score");
        Intrinsics.checkNotNullParameter(playerUid, "playerUid");
        C664550PvG c664550PvG = this.e;
        if (c664550PvG != null && (c0ci6 = c664550PvG.LJIIJ) != null) {
            iLinkPlayerInfoBridge = c0ci6.LIZ;
        } else {
            iLinkPlayerInfoBridge = null;
        }
        InterfaceC311380C2j.LJJJJJL.getClass();
        if (C0C2Z.LIZJ(iLinkPlayerInfoBridge) && C0C2Z.LIZ() != null) {
            TeamFightContext.j.getClass();
            if ((C306630BtK.LJI() || C306630BtK.LJFF()) && C309430Bxq.LJIIL()) {
                MultiLinkMicSeatGiftIconElement multiLinkMicSeatGiftIconElement = this.f1981m;
                if (multiLinkMicSeatGiftIconElement != null) {
                    multiLinkMicSeatGiftIconElement.LIZJ(new QuickInteractTask(C309430Bxq.LJJJJZI(), score, 0L, null, null, null, 0, null, false, null, null, null, null, 8188));
                    return;
                }
                return;
            }
            InterfaceC311380C2j interfaceC311380C2jLIZ = C0C2Z.LIZ();
            Intrinsics.checkNotNull(interfaceC311380C2jLIZ);
            if (!interfaceC311380C2jLIZ.isEmpty() && !C306630BtK.LJI() && !C306630BtK.LJFF()) {
                C307130Bu8.e.getClass();
                if (!C307120Bu7.LJII()) {
                    C306480Bt5.h.getClass();
                    InterfaceC308290Bw0 interfaceC308290Bw0LIZJ = C306470Bt4.LIZJ();
                    if (interfaceC308290Bw0LIZJ == null || !interfaceC308290Bw0LIZJ.LLLLIL()) {
                        MultiLinkMicSeatGiftIconElement multiLinkMicSeatGiftIconElement2 = this.f1981m;
                        if (multiLinkMicSeatGiftIconElement2 == null) {
                            return;
                        }
                        multiLinkMicSeatGiftIconElement2.LIZJ(new QuickInteractTask(C309430Bxq.LJJJJZI(), score, 0L, null, null, null, 0, null, false, null, null, null, null, 8188));
                        return;
                    }
                }
            }
            MultiLinkMicSeatGiftIconElement multiLinkMicSeatGiftIconElement3 = this.f1981m;
            if (multiLinkMicSeatGiftIconElement3 == null || multiLinkMicSeatGiftIconElement3.LIZIZ() != null || (linkMicQuickInteractView2 = multiLinkMicSeatGiftIconElement3.LIZIZ) == null) {
                return;
            }
            linkMicQuickInteractView2.LIZIZ(score, playerUid);
            return;
        }
        MultiLinkMicSeatGiftIconElement multiLinkMicSeatGiftIconElement4 = this.f1981m;
        if (multiLinkMicSeatGiftIconElement4 == null || multiLinkMicSeatGiftIconElement4.LIZIZ() != null || (linkMicQuickInteractView = multiLinkMicSeatGiftIconElement4.LIZIZ) == null) {
            return;
        }
        linkMicQuickInteractView.LIZIZ(score, playerUid);
    }

    @Override // X.InterfaceC663840Pu7
    /* renamed from: LJJIIZI, reason: merged with bridge method [inline-methods] */
    public void LIZIZ(int i, C664550PvG itemData) {
        int silenceStatus;
        String fanTicketDisplayStr;
        String idString;
        View view;
        C0CI6 c0ci6;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        IBaseUser user;
        C0CI6 c0ci62;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge2;
        C0CI6 c0ci63;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge3;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        this.e = itemData;
        MultiLinkMicSeatGiftIconElement multiLinkMicSeatGiftIconElement = this.f1981m;
        if (multiLinkMicSeatGiftIconElement != null) {
            multiLinkMicSeatGiftIconElement.LIZ = itemData;
            multiLinkMicSeatGiftIconElement.LIZLLL();
        }
        LJJ();
        AnchorPauseTipsView anchorPauseTipsView = this.j;
        if (anchorPauseTipsView != null) {
            UtilityKotlinExtentionsKt.LJIJI(anchorPauseTipsView);
        }
        LJJIJL();
        C664550PvG c664550PvG = this.e;
        if (c664550PvG != null && (c0ci63 = c664550PvG.LJIIJ) != null && (iLinkPlayerInfoBridge3 = c0ci63.LIZ) != null) {
            silenceStatus = iLinkPlayerInfoBridge3.getSilenceStatus();
        } else {
            silenceStatus = -1;
        }
        LJJIL(silenceStatus);
        C664550PvG c664550PvG2 = this.e;
        if (c664550PvG2 == null || (c0ci62 = c664550PvG2.LJIIJ) == null || (iLinkPlayerInfoBridge2 = c0ci62.LIZ) == null || (fanTicketDisplayStr = iLinkPlayerInfoBridge2.getFanTicketDisplayStr()) == null) {
            fanTicketDisplayStr = "0";
        }
        C664550PvG c664550PvG3 = this.e;
        if (c664550PvG3 == null || (c0ci6 = c664550PvG3.LJIIJ) == null || (iLinkPlayerInfoBridge = c0ci6.LIZ) == null || (user = iLinkPlayerInfoBridge.getUser()) == null || (idString = user.getIdString()) == null) {
            idString = "";
        }
        LJJI(fanTicketDisplayStr, idString);
        LJJIJLIJ();
        Object parent = LJIILLIIL().getParent();
        CharSequence text = null;
        if (parent instanceof View) {
            view = (View) parent;
        } else {
            view = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append(C1621630sBy.LJJIII(R.string.__res_0x7f11a63c));
        sb.append(' ');
        TextView textView = this.k;
        if (textView != null) {
            text = textView.getText();
        }
        sb.append((Object) text);
        LiveAccessibilityHelper.LIZIZ(view, StringBuilderCache.release(sb), true);
    }

    @Override // X.InterfaceC662920Psd
    public void LJIIJ(int i, C0CAT action, Object obj) {
        int silenceStatus;
        C0CI6 c0ci6;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        Intrinsics.checkNotNullParameter(action, "action");
        if (Intrinsics.areEqual(action, new C0CAT() { // from class: X.0Pw3
        })) {
            C664550PvG c664550PvG = this.e;
            if (c664550PvG != null && (c0ci6 = c664550PvG.LJIIJ) != null && (iLinkPlayerInfoBridge = c0ci6.LIZ) != null) {
                silenceStatus = iLinkPlayerInfoBridge.getSilenceStatus();
            } else {
                silenceStatus = -1;
            }
            LJJIL(silenceStatus);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:213:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x03b8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:454:0x001a A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean] */
    @Override // X.InterfaceC663840Pu7
    /* renamed from: LJJIJ, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJIIIZ(X.C664550PvG r18, int r19, android.os.Bundle r20) {
        /*
            Method dump skipped, instructions count: 1486
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C664680PvT.LJIIIZ(X.0PvG, int, android.os.Bundle):void");
    }
}
