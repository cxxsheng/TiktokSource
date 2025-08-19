package com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.layer;

import X.AbstractC659210Pme;
import X.AbstractC663910PuE;
import X.C05F3;
import X.C0CI5;
import X.C0CI6;
import X.C0Q6W;
import X.C0Q6Y;
import X.C1621630sBy;
import X.C300350BjC;
import X.C309430Bxq;
import X.C313870CBy;
import X.C651270PZq;
import X.C658640Plj;
import X.C658700Plp;
import X.C659190Pmc;
import X.C659230Pmg;
import X.C659260Pmj;
import X.C664550PvG;
import X.C668970Q5s;
import X.InterfaceC314030CCo;
import X.InterfaceC659200Pmd;
import X.InterfaceC663270PtC;
import X.InterfaceC663280PtD;
import X.InterfaceC663300PtF;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.api.IUserAttr;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.ViewOutlineProviderUtils;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.AvatarType;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.multianchor.model.MicDress;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridgeKt;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.liveinteract.plantform.model.MicPosTagInfo;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomBaseDynamicEmoji;
import com.bytedance.android.live.liveinteract.videotalk.emoji.widget.DynamicEmojiCoreInfo;
import com.bytedance.android.live.liveinteract.view.SeatPosTagLabelTextView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.liveinteract.multianchor.model.IMicDress;
import com.bytedance.android.liveinteract.multianchor.model.IVoiceWave;
import com.bytedance.android.liveinteract.multianchor.model.IVoiceWaveKt;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.bl.MessageConstructHelperKt;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.common.AnchorPauseTipsView;
import com.bytedance.android.livesdk.config.KtvAudioVolumeAnimConfig;
import com.bytedance.android.livesdk.interact.VolumeAnimUtils;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.ktvapi.KtvRoomUserLabel;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.message.model.ILinkMicDynamicEmojiMessage;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveThemeKt;
import com.bytedance.android.livesdkapi.depend.model.live.audio.VoiceLiveTheme;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import java.util.Arrays;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes8.dex */
public final class KtvRoomGuestMicSeatBasicLayer extends AbstractC663910PuE<C664550PvG> implements InterfaceC663300PtF, InterfaceC663280PtD, InterfaceC663270PtC {
    public final C659230Pmg e;
    public ImageView f;
    public AnchorPauseTipsView g;
    public View h;
    public HSImageView i;
    public LinkPlayerInfo j;
    public C664550PvG k;
    public VolumeAnimUtils l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6733m;
    public FrameLayout n;
    public TextView o;
    public ImageView p;
    public SeatPosTagLabelTextView q;
    public final String r;
    public final KtvAudioVolumeAnimConfig s;

    /* renamed from: t, reason: collision with root package name */
    public KtvRoomUserLabel f6734t;
    public boolean u;

    @Override // X.InterfaceC663300PtF
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC663300PtF
    public final boolean LJFF() {
        return true;
    }

    @Override // X.InterfaceC663280PtD
    public final void LJII() {
    }

    @Override // X.InterfaceC663280PtD
    public final void LJIIIIZZ() {
    }

    @Override // X.AbstractC663290PtE
    public final int LJIILIIL() {
        return R.layout.__res_0x7f0d3cd8;
    }

    @Override // X.AbstractC663910PuE
    public final IVoiceLiveTheme LJIJI() {
        C664550PvG c664550PvG = this.k;
        if (c664550PvG != null) {
            return c664550PvG.LIZJ;
        }
        return null;
    }

