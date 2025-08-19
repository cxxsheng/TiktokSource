package X;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.AvatarType;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.dynamicelement.MultiLinkMicSeatGiftIconElement;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridgeKt;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomBaseDynamicEmoji;
import com.bytedance.android.live.liveinteract.videotalk.emoji.widget.DynamicEmojiCoreInfo;
import com.bytedance.android.live.liveinteract.videotalk.quickinteract.interactView.LinkMicQuickInteractView;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.SelfDisciplineContext;
import com.bytedance.android.liveinteract.multianchor.model.IMicDress;
import com.bytedance.android.liveinteract.multianchor.model.IVoiceWave;
import com.bytedance.android.livesdk.chatroom.bl.IMessageConstructHelper;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.common.AnchorPauseTipsView;
import com.bytedance.android.livesdk.interact.VolumeAnimUtils;
import com.bytedance.android.livesdk.link.model.bridge.Linkmic2DAvatar;
import com.bytedance.android.livesdk.message.model.ILinkMicDynamicEmojiMessage;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PvU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C664690PvU extends C664680PvT {
    public final LinkWindowLayoutConfig s;

    /* renamed from: t, reason: collision with root package name */
    public final String f1982t;
    public View u;
    public final HashSet<String> v;
    public C664710PvW w;
    public C665230PwM x;

    @Override // X.C664680PvT, X.InterfaceC663300PtF
    public boolean LJFF() {
        return true;
    }

    @Override // X.C664680PvT
    public View LJJIIJZLJL() {
        return null;
    }

    @Override // X.C664680PvT
    public Integer LJJIIZ() {
        return null;
    }

    @Override // X.C664680PvT
    public final C665230PwM LJJIIJ() {
        return this.x;
    }

    public final ILinkPlayerInfoBridge LJJJ() {
        C0CI6 c0ci6;
        C664550PvG c664550PvG = this.e;
        if (c664550PvG != null && (c0ci6 = c664550PvG.LJIIJ) != null) {
            return c0ci6.LIZ;
        }
        return null;
    }

    public void LJJJJ() {
        LJJJJIZL(0);
        TextView textView = this.k;
        if (textView != null) {
            textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119f4c));
        }
        MultiLinkMicSeatGiftIconElement multiLinkMicSeatGiftIconElement = this.f1981m;
        if (multiLinkMicSeatGiftIconElement != null) {
            multiLinkMicSeatGiftIconElement.LJ(8);
        }
    }

    @Override // X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public void onDetach() {
        String idString;
        IBaseUser user;
        super.onDetach();
        C665230PwM c665230PwM = this.x;
        if (c665230PwM != null) {
            ILinkPlayerInfoBridge iLinkPlayerInfoBridgeLJJJ = LJJJ();
            if (iLinkPlayerInfoBridgeLJJJ != null && (user = iLinkPlayerInfoBridgeLJJJ.getUser()) != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            c665230PwM.LIZIZ(idString);
        }
    }

    @Override // X.AbstractC663290PtE
    public int LJIILIIL() {
        int i = C663730Ptw.LIZIZ[LJIIZILJ().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return R.layout.__res_0x7f0d3de7;
                    }
                    return R.layout.__res_0x7f0d3ddf;
                }
                return R.layout.__res_0x7f0d3df0;
            }
            return R.layout.__res_0x7f0d3de9;
        }
        return R.layout.__res_0x7f0d3de8;
    }

    @Override // X.AbstractC663290PtE
    public String LJIILL() {
        int i = C663730Ptw.LIZIZ[LJIIZILJ().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return "MultiLinkAudioCommonGuestMicSeatBasicLayer";
                    }
                    return "MultiLinkAudioCommonEnlargeStageGuestMicSeatBasicLayer";
                }
                return "MultiLinkAudioCommonHamletAvatarGuestMicSeatBasicLayer";
            }
            return "MultiLinkAudioCommonCPositionGuestMicSeatBasicLayer";
        }
        return "MultiLinkAudioCommonLargeGuestMicSeatBasicLayer";
    }

    public final boolean LJJIZ() {
        Linkmic2DAvatar linkmic2DAvatar;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridgeLJJJ;
        Linkmic2DAvatar linkmic2DAvatar2;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridgeLJJJ2 = LJJJ();
        if (iLinkPlayerInfoBridgeLJJJ2 == null || (linkmic2DAvatar = iLinkPlayerInfoBridgeLJJJ2.getLinkmic2DAvatar()) == null || !Intrinsics.areEqual(linkmic2DAvatar.getEnableAvatar(), Boolean.TRUE) || (iLinkPlayerInfoBridgeLJJJ = LJJJ()) == null || (linkmic2DAvatar2 = iLinkPlayerInfoBridgeLJJJ.getLinkmic2DAvatar()) == null || linkmic2DAvatar2.getImage() == null) {
            return false;
        }
        return true;
    }

    @Override // X.C664680PvT
    public final void LJJIJIIJI() {
        C0CI6 c0ci6;
        InterfaceC664060PuT interfaceC664060PuTLJIILJJIL;
        C0CI6 c0ci62;
        InterfaceC664060PuT interfaceC664060PuTLJIILJJIL2;
        C315230CHe c315230CHe = C0C3A.LIZ;
        C664550PvG c664550PvG = this.e;
        C0CI6 c0ci63 = null;
        if (c664550PvG != null) {
            c0ci6 = c664550PvG.LJIIJ;
        } else {
            c0ci6 = null;
        }
        boolean z = true;
        if (C0C3A.LIZ(c0ci6, null)) {
            HSImageView hSImageView = this.f;
            if (hSImageView != null) {
                hSImageView.setVisibility(8);
            }
            ConstraintLayout constraintLayout = this.g;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(8);
            }
            C664550PvG c664550PvG2 = this.e;
            if (c664550PvG2 != null && (interfaceC664060PuTLJIILJJIL2 = LJIILJJIL()) != null) {
                interfaceC664060PuTLJIILJJIL2.t0(c664550PvG2, true);
            }
            LJJIJL();
        } else {
            HSImageView hSImageView2 = this.f;
            if (hSImageView2 != null) {
                hSImageView2.setVisibility(0);
            }
            ConstraintLayout constraintLayout2 = this.g;
            if (constraintLayout2 != null) {
                constraintLayout2.setVisibility(0);
            }
            C664550PvG c664550PvG3 = this.e;
            if (c664550PvG3 != null && (interfaceC664060PuTLJIILJJIL = LJIILJJIL()) != null) {
                interfaceC664060PuTLJIILJJIL.t0(c664550PvG3, false);
            }
        }
        C664550PvG c664550PvG4 = this.e;
        if (c664550PvG4 == null || (c0ci62 = c664550PvG4.LJIIJ) == null || !C0CI5.LIZIZ(c0ci62)) {
            z = false;
        }
        C665230PwM c665230PwM = this.x;
        if (c665230PwM != null) {
            C664550PvG c664550PvG5 = this.e;
            if (c664550PvG5 != null) {
                c0ci63 = c664550PvG5.LJIIJ;
            }
            c665230PwM.LIZLLL(z, c0ci63);
        }
    }

    @Override // X.C664680PvT
    public final void LJJIJL() {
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

    /* JADX WARN: Removed duplicated region for block: B:41:0x008f A[PHI: r15
      0x008f: PHI (r15v3 boolean) = (r15v1 boolean), (r15v0 boolean) binds: [B:37:0x0078, B:34:0x0073] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C664680PvT, X.InterfaceC663300PtF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public X.C659260Pmj LJI() {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C664690PvU.LJI():X.0Pmj");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0091  */
    @Override // X.C664680PvT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJJ() throws java.lang.NumberFormatException {
        /*
            r6 = this;
            r3 = 8
            r6.LJJJJIZL(r3)
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = r6.LJJJ()
            if (r0 == 0) goto Le1
            com.bytedance.android.live.base.model.user.IBaseUser r5 = r0.getUser()
        Lf:
            r2 = 1
            r4 = 0
            if (r5 == 0) goto L3e
            r6.LJJJI(r5)
            r6.LJIIZILJ()
            com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene r0 = com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene.AUDIO_LINK
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = r6.LJJJ()
            if (r0 == 0) goto L33
            boolean r0 = r0.isBackground()
            if (r0 != r2) goto L33
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = r6.LJJJ()
            if (r0 == 0) goto Lcb
            int r0 = r0.getSilenceStatus()
            if (r0 != 0) goto Lcb
        L33:
            android.widget.TextView r1 = r6.k
            if (r1 == 0) goto L3e
            java.lang.String r0 = r5.getRealNickName()
            r1.setText(r0)
        L3e:
            r6.LJJJIL(r5)
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = r6.LJJJ()
            if (r0 == 0) goto L4e
            int r0 = r0.getSilenceStatus()
            r6.LJJIL(r0)
        L4e:
            com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.dynamicelement.MultiLinkMicSeatGiftIconElement r1 = r6.f1981m
            if (r1 == 0) goto L62
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = r6.LJJJ()
            if (r0 == 0) goto Lc8
            boolean r0 = r0.isOpenSendGift()
            if (r0 != r2) goto Lc8
            r0 = 0
        L5f:
            r1.LJ(r0)
        L62:
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = r6.LJJJ()
            if (r0 == 0) goto L6e
            java.lang.String r1 = r0.getFanTicketDisplayStr()
            if (r1 != 0) goto L70
        L6e:
            java.lang.String r1 = "0"
        L70:
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = r6.LJJJ()
            if (r0 == 0) goto L82
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getUser()
            if (r0 == 0) goto L82
            java.lang.String r0 = r0.getIdString()
            if (r0 != 0) goto L84
        L82:
            java.lang.String r0 = ""
        L84:
            r6.LJJI(r1, r0)
            com.bytedance.android.livesdk.common.AnchorPauseTipsView r0 = r6.j
            if (r0 == 0) goto Lbc
            int r0 = r0.getVisibility()
            if (r0 != 0) goto Lbc
        L91:
            com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.dynamicelement.MultiLinkMicSeatGiftIconElement r0 = r6.f1981m
            if (r0 == 0) goto L98
            r0.LJ(r3)
        L98:
            com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene r1 = r6.LJIIZILJ()
            com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene r0 = com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene.AUDIO_LINK_HAMLET_AVATAR
            if (r1 != r0) goto Lb3
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = r6.LJJJ()
            if (r0 == 0) goto Lb4
            boolean r0 = r0.isEnlarged()
            if (r0 != r2) goto Lb4
            android.view.View r0 = r6.o
            if (r0 == 0) goto Lb3
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIL(r0)
        Lb3:
            return
        Lb4:
            android.view.View r0 = r6.o
            if (r0 == 0) goto Lb3
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIJI(r0)
            return
        Lbc:
            X.0Bu7 r0 = X.C307130Bu8.e
            r0.getClass()
            boolean r0 = X.C307120Bu7.LJII()
            if (r0 == 0) goto L98
            goto L91
        Lc8:
            r0 = 8
            goto L5f
        Lcb:
            android.widget.TextView r1 = r6.k
            if (r1 == 0) goto Ld5
            r0 = 2131861324(0x7f119f4c, float:1.9356518E38)
            r1.setText(r0)
        Ld5:
            r6.LJJJJIZL(r4)
            com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.dynamicelement.MultiLinkMicSeatGiftIconElement r0 = r6.f1981m
            if (r0 == 0) goto L3e
            r0.LJ(r3)
            goto L3e
        Le1:
            r5 = 0
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C664690PvU.LJJ():void");
    }

    @Override // X.C664680PvT
    public final void LJJIII() {
        String str;
        IVoiceWave voiceWave;
        IImageModel mediumImg;
        List<String> urls;
        DraweeController controller;
        Animatable animatable;
        DraweeController controller2;
        if (LJJJ() != null) {
            ILinkPlayerInfoBridge iLinkPlayerInfoBridgeLJJJ = LJJJ();
            Intrinsics.checkNotNull(iLinkPlayerInfoBridgeLJJJ);
            if (ILinkPlayerInfoBridgeKt.hasSpecialRadioEffect(iLinkPlayerInfoBridgeLJJJ)) {
                HSImageView hSImageView = this.i;
                DraweeController controller3 = null;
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
                    ILinkPlayerInfoBridge iLinkPlayerInfoBridgeLJJJ2 = LJJJ();
                    Intrinsics.checkNotNull(iLinkPlayerInfoBridgeLJJJ2);
                    IMicDress micDress = iLinkPlayerInfoBridgeLJJJ2.getMicDress();
                    if (micDress != null && (voiceWave = micDress.getVoiceWave()) != null && (mediumImg = voiceWave.getMediumImg()) != null && (urls = mediumImg.getUrls()) != null) {
                        str = urls.get(0);
                    } else {
                        str = null;
                    }
                    BaseControllerListener<ImageInfo> baseControllerListener = new BaseControllerListener<ImageInfo>() { // from class: X.0Pvv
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
                    CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.com29.lay14.gue9.mul115", "fre8rad2ef", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e(this.f1982t, "get url fail. Exception type:".concat(e.getClass().getSimpleName()));
                }
            }
        }
    }

    public void LJJJJIZL(int i) {
        AnchorPauseTipsView anchorPauseTipsView = this.j;
        if (anchorPauseTipsView != null) {
            anchorPauseTipsView.setVisibility(i);
        }
    }

    public final void LJJJJI(boolean z) {
        Object obj;
        boolean z2;
        C0CI6 c0ci6;
        HashMap<String, C665270PwQ> map;
        C664550PvG c664550PvG = this.e;
        C665260PwP c665260PwP = null;
        if (c664550PvG != null && (map = c664550PvG.LJIIIIZZ) != null) {
            obj = (C665270PwQ) map.get("SEAT_WIDGET");
        } else {
            obj = null;
        }
        if (obj instanceof C665260PwP) {
            c665260PwP = (C665260PwP) obj;
        }
        C664550PvG c664550PvG2 = this.e;
        if (c664550PvG2 != null && (c0ci6 = c664550PvG2.LJIIJ) != null && C0CI5.LIZIZ(c0ci6)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            C665230PwM c665230PwM = this.x;
            if (c665230PwM != null) {
                c665230PwM.LIZJ(c665260PwP, z2, true);
                return;
            }
            return;
        }
        C665230PwM c665230PwM2 = this.x;
        if (c665230PwM2 == null) {
            return;
        }
        c665230PwM2.LIZJ(c665260PwP, z2, false);
    }

    @Override // X.C664680PvT, X.InterfaceC663270PtC
    public void onEmojiAnimEvent(AbstractC659210Pme event) {
        C659190Pmc c659190Pmc;
        DynamicEmojiCoreInfo dynamicEmojiCoreInfo;
        TalkRoomBaseDynamicEmoji talkRoomBaseDynamicEmoji;
        InterfaceC664060PuT interfaceC664060PuTLJIILJJIL;
        Intrinsics.checkNotNullParameter(event, "event");
        if ((event instanceof C659190Pmc) && (dynamicEmojiCoreInfo = (c659190Pmc = (C659190Pmc) event).LIZ) != null && (talkRoomBaseDynamicEmoji = dynamicEmojiCoreInfo.LIZIZ) != null && talkRoomBaseDynamicEmoji.isRandomEmoji && (interfaceC664060PuTLJIILJJIL = LJIILJJIL()) != null) {
            ILinkMicDynamicEmojiMessage linkMicDynamicEmojiMessage = IMessageConstructHelper.getLinkMicDynamicEmojiMessage(c659190Pmc.LIZ);
            Intrinsics.checkNotNullExpressionValue(linkMicDynamicEmojiMessage, "getLinkMicDynamicEmojiMessage(...)");
            interfaceC664060PuTLJIILJJIL.LJJLIIIJLLLLLLLZ(linkMicDynamicEmojiMessage);
        }
    }

    @Override // X.C664680PvT, X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public void LIZ(Context context) {
        LinkMicQuickInteractView linkMicQuickInteractView;
        Intrinsics.checkNotNullParameter(context, "context");
        super.LIZ(context);
        this.u = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0_x_res_0x7f0ab16d);
        new VolumeAnimUtils(this.i);
        C665230PwM c665230PwM = new C665230PwM(LJIILLIIL(), null, C309430Bxq.LJIIL(), LJIILJJIL());
        this.x = c665230PwM;
        MultiLinkMicSeatGiftIconElement multiLinkMicSeatGiftIconElement = this.f1981m;
        if (multiLinkMicSeatGiftIconElement != null) {
            linkMicQuickInteractView = multiLinkMicSeatGiftIconElement.LIZIZ;
        } else {
            linkMicQuickInteractView = null;
        }
        c665230PwM.LJII = linkMicQuickInteractView;
        c665230PwM.LJIIIIZZ = null;
        boolean z = C668340Q3h.LIZ;
        if (C668340Q3h.LJIIJJI()) {
            this.w = new C664710PvW(LJIIZILJ(), LJIILLIIL(), null, C309430Bxq.LJIIL(), true, LJIILJJIL(), 16);
        }
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0_c_res_0x7f0ab158);
        this.p = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0_y_res_0x7f0ab16e);
    }

    public void LJJJI(IBaseUser curUser) {
        LinkWindowLayoutConfig linkWindowLayoutConfig;
        InterfaceC664060PuT interfaceC664060PuTLJIILJJIL;
        Intrinsics.checkNotNullParameter(curUser, "curUser");
        InterfaceC664060PuT interfaceC664060PuTLJIILJJIL2 = LJIILJJIL();
        if ((interfaceC664060PuTLJIILJJIL2 != null && (linkWindowLayoutConfig = interfaceC664060PuTLJIILJJIL2.getLinkWindowLayoutConfig()) != null && linkWindowLayoutConfig.LJIJJ() == 27 && (interfaceC664060PuTLJIILJJIL = LJIILJJIL()) != null && interfaceC664060PuTLJIILJJIL.getFeedType() == 5 && LJJIZ()) || !LJJIZ()) {
            if (this.s.LJIJJ() == 24) {
                LiveImageUtils.LJJI(this.h, C309430Bxq.LJIIIZ(AvatarType.AVATAR_MEDIUM.getValue(), curUser));
            } else {
                LiveImageUtils.LJJI(this.h, C309430Bxq.LJIIIZ(AvatarType.AVATAR_THUMB.getValue(), curUser));
            }
        }
    }

    @Override // X.C664680PvT, X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public void LIZJ(Context context) {
        float f;
        Intrinsics.checkNotNullParameter(context, "context");
        C666540PyT.LIZ("audio_layer_update", "MultiLinkAudioCommonGuestMicSeatBasicLayer#onViewCreated", false);
        if (LJIIL() != 1 && LJIIL() != 9 && !C666900Pz3.LIZIZ(LJIIL())) {
            if (LJIIL() == 5) {
                TextView textView = this.k;
                if (textView != null) {
                    textView.setTextSize(2, 7.0f);
                }
                View view = this.l;
                if (view != null) {
                    view.setScaleX(0.6f);
                }
                View view2 = this.l;
                if (view2 != null) {
                    view2.setScaleY(0.6f);
                }
            }
        } else {
            TextView textView2 = this.k;
            if (textView2 != null) {
                textView2.setTextSize(2, 6.0f);
            }
            View view3 = this.l;
            if (view3 != null) {
                view3.setScaleX(0.6f);
            }
            View view4 = this.l;
            if (view4 != null) {
                view4.setScaleY(0.6f);
            }
        }
        UIUtils.setViewVisibility(this.i, 0);
        AnchorPauseTipsView anchorPauseTipsView = this.j;
        if (anchorPauseTipsView != null) {
            anchorPauseTipsView.E1();
            if (LJIIZILJ() == MicSeatScene.AUDIO_LINK) {
                f = 10.0f;
            } else {
                f = 14.0f;
            }
            anchorPauseTipsView.H1(f, R.drawable.__res_0x7f086ce8, true);
            AnchorPauseTipsView.updateNeedRadiusAdjust$default(anchorPauseTipsView, true, 0, 2, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00bf  */
    @Override // X.C664680PvT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJJIL(int r9) {
        /*
            r8 = this;
            X.0PvG r0 = r8.e
            if (r0 == 0) goto Lc5
            int r0 = r0.LIZ
        L6:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r0 = X.C309430Bxq.LJI()
            if (r0 == 0) goto Lc2
            int r0 = r0.intValue()
        L14:
            boolean r0 = X.C311770C3w.LIZ(r0, r1)
            r5 = 0
            if (r0 != 0) goto Lbf
            X.0C58 r0 = X.C0C58.LJIIL()
            java.util.Map$Entry<java.lang.Long, ? extends com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge> r0 = r0.LJIILL
            r1 = 1
            if (r0 == 0) goto Lbf
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge r0 = (com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge) r0
            if (r0 == 0) goto Lbf
            int r0 = r0.getRoomLinkSilenceStatus()
            if (r0 != r1) goto Lbf
        L32:
            r3 = 0
            r7 = 1073741824(0x40000000, float:2.0)
            r6 = 12
            if (r1 == 0) goto L77
            r0 = 2131258515(0x7f086c93, float:1.8133876E38)
            android.graphics.drawable.Drawable r4 = X.C1621630sBy.LJIIJJI(r0)
            android.view.ViewGroup r0 = r8.LJIILLIIL()
            android.content.Context r2 = r0.getContext()
            android.view.ViewGroup r0 = r8.LJIILLIIL()
            android.content.Context r1 = r0.getContext()
            android.widget.TextView r0 = r8.k
            if (r0 == 0) goto L71
            float r0 = r0.getTextSize()
        L58:
            int r0 = com.bytedance.common.utility.UIUtils.px2dip(r1, r0)
            float r0 = (float) r0
            float r0 = r0 + r7
            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r2, r0)
            int r0 = (int) r0
            r4.setBounds(r5, r5, r0, r0)
            android.widget.TextView r0 = r8.k
            if (r0 == 0) goto L6d
            r0.setCompoundDrawables(r4, r3, r3, r3)
        L6d:
            r8.LJJIJIIJIL()
        L70:
            return
        L71:
            float r0 = (float) r6
            float r0 = com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.getSp(r0)
            goto L58
        L77:
            if (r9 == 0) goto Lb7
            r0 = 2131258647(0x7f086d17, float:1.8134143E38)
            android.graphics.drawable.Drawable r4 = X.C1621630sBy.LJIIJJI(r0)
            android.view.ViewGroup r0 = r8.LJIILLIIL()
            android.content.Context r2 = r0.getContext()
            android.view.ViewGroup r0 = r8.LJIILLIIL()
            android.content.Context r1 = r0.getContext()
            android.widget.TextView r0 = r8.k
            if (r0 == 0) goto Lb1
            float r0 = r0.getTextSize()
        L98:
            int r0 = com.bytedance.common.utility.UIUtils.px2dip(r1, r0)
            float r0 = (float) r0
            float r0 = r0 + r7
            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r2, r0)
            int r0 = (int) r0
            r4.setBounds(r5, r5, r0, r0)
            android.widget.TextView r0 = r8.k
            if (r0 == 0) goto Lad
            r0.setCompoundDrawables(r4, r3, r3, r3)
        Lad:
            r8.LJJIJIIJIL()
            return
        Lb1:
            float r0 = (float) r6
            float r0 = com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.getSp(r0)
            goto L98
        Lb7:
            android.widget.TextView r0 = r8.k
            if (r0 == 0) goto L70
            r0.setCompoundDrawables(r3, r3, r3, r3)
            return
        Lbf:
            r1 = 0
            goto L32
        Lc2:
            r0 = 0
            goto L14
        Lc5:
            r0 = -1
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C664690PvU.LJJIL(int):void");
    }

    public final void LJJJIL(IBaseUser iBaseUser) {
        boolean z;
        boolean z2;
        String idString;
        boolean z3;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridgeLJJJ;
        if (this.s.LJIJJ() == 28) {
            z = true;
        } else {
            z = false;
        }
        if (iBaseUser != null && iBaseUser.getUserAttr() != null && iBaseUser.getUserAttr().isAdmin()) {
            z2 = true;
        } else {
            z2 = false;
        }
        String ownerUserIdString = null;
        if (iBaseUser != null) {
            idString = iBaseUser.getIdString();
        } else {
            idString = null;
        }
        IRoom iRoomLIZLLL = C309430Bxq.LIZLLL();
        if (iRoomLIZLLL != null) {
            ownerUserIdString = iRoomLIZLLL.getOwnerUserIdString();
        }
        if (Intrinsics.areEqual(idString, ownerUserIdString) && iBaseUser != null && iBaseUser.getIdString() != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z) {
            if (z2 && (iLinkPlayerInfoBridgeLJJJ = LJJJ()) != null && !iLinkPlayerInfoBridgeLJJJ.isEnlarged()) {
                View view = this.l;
                if (view != null) {
                    view.setVisibility(0);
                }
            } else {
                View view2 = this.l;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            }
            View view3 = this.l;
            if (view3 != null) {
                view3.setBackgroundResource(R.drawable.__res_0x7f0868bf);
                return;
            }
            return;
        }
        if (LJIIL() != 0) {
            return;
        }
        if (z2) {
            View view4 = this.l;
            if (view4 != null) {
                view4.setVisibility(0);
            }
            View view5 = this.l;
            if (view5 == null) {
                return;
            }
            view5.setBackgroundResource(R.drawable.__res_0x7f0868bf);
            return;
        }
        if (z3) {
            View view6 = this.l;
            if (view6 != null) {
                view6.setBackgroundResource(R.drawable.__res_0x7f0868c0);
            }
            View view7 = this.l;
            if (view7 == null) {
                return;
            }
            view7.setVisibility(0);
            return;
        }
        View view8 = this.l;
        if (view8 == null) {
            return;
        }
        view8.setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0129  */
    @Override // X.C664680PvT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIL(boolean r8) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C664690PvU.LJJIJIL(boolean):void");
    }

    @Override // X.C664680PvT, X.InterfaceC663840Pu7
    public /* bridge */ /* synthetic */ void LIZIZ(C664550PvG c664550PvG, int i) {
        LIZIZ(i, c664550PvG);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJJ(int r4, boolean r5) {
        /*
            r3 = this;
            if (r5 == 0) goto L14
            X.0PvW r2 = r3.w
            if (r2 == 0) goto L14
            java.lang.String r1 = "RandomEmojiManager"
            java.lang.String r0 = "reset隐藏"
            com.bytedance.android.live.core.log.ALogger.w(r1, r0)
            android.widget.FrameLayout r1 = r2.LJIIZILJ
            r0 = 8
            r1.setVisibility(r0)
        L14:
            X.0PvW r2 = r3.w
            if (r2 == 0) goto L3c
            X.0PvG r0 = r3.e
            if (r0 == 0) goto L5e
            X.0CI6 r0 = r0.LJIIJ
            if (r0 == 0) goto L5e
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = r0.LIZ
            if (r0 == 0) goto L5e
            boolean r1 = r0.isEnlarged()
            r0 = 1
            if (r1 != r0) goto L5e
        L2b:
            r2.LJIILIIL = r0
            java.lang.String r1 = r2.LJIIL
            if (r1 == 0) goto L3c
            java.lang.String r0 = r2.LIZJ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            r2.LIZIZ(r0)
        L3c:
            X.0PvG r0 = r3.e
            r2 = 0
            if (r0 == 0) goto L5c
            java.util.HashMap<java.lang.String, X.0PwQ> r1 = r0.LJIIIIZZ
            if (r1 == 0) goto L5c
            java.lang.String r0 = "RANDOM_EMOJI"
            java.lang.Object r1 = r1.get(r0)
            X.0PwQ r1 = (X.C665270PwQ) r1
        L4d:
            boolean r0 = r1 instanceof X.C664810Pvg
            if (r0 == 0) goto L54
            r2 = r1
            X.0Pvg r2 = (X.C664810Pvg) r2
        L54:
            X.0PvW r0 = r3.w
            if (r0 == 0) goto L5b
            r0.LIZLLL(r4, r2)
        L5b:
            return
        L5c:
            r1 = r2
            goto L4d
        L5e:
            r0 = 0
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C664690PvU.LJJJJJ(int, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x0139  */
    @Override // X.C664680PvT
    /* renamed from: LJJIIZI */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LIZIZ(int r9, X.C664550PvG r10) {
        /*
            Method dump skipped, instructions count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C664690PvU.LIZIZ(int, X.0PvG):void");
    }

    @Override // X.C664680PvT, X.InterfaceC663840Pu7
    public /* bridge */ /* synthetic */ void LJIIIZ(C664550PvG c664550PvG, int i, Bundle bundle) {
        LJIIIZ(c664550PvG, i, bundle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C664690PvU(MicSeatScene scene, LinkWindowLayoutConfig layoutConfig, InterfaceC664060PuT interfaceC664060PuT) {
        super(scene, interfaceC664060PuT);
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        this.s = layoutConfig;
        this.f1982t = "MultiLinkAudioCommonGuestMicSeatBasicLayer";
        this.v = new HashSet<>();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.C664680PvT
    /* renamed from: LJJIJ */
    public void LJIIIZ(C664550PvG itemData, int i, Bundle payload) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        Intrinsics.checkNotNullParameter(payload, "payload");
        super.LJIIIZ(itemData, i, payload);
        for (String str : payload.keySet()) {
            if (str != null) {
                switch (str.hashCode()) {
                    case -201720105:
                        if (str.equals("payload_key_dynamic_data_update_for_seat_widget_info")) {
                            LJJJJI(false);
                            break;
                        } else {
                            break;
                        }
                    case 1713471578:
                        str.equals("payload_key_is_seat_anim_action_update");
                        break;
                    case 1785634268:
                        if (!str.equals("payload_key_user_admin_update") || LJJJ() == null) {
                            break;
                        } else {
                            ILinkPlayerInfoBridge iLinkPlayerInfoBridgeLJJJ = LJJJ();
                            IBaseUser user = null;
                            if (iLinkPlayerInfoBridgeLJJJ != null && iLinkPlayerInfoBridgeLJJJ.getUser() != null) {
                                ILinkPlayerInfoBridge iLinkPlayerInfoBridgeLJJJ2 = LJJJ();
                                if (iLinkPlayerInfoBridgeLJJJ2 != null) {
                                    user = iLinkPlayerInfoBridgeLJJJ2.getUser();
                                }
                                LJJJIL(user);
                                break;
                            } else {
                                break;
                            }
                        }
                        break;
                    case 2069147793:
                        if (str.equals("payload_key_dynamic_data_update_for_seat_random_emoji_info")) {
                            LJJJJJ(i, false);
                            break;
                        } else {
                            break;
                        }
                }
            }
        }
    }
}