    public final void LJJIIJ() {
        LinkPlayerInfo linkPlayerInfo = this.j;
        if (linkPlayerInfo != null && linkPlayerInfo.hasSpecialRadioEffect()) {
            LJJ();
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

    public final boolean LJJI() {
        MicPosTagInfo micPosTagInfo;
        String positionTagName;
        MicPosTagInfo micPosTagInfo2;
        LinkPlayerInfo linkPlayerInfo = this.j;
        if (linkPlayerInfo != null && (micPosTagInfo = linkPlayerInfo.micPosTagInfo) != null && micPosTagInfo.getTagTypeId() > 0) {
            LinkPlayerInfo linkPlayerInfo2 = this.j;
            if (linkPlayerInfo2 != null && (micPosTagInfo2 = linkPlayerInfo2.micPosTagInfo) != null) {
                positionTagName = micPosTagInfo2.getPositionTagName();
            } else {
                positionTagName = null;
            }
            if (!TextUtils.isEmpty(positionTagName)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJJII() {
        InterfaceC314030CCo interfaceC314030CCoLIZ;
        InterfaceC659200Pmd linkMicSeatCallback;
        C664550PvG c664550PvG = this.k;
        if (c664550PvG != null) {
            getClass();
            if (InterfaceC314030CCo.LJIIIZ != null && (interfaceC314030CCoLIZ = C313870CBy.LIZ()) != null && (linkMicSeatCallback = interfaceC314030CCoLIZ.getLinkMicSeatCallback()) != null) {
                linkMicSeatCallback.d2(c664550PvG.LJIIJ.LIZ);
            }
        }
    }

    public final void LJJIIJZLJL() {
        IImageModel iImageModelLJIIIZ;
        IBaseUser user;
        int iLIZJ = C1621630sBy.LIZJ(36.0f);
        int iLIZJ2 = C1621630sBy.LIZJ(36.0f);
        ImageView imageView = this.f;
        LinkPlayerInfo linkPlayerInfo = this.j;
        if (linkPlayerInfo != null && (user = linkPlayerInfo.getUser()) != null) {
            iImageModelLJIIIZ = C309430Bxq.LJIIIZ(AvatarType.AVATAR_THUMB.getValue(), user);
        } else {
            iImageModelLJIIIZ = null;
        }
        LiveImageUtils.LJIL(imageView, iImageModelLJIIIZ, iLIZJ, iLIZJ2);
    }

    public final void LJJIJ() {
        C0CI6 c0ci6;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        C664550PvG c664550PvG = this.k;
        if (c664550PvG != null && (c0ci6 = c664550PvG.LJIIJ) != null && (iLinkPlayerInfoBridge = c0ci6.LIZ) != null) {
            ILinkPlayerInfoBridgeKt.hasSpecialRadioEffect(iLinkPlayerInfoBridge);
            C664550PvG c664550PvG2 = this.k;
            Intrinsics.checkNotNull(c664550PvG2);
            boolean zLIZ = C0CI5.LIZ(c664550PvG2.LJIIJ);
            if (!ILinkPlayerInfoBridgeKt.isTalking(iLinkPlayerInfoBridge) && !zLIZ && ILinkPlayerInfoBridgeKt.hasSpecialRadioEffect(iLinkPlayerInfoBridge)) {
                HSImageView hSImageView = this.i;
                if (hSImageView != null) {
                    hSImageView.setController(null);
                }
                LJJ();
                return;
            }
            if (ILinkPlayerInfoBridgeKt.isTalking(iLinkPlayerInfoBridge) || zLIZ || ILinkPlayerInfoBridgeKt.hasSpecialRadioEffect(iLinkPlayerInfoBridge)) {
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
    public final C659260Pmj LJI() {
        int width;
        int height;
        boolean z;
        IBaseUser user;
        IBaseUser user2;
        ImageView imageView = this.f;
        if (imageView != null) {
            width = imageView.getWidth();
        } else {
            width = 0;
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            height = imageView2.getHeight();
        } else {
            height = 0;
        }
        if (width > 0 && height > 0) {
            z = false;
        } else {
            z = true;
        }
        String idString = null;
        if (z) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(LJIILLIIL(), new int[2]);
            float width2 = r2[0] + (LJIILLIIL().getWidth() / 2.0f);
            float height2 = r2[1] + (LJIILLIIL().getHeight() / 2.0f);
            ImageView imageView3 = this.f;
            LinkPlayerInfo linkPlayerInfo = this.j;
            if (linkPlayerInfo != null && (user2 = linkPlayerInfo.getUser()) != null) {
                idString = user2.getIdString();
            }
            return new C659260Pmj(imageView3, null, idString, true, width2, height2, null, false, null, null, null, 1984);
        }
        ImageView imageView4 = this.f;
        LinkPlayerInfo linkPlayerInfo2 = this.j;
        if (linkPlayerInfo2 != null && (user = linkPlayerInfo2.getUser()) != null) {
            idString = user.getIdString();
        }
        return new C659260Pmj(imageView4, null, idString, false, 0.0f, 0.0f, null, false, null, null, null, 2040);
    }

    public final void LJJ() {
        LinkPlayerInfo linkPlayerInfo;
        MicDress micDress;
        MicDress.VoiceWave voiceWave;
        IImageModel iImageModel;
        List<String> urls;
        String str;
        AnimatedDrawable2 animatedDrawable2;
        DraweeController controller;
        DraweeController controller2;
        LinkPlayerInfo linkPlayerInfo2 = this.j;
        if (linkPlayerInfo2 != null && linkPlayerInfo2.hasSpecialRadioEffect()) {
            HSImageView hSImageView = this.i;
            Animatable animatable = null;
            if ((hSImageView == null || (controller2 = hSImageView.getController()) == null || controller2.getAnimatable() == null) && (linkPlayerInfo = this.j) != null && (micDress = linkPlayerInfo.micDress) != null && (voiceWave = micDress.voiceWave) != null && (iImageModel = voiceWave.mediumImg) != null && (urls = iImageModel.getUrls()) != null && (str = (String) CollectionsKt___CollectionsKt.getOrNull(urls, 0)) != null) {
                BaseControllerListener<ImageInfo> baseControllerListener = new BaseControllerListener<ImageInfo>() { // from class: X.0Pma
                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onFinalImageSet(String str2, Object obj, Animatable animatable2) {
                        AnimatedDrawable2 animatedDrawable22;
                        if ((animatable2 instanceof AnimatedDrawable2) && (animatedDrawable22 = (AnimatedDrawable2) animatable2) != null) {
                            animatedDrawable22.stop();
                            animatedDrawable22.jumpToFrame(1);
                        }
                    }
                };
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(Uri.parse(str));
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(baseControllerListener);
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(false);
                AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
                Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
                HSImageView hSImageView2 = this.i;
                if (hSImageView2 != null) {
                    hSImageView2.setController(abstractDraweeControllerBuild);
                }
                HSImageView hSImageView3 = this.i;
                if (hSImageView3 != null) {
                    hSImageView3.setVisibility(0);
                }
            }
            HSImageView hSImageView4 = this.i;
            if (hSImageView4 != null && (controller = hSImageView4.getController()) != null) {
                animatable = controller.getAnimatable();
            }
            if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable) != null) {
                HSImageView hSImageView5 = this.i;
                if (hSImageView5 != null) {
                    hSImageView5.setVisibility(0);
                }
                animatedDrawable2.stop();
                animatedDrawable2.jumpToFrame(1);
            }
        }
    }

    public final void LJJIIZI() {
        boolean z;
        MicPosTagInfo micPosTagInfo;
        Unit unit;
        String positionTagName;
        LinkPlayerInfo linkPlayerInfo;
        if (this.f6734t != KtvRoomUserLabel.SINGER && (!this.u || ((linkPlayerInfo = this.j) != null && linkPlayerInfo.silenceStatus == 0))) {
            LinkPlayerInfo linkPlayerInfo2 = this.j;
            if (linkPlayerInfo2 != null && linkPlayerInfo2.isKtvHost()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (((Boolean) C668970Q5s.LLLLILI.getValue(null, C668970Q5s.LIZ[185])).booleanValue()) {
                    SeatPosTagLabelTextView seatPosTagLabelTextView = this.q;
                    if (seatPosTagLabelTextView != null) {
                        UtilityKotlinExtentionsKt.LJIL(seatPosTagLabelTextView);
                    }
                } else {
                    SeatPosTagLabelTextView seatPosTagLabelTextView2 = this.q;
                    if (seatPosTagLabelTextView2 != null) {
                        SeatPosTagLabelTextView.LJIJJ(seatPosTagLabelTextView2, 0, this.j);
                    }
                }
                SeatPosTagLabelTextView seatPosTagLabelTextView3 = this.q;
                if (seatPosTagLabelTextView3 != null) {
                    seatPosTagLabelTextView3.setTextColor(-1);
                }
                SeatPosTagLabelTextView seatPosTagLabelTextView4 = this.q;
                if (seatPosTagLabelTextView4 != null) {
                    seatPosTagLabelTextView4.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119b5d));
                }
                SeatPosTagLabelTextView seatPosTagLabelTextView5 = this.q;
                if (seatPosTagLabelTextView5 != null) {
                    seatPosTagLabelTextView5.setBackgroundResource(R.drawable.__res_0x7f086e26);
                    return;
                }
                return;
            }
            LinkPlayerInfo linkPlayerInfo3 = this.j;
            if (linkPlayerInfo3 != null && (micPosTagInfo = linkPlayerInfo3.micPosTagInfo) != null) {
                if (micPosTagInfo.getTagType() > 0 && (positionTagName = micPosTagInfo.getPositionTagName()) != null && positionTagName.length() > 0) {
                    SeatPosTagLabelTextView seatPosTagLabelTextView6 = this.q;
                    if (seatPosTagLabelTextView6 == null || seatPosTagLabelTextView6.getVisibility() != 0) {
                        C300350BjC.LIZLLL(micPosTagInfo);
                    }
                    SeatPosTagLabelTextView seatPosTagLabelTextView7 = this.q;
                    if (seatPosTagLabelTextView7 != null) {
                        SeatPosTagLabelTextView.LJIJJ(seatPosTagLabelTextView7, 0, this.j);
                    }
                    C300350BjC.LIZIZ(this.q, micPosTagInfo, this.j, false, null);
                    unit = Unit.INSTANCE;
                } else {
                    SeatPosTagLabelTextView seatPosTagLabelTextView8 = this.q;
                    if (seatPosTagLabelTextView8 != null) {
                        SeatPosTagLabelTextView.LJIJJ(seatPosTagLabelTextView8, 8, this.j);
                        unit = Unit.INSTANCE;
                    }
                }
                if (unit != null) {
                    return;
                }
            }
            SeatPosTagLabelTextView seatPosTagLabelTextView9 = this.q;
            if (seatPosTagLabelTextView9 != null) {
                SeatPosTagLabelTextView.LJIJJ(seatPosTagLabelTextView9, 8, this.j);
                return;
            }
            return;
        }
        SeatPosTagLabelTextView seatPosTagLabelTextView10 = this.q;
        if (seatPosTagLabelTextView10 != null) {
            SeatPosTagLabelTextView.LJIJJ(seatPosTagLabelTextView10, 8, this.j);
        }
    }

    public final void LJJIII() {
        KtvRoomUserLabel userKtvRoomLabel;
        FrameLayout frameLayout;
        IBaseUser user;
        IBaseUser user2;
        String idString;
        LinkPlayerInfo linkPlayerInfo = this.j;
        String idString2 = null;
        if (linkPlayerInfo != null && (user2 = linkPlayerInfo.getUser()) != null && (idString = user2.getIdString()) != null) {
            userKtvRoomLabel = ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).getUserKtvRoomLabel(idString);
        } else {
            userKtvRoomLabel = KtvRoomUserLabel.UNKNOWN;
        }
        this.f6734t = userKtvRoomLabel;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("seat uid ");
        LinkPlayerInfo linkPlayerInfo2 = this.j;
        if (linkPlayerInfo2 != null && (user = linkPlayerInfo2.getUser()) != null) {
            idString2 = user.getIdString();
        }
        sb.append(idString2);
        sb.append(" label = ");
        sb.append(userKtvRoomLabel);
        ALogger.i("KtvRoomGuestMicSeatBasicLayer", StringBuilderCache.release(sb));
        int i = C651270PZq.LIZ[userKtvRoomLabel.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    LinkPlayerInfo linkPlayerInfo3 = this.j;
                    if (linkPlayerInfo3 != null && !linkPlayerInfo3.isBackground && (frameLayout = this.n) != null) {
                        UtilityKotlinExtentionsKt.LJIJI(frameLayout);
                    }
                    LJJIIZI();
                    return;
                }
                if (LJJI()) {
                    FrameLayout frameLayout2 = this.n;
                    if (frameLayout2 != null) {
                        UtilityKotlinExtentionsKt.LJIJI(frameLayout2);
                    }
                    LJJIIZI();
                    return;
                }
                FrameLayout frameLayout3 = this.n;
                if (frameLayout3 != null) {
                    UtilityKotlinExtentionsKt.LJIL(frameLayout3);
                }
                ImageView imageView = this.p;
                if (imageView != null) {
                    UtilityKotlinExtentionsKt.LJIJI(imageView);
                }
                TextView textView = this.o;
                if (textView != null) {
                    UtilityKotlinExtentionsKt.LJIL(textView);
                }
                SeatPosTagLabelTextView seatPosTagLabelTextView = this.q;
                if (seatPosTagLabelTextView != null) {
                    SeatPosTagLabelTextView.LJIJJ(seatPosTagLabelTextView, 8, this.j);
                }
                TextView textView2 = this.o;
                if (textView2 == null) {
                    return;
                }
                textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a2cd));
                return;
            }
            if (LJJI()) {
                FrameLayout frameLayout4 = this.n;
                if (frameLayout4 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(frameLayout4);
                }
                LJJIIZI();
                return;
            }
            FrameLayout frameLayout5 = this.n;
            if (frameLayout5 != null) {
                UtilityKotlinExtentionsKt.LJIL(frameLayout5);
            }
            ImageView imageView2 = this.p;
            if (imageView2 != null) {
                UtilityKotlinExtentionsKt.LJIL(imageView2);
            }
            TextView textView3 = this.o;
            if (textView3 != null) {
                UtilityKotlinExtentionsKt.LJIJI(textView3);
            }
            SeatPosTagLabelTextView seatPosTagLabelTextView2 = this.q;
            if (seatPosTagLabelTextView2 == null) {
                return;
            }
            SeatPosTagLabelTextView.LJIJJ(seatPosTagLabelTextView2, 8, this.j);
            return;
        }
        FrameLayout frameLayout6 = this.n;
        if (frameLayout6 != null) {
            UtilityKotlinExtentionsKt.LJIL(frameLayout6);
        }
        ImageView imageView3 = this.p;
        if (imageView3 != null) {
            UtilityKotlinExtentionsKt.LJIJI(imageView3);
        }
        SeatPosTagLabelTextView seatPosTagLabelTextView3 = this.q;
        if (seatPosTagLabelTextView3 != null) {
            SeatPosTagLabelTextView.LJIJJ(seatPosTagLabelTextView3, 8, this.j);
        }
        TextView textView4 = this.o;
        if (textView4 != null) {
            textView4.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a2ce));
        }
        TextView textView5 = this.o;
        if (textView5 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIL(textView5);
    }

    @Override // X.InterfaceC663270PtC
    public void onEmojiAnimEvent(AbstractC659210Pme event) {
        DynamicEmojiCoreInfo dynamicEmojiCoreInfo;
        TalkRoomBaseDynamicEmoji talkRoomBaseDynamicEmoji;
        InterfaceC314030CCo interfaceC314030CCoLIZ;
        InterfaceC659200Pmd linkMicSeatCallback;
        Intrinsics.checkNotNullParameter(event, "event");
        if ((event instanceof C659190Pmc) && (dynamicEmojiCoreInfo = ((C659190Pmc) event).LIZ) != null && (talkRoomBaseDynamicEmoji = dynamicEmojiCoreInfo.LIZIZ) != null && talkRoomBaseDynamicEmoji.isRandomEmoji) {
            C659230Pmg c659230Pmg = this.e;
            ILinkMicDynamicEmojiMessage emojiMessage = MessageConstructHelperKt.INSTANCE.getLinkMicDynamicEmojiMessage(dynamicEmojiCoreInfo);
            c659230Pmg.getClass();
            Intrinsics.checkNotNullParameter(emojiMessage, "emojiMessage");
            if (InterfaceC314030CCo.LJIIIZ != null && (interfaceC314030CCoLIZ = C313870CBy.LIZ()) != null && (linkMicSeatCallback = interfaceC314030CCoLIZ.getLinkMicSeatCallback()) != null) {
                linkMicSeatCallback.LJJLIIIJLLLLLLLZ(emojiMessage);
            }
        }
    }

    public final void LJJIIZ(boolean z) {
        this.u = z;
        if (z) {
            LinkPlayerInfo linkPlayerInfo = this.j;
            if (linkPlayerInfo != null && linkPlayerInfo.silenceStatus == 0) {
                return;
            }
            AnchorPauseTipsView anchorPauseTipsView = this.g;
            if (anchorPauseTipsView != null) {
                UtilityKotlinExtentionsKt.LJIL(anchorPauseTipsView);
            }
            FrameLayout frameLayout = this.n;
            if (frameLayout != null) {
                UtilityKotlinExtentionsKt.LJIL(frameLayout);
            }
            TextView textView = this.o;
            if (textView != null) {
                UtilityKotlinExtentionsKt.LJIL(textView);
            }
            TextView textView2 = this.o;
            if (textView2 != null) {
                textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119f4c));
            }
            ImageView imageView = this.p;
            if (imageView != null) {
                UtilityKotlinExtentionsKt.LJIJI(imageView);
            }
            SeatPosTagLabelTextView seatPosTagLabelTextView = this.q;
            if (seatPosTagLabelTextView == null) {
                return;
            }
            SeatPosTagLabelTextView.LJIJJ(seatPosTagLabelTextView, 8, this.j);
            return;
        }
        AnchorPauseTipsView anchorPauseTipsView2 = this.g;
        if (anchorPauseTipsView2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(anchorPauseTipsView2);
        }
        LJJIII();
        LJJIIZI();
    }

    @Override // X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public final void LIZ(Context context) {
        String str;
        String idString;
        MicDress micDress;
        MicDress.VoiceWave voiceWave;
        String str2;
        IBaseUser user;
        MicDress micDress2;
        MicDress.VoiceWave voiceWave2;
        Intrinsics.checkNotNullParameter(context, "context");
        super.LIZ(context);
        this.f = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0_v_res_0x7f0ab16b);
        this.g = (AnchorPauseTipsView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0_m_res_0x7f0ab1b2);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0___res_0x7f0ab17b);
        this.i = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._1gp_res_0x7f0ab2cd);
        if (LJIIL() == 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJIILLIIL(), new ACListenerS40S0100000_2(this, 797));
            ImageView imageView = this.f;
            if (imageView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, C05F3.LIZ(500L, new ALambdaS886S0100000_2(this, 143)));
            }
        }
        AnchorPauseTipsView anchorPauseTipsView = this.g;
        if (anchorPauseTipsView != null) {
            anchorPauseTipsView.E1();
            anchorPauseTipsView.H1(6.0f, R.drawable.__res_0x7f086ce8, true);
            ViewOutlineProviderUtils.roundCorner(anchorPauseTipsView, anchorPauseTipsView.getLayoutParams().width / 2);
        }
        LinkPlayerInfo linkPlayerInfo = this.j;
        if (linkPlayerInfo != null && linkPlayerInfo.hasSpecialRadioEffect()) {
            LinkPlayerInfo linkPlayerInfo2 = this.j;
            if (linkPlayerInfo2 == null || (micDress2 = linkPlayerInfo2.micDress) == null || (voiceWave2 = micDress2.voiceWave) == null || (str = voiceWave2.dressId) == null) {
                str = "0";
            }
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str);
            if (longOrNull != null) {
                longOrNull.longValue();
            }
            LinkPlayerInfo linkPlayerInfo3 = this.j;
            String str3 = "";
            if (linkPlayerInfo3 == null || (user = linkPlayerInfo3.getUser()) == null || (idString = user.getIdString()) == null) {
                idString = "";
            }
            LinkPlayerInfo linkPlayerInfo4 = this.j;
            if (linkPlayerInfo4 != null && (micDress = linkPlayerInfo4.micDress) != null && (voiceWave = micDress.voiceWave) != null && (str2 = voiceWave.dressId) != null) {
                str3 = str2;
            }
            C658640Plj.LIZ(idString, str3);
        }
        this.l = new VolumeAnimUtils(this.i);
        this.n = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id.n2__res_0x7f0a5e11);
        this.o = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id.n3b);
        this.p = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id.n2_);
        this.q = (SeatPosTagLabelTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id.n3a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KtvRoomGuestMicSeatBasicLayer(MicSeatScene scene, C659230Pmg guestItemClickListener) {
        super(scene, null);
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(guestItemClickListener, "guestItemClickListener");
        this.e = guestItemClickListener;
        this.r = C0Q6Y.LIZ().getKtvTalkEffectUrl();
        this.s = C0Q6W.LJJLIIIJ();
    }

    @Override // X.InterfaceC663840Pu7
    /* renamed from: LJJIFFI, reason: merged with bridge method [inline-methods] */
    public final void LIZIZ(int i, C664550PvG itemData) {
        LinkPlayerInfo linkPlayerInfo;
        boolean z;
        String idString;
        MicDress micDress;
        MicDress.VoiceWave voiceWave;
        String str;
        IBaseUser user;
        String str2;
        String str3;
        String str4;
        String nickName;
        IUserAttr userAttr;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        this.k = itemData;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = itemData.LJIIJ.LIZ;
        if (iLinkPlayerInfoBridge instanceof LinkPlayerInfo) {
            linkPlayerInfo = (LinkPlayerInfo) iLinkPlayerInfoBridge;
        } else {
            linkPlayerInfo = null;
        }
        this.j = linkPlayerInfo;
        String str5 = "";
        if (linkPlayerInfo != null) {
            ImageView imageView = this.f;
            IBaseUser user2 = linkPlayerInfo.getUser();
            if (user2 == null || (userAttr = user2.getUserAttr()) == null || !userAttr.isAdmin()) {
                str2 = "";
            } else {
                str2 = "管理 ";
            }
            if (!linkPlayerInfo.isHost()) {
                str3 = "";
            } else {
                str3 = "主持 ";
            }
            if (linkPlayerInfo.getSilenceStatus() == 0) {
                str4 = "";
            } else {
                str4 = "麦克风关闭 ";
            }
            IBaseUser user3 = linkPlayerInfo.getUser();
            if (user3 == null || (nickName = user3.getNickName()) == null) {
                nickName = "";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append(str3);
            sb.append(str4);
            sb.append(nickName);
            LiveAccessibilityHelper.LIZIZ(imageView, StringBuilderCache.release(sb), true);
        }
        LJJIIJZLJL();
        LinkPlayerInfo linkPlayerInfo2 = this.j;
        Intrinsics.checkNotNull(linkPlayerInfo2);
        if (linkPlayerInfo2.silenceStatus != 0) {
            View view = this.h;
            if (view != null) {
                view.setVisibility(0);
            }
            LJJIIJ();
        } else {
            View view2 = this.h;
            if (view2 != null) {
                view2.setVisibility(8);
            }
        }
        LJJIJ();
        LinkPlayerInfo linkPlayerInfo3 = this.j;
        if (linkPlayerInfo3 != null && linkPlayerInfo3.hasSpecialRadioEffect() && !this.f6733m) {
            LinkPlayerInfo linkPlayerInfo4 = this.j;
            if (linkPlayerInfo4 == null || (user = linkPlayerInfo4.getUser()) == null || (idString = user.getIdString()) == null) {
                idString = "";
            }
            LinkPlayerInfo linkPlayerInfo5 = this.j;
            if (linkPlayerInfo5 != null && (micDress = linkPlayerInfo5.micDress) != null && (voiceWave = micDress.voiceWave) != null && (str = voiceWave.dressId) != null) {
                str5 = str;
            }
            C658640Plj.LIZ(idString, str5);
            this.f6733m = true;
        }
        LJJIIZI();
        LJJIII();
        LinkPlayerInfo linkPlayerInfo6 = this.j;
        if (linkPlayerInfo6 != null && linkPlayerInfo6.isBackground) {
            z = true;
        } else {
            z = false;
        }
        LJJIIZ(z);
        ViewGroup viewGroupLJIILLIIL = LJIILLIIL();
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119e4e);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        String str6 = String.format(strLJJIII, Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
        Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
        LiveAccessibilityHelper.LIZ(viewGroupLJIILLIIL, str6);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Type inference failed for: r6v0, types: [boolean] */
    @Override // X.InterfaceC663840Pu7
    public final void LJIIIZ(C664550PvG c664550PvG, int i, Bundle payload) {
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        C0CI6 c0ci6;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge2;
        int gender;
        IBaseUser user;
        IImageModel animByState;
        MicDress micDress;
        MicDress.VoiceWave voiceWave;
        DraweeController controller;
        C0CI6 c0ci62;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge3;
        IImageModel animByState2;
        C0CI6 c0ci63;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge4;
        IMicDress micDress2;
        IVoiceWave voiceWave2;
        C0CI6 c0ci64;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge5;
        C664550PvG itemData = c664550PvG;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.k = itemData;
        C0CI6 c0ci65 = itemData.LJIIJ;
        if (c0ci65 != null) {
            iLinkPlayerInfoBridge = c0ci65.LIZ;
        } else {
            iLinkPlayerInfoBridge = null;
        }
        this.j = (LinkPlayerInfo) iLinkPlayerInfoBridge;
        for (String str : payload.keySet()) {
            if (str != null) {
                boolean z = false;
                boolean z2 = true;
                switch (str.hashCode()) {
                    case -1919610850:
                        if (str.equals("payload_key_avatar_update")) {
                            LJJIIJZLJL();
                            break;
                        } else {
                            break;
                        }
                    case -1010189482:
                        if (str.equals("payload_key_background_status_update")) {
                            LinkPlayerInfo linkPlayerInfo = this.j;
                            if (linkPlayerInfo != null && linkPlayerInfo.isBackground) {
                                z = true;
                            }
                            LJJIIZ(z);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case -703589172:
                        if (str.equals("payload_key_user_position")) {
                            LIZIZ(i, itemData);
                            break;
                        } else {
                            break;
                        }
                    case -643953561:
                        if (str.equals("payload_key_mic_talk_state")) {
                            ?? LIZ = C0CI5.LIZ(itemData.LJIIJ);
                            if (itemData.LJIIJ.LIZ.getSilenceStatus() != 0) {
                                LJJIIJ();
                                break;
                            } else if (LIZ > 0) {
                                HSImageView hSImageView = this.i;
                                if (hSImageView != null) {
                                    hSImageView.setVisibility(0);
                                }
                                C664550PvG c664550PvG2 = this.k;
                                if (c664550PvG2 != null && (c0ci62 = c664550PvG2.LJIIJ) != null && (iLinkPlayerInfoBridge3 = c0ci62.LIZ) != null && ILinkPlayerInfoBridgeKt.hasSpecialRadioEffect(iLinkPlayerInfoBridge3)) {
                                    C664550PvG c664550PvG3 = this.k;
                                    if (c664550PvG3 != null && (c0ci63 = c664550PvG3.LJIIJ) != null && (iLinkPlayerInfoBridge4 = c0ci63.LIZ) != null && (micDress2 = iLinkPlayerInfoBridge4.getMicDress()) != null && (voiceWave2 = micDress2.getVoiceWave()) != null) {
                                        animByState2 = IVoiceWaveKt.getAnimByState(voiceWave2, LIZ == true ? 1 : 0);
                                    } else {
                                        animByState2 = null;
                                    }
                                    VolumeAnimUtils volumeAnimUtils = this.l;
                                    if (volumeAnimUtils != null) {
                                        volumeAnimUtils.invalidateStateWithEffect(animByState2);
                                    }
                                    HSImageView hSImageView2 = this.i;
                                    if (hSImageView2 != null) {
                                        hSImageView2.setVisibility(0);
                                        break;
                                    } else {
                                        break;
                                    }
                                } else if (LJIJI() != null) {
                                    String str2 = this.r;
                                    FlexModel flexOriginInstance = ModelXCastToKt.getFlexOriginInstance(LJIJI());
                                    Intrinsics.checkNotNull(flexOriginInstance, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.live.audio.VoiceLiveTheme");
                                    VoiceLiveTheme voiceLiveTheme = (VoiceLiveTheme) flexOriginInstance;
                                    LinkPlayerInfo linkPlayerInfo2 = this.j;
                                    if (linkPlayerInfo2 != null && linkPlayerInfo2.hasSpecialRadioEffect()) {
                                        VolumeAnimUtils volumeAnimUtils2 = this.l;
                                        if (volumeAnimUtils2 != null) {
                                            LinkPlayerInfo linkPlayerInfo3 = this.j;
                                            if (linkPlayerInfo3 != null && (micDress = linkPlayerInfo3.micDress) != null && (voiceWave = micDress.voiceWave) != null) {
                                                animByState = voiceWave.getAnimByState(LIZ == true ? 1 : 0);
                                            } else {
                                                animByState = null;
                                            }
                                            volumeAnimUtils2.invalidateStateWithEffect(animByState);
                                        }
                                    } else {
                                        LinkPlayerInfo linkPlayerInfo4 = this.j;
                                        if (linkPlayerInfo4 != null && (user = linkPlayerInfo4.getUser()) != null) {
                                            gender = user.getGender();
                                        } else {
                                            gender = 0;
                                        }
                                        if (!voiceLiveTheme.isVoiceAnimInvalid()) {
                                            z2 = false;
                                        }
                                        if (z2) {
                                            IImageModel volumeAnim = voiceLiveTheme.getVolumeAnim(3, LIZ == true ? 1 : 0, gender, C658700Plp.LIZ());
                                            VolumeAnimUtils volumeAnimUtils3 = this.l;
                                            if (volumeAnimUtils3 != null) {
                                                volumeAnimUtils3.invalidateState(volumeAnim);
                                            }
                                        } else {
                                            String strLIZ = this.s.LIZ(gender, LIZ == true ? 1 : 0, 3);
                                            if (strLIZ != null) {
                                                str2 = strLIZ;
                                            }
                                            VolumeAnimUtils volumeAnimUtils4 = this.l;
                                            if (volumeAnimUtils4 != null) {
                                                volumeAnimUtils4.invalidateState(str2);
                                            }
                                        }
                                    }
                                    HSImageView hSImageView3 = this.i;
                                    if (hSImageView3 != null) {
                                        hSImageView3.setVisibility(0);
                                        break;
                                    } else {
                                        break;
                                    }
                                } else {
                                    String strLJIJJ = C0Q6W.LJIJJ();
                                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(Uri.parse(strLJIJJ));
                                    HSImageView hSImageView4 = this.i;
                                    if (hSImageView4 != null) {
                                        controller = hSImageView4.getController();
                                    } else {
                                        controller = null;
                                    }
                                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(controller);
                                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                                    AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
                                    Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
                                    HSImageView hSImageView5 = this.i;
                                    if (hSImageView5 != null) {
                                        hSImageView5.setController(abstractDraweeControllerBuild);
                                    }
                                    HSImageView hSImageView6 = this.i;
                                    if (hSImageView6 != null) {
                                        hSImageView6.setVisibility(0);
                                        break;
                                    } else {
                                        break;
                                    }
                                }
                            } else {
                                IVoiceLiveTheme iVoiceLiveThemeLJIJI = LJIJI();
                                if (iVoiceLiveThemeLJIJI != null && IVoiceLiveThemeKt.isVoiceAnimInvalid(iVoiceLiveThemeLJIJI)) {
                                    VolumeAnimUtils volumeAnimUtils5 = this.l;
                                    if (volumeAnimUtils5 != null) {
                                        volumeAnimUtils5.stopWhenAnimEnd();
                                        break;
                                    } else {
                                        break;
                                    }
                                } else {
                                    C664550PvG c664550PvG4 = this.k;
                                    if (c664550PvG4 != null && (c0ci64 = c664550PvG4.LJIIJ) != null && (iLinkPlayerInfoBridge5 = c0ci64.LIZ) != null && ILinkPlayerInfoBridgeKt.hasSpecialRadioEffect(iLinkPlayerInfoBridge5)) {
                                        VolumeAnimUtils volumeAnimUtils6 = this.l;
                                        if (volumeAnimUtils6 != null) {
                                            volumeAnimUtils6.stopWhenAnimEnd();
                                            break;
                                        } else {
                                            break;
                                        }
                                    } else {
                                        HSImageView hSImageView7 = this.i;
                                        if (hSImageView7 != null) {
                                            hSImageView7.setController(null);
                                        }
                                        HSImageView hSImageView8 = this.i;
                                        if (hSImageView8 != null) {
                                            hSImageView8.setVisibility(4);
                                            break;
                                        } else {
                                            break;
                                        }
                                    }
                                }
                            }
                        } else {
                            break;
                        }
                        break;
                    case 1640944494:
                        if (str.equals("payload_key_mic_dress")) {
                            LJJIJ();
                            break;
                        } else {
                            break;
                        }
                    case 2021952839:
                        if (str.equals("payload_key_silence_status_update")) {
                            LinkPlayerInfo linkPlayerInfo5 = this.j;
                            if (linkPlayerInfo5 != null && linkPlayerInfo5.silenceStatus == 0) {
                                View view = this.h;
                                if (view != null) {
                                    view.setVisibility(8);
                                }
                            } else {
                                View view2 = this.h;
                                if (view2 != null) {
                                    view2.setVisibility(0);
                                }
                                LJJIIJ();
                            }
                            C664550PvG c664550PvG5 = this.k;
                            if (c664550PvG5 != null && (c0ci6 = c664550PvG5.LJIIJ) != null && (iLinkPlayerInfoBridge2 = c0ci6.LIZ) != null && iLinkPlayerInfoBridge2.isBackground()) {
                                LinkPlayerInfo linkPlayerInfo6 = this.j;
                                if (linkPlayerInfo6 != null && linkPlayerInfo6.isBackground) {
                                    z = true;
                                }
                                LJJIIZ(z);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            break;
                        }
                        break;
                }
            }
        }
        LJJIII();
    }
}
