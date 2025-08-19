package com.bytedance.android.live.liveinteract.voicechat.view;

import X.C0C7H;
import X.C0Q6W;
import X.C0XNL;
import X.C1621630sBy;
import X.C274780Aj3;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C313820CBt;
import X.C313830CBu;
import X.C648170PNs;
import X.C658640Plj;
import X.C658700Plp;
import X.C659260Pmj;
import X.C663380PtN;
import X.C664710PvW;
import X.C665230PwM;
import X.C668340Q3h;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import X.InterfaceC309820ByT;
import X.InterfaceC663270PtC;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.AvatarType;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.interactivesong.RequestSongMicSeatView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.SeatAnimationView;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridgeKt;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomBaseDynamicEmoji;
import com.bytedance.android.live.liveinteract.videotalk.emoji.widget.DynamicEmojiCoreInfo;
import com.bytedance.android.live.liveinteract.videotalk.quickinteract.interactView.LinkMicQuickInteractView;
import com.bytedance.android.live.liveinteract.videotalk.quickinteract.interactView.ThemedCompetitionQuickInteractView;
import com.bytedance.android.live.liveinteract.view.PositionNameTv;
import com.bytedance.android.live.liveinteract.view.SeatPosTagLabelTextView;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.liveinteract.multianchor.model.IMicDress;
import com.bytedance.android.liveinteract.multianchor.model.IVoiceWave;
import com.bytedance.android.liveinteract.multianchor.model.IVoiceWaveKt;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.bl.IMessageConstructHelper;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.interact.VolumeAnimUtils;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveThemeKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class VoiceChatRoomAnchorView extends FrameLayout implements View.OnClickListener {
    public boolean A;
    public Map<Integer, View> a;
    public final String b;
    public final View c;
    public final HSImageView d;
    public final HSImageView e;
    public final SeatAnimationView f;
    public final TextView g;
    public final LinkMicQuickInteractView h;
    public final PositionNameTv i;
    public final SeatPosTagLabelTextView j;
    public DataCenter k;
    public IRoom l;

    /* renamed from: m, reason: collision with root package name */
    public final ThemedCompetitionQuickInteractView f5978m;
    public final C663380PtN n;
    public final View o;
    public int p;
    public boolean q;
    public IVoiceLiveTheme r;
    public final VolumeAnimUtils s;

    /* renamed from: t, reason: collision with root package name */
    public ILinkPlayerInfoBridge f5979t;
    public ILinkPlayerInfoBridge u;
    public final C648170PNs v;
    public String w;
    public final CompositeDisposable x;
    public C665230PwM y;
    public C664710PvW z;

    private final int getResourceLayout() {
        return R.layout.__res_0x7f0d4208;
    }

    public final SeatAnimationView getSeatAnimView() {
        return this.f;
    }

    public final String getUserId() {
        return this.w;
    }

    private final ILinkPlayerInfoBridge getAnchorInfo() {
        ILinkPlayerInfoBridge iLinkPlayerInfoBridgeZ;
        String ownerUserIdString;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = this.f5979t;
        if (iLinkPlayerInfoBridge != null) {
            return iLinkPlayerInfoBridge;
        }
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter();
        if (linkUserInfoCenter != null) {
            IRoom iRoom = this.l;
            if (iRoom == null || (ownerUserIdString = iRoom.getOwnerUserIdString()) == null) {
                ownerUserIdString = "";
            }
            iLinkPlayerInfoBridgeZ = linkUserInfoCenter.z(ownerUserIdString, "");
        } else {
            iLinkPlayerInfoBridgeZ = null;
        }
        this.u = iLinkPlayerInfoBridgeZ;
        return iLinkPlayerInfoBridgeZ;
    }

    public final C659260Pmj getTakeOverInfo() {
        String str;
        IBaseUser user;
        IImageModel iImageModelLJIIIZ;
        List<String> urls;
        HSImageView hSImageView = this.e;
        String str2 = this.w;
        ILinkPlayerInfoBridge anchorInfo = getAnchorInfo();
        if (anchorInfo != null && (user = anchorInfo.getUser()) != null && (iImageModelLJIIIZ = C309430Bxq.LJIIIZ(AvatarType.AVATAR_THUMB.getValue(), user)) != null && (urls = iImageModelLJIIIZ.getUrls()) != null) {
            str = urls.get(0);
        } else {
            str = null;
        }
        return new C659260Pmj(hSImageView, null, str2, false, 0.0f, 0.0f, str, false, null, null, null, 1976);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.i.LJJII();
        C665230PwM c665230PwM = new C665230PwM(this, this.f, C309430Bxq.LJIIL(), null);
        this.y = c665230PwM;
        c665230PwM.LJII = this.h;
        c665230PwM.LJIIIIZZ = null;
        c665230PwM.LJIIIZ = this.f5978m;
        boolean z = C668340Q3h.LIZ;
        if (C668340Q3h.LJIIJJI()) {
            this.z = new C664710PvW(MicSeatScene.AUDIO_LINK_ANCHOR, this, this.f, C309430Bxq.LJIIL(), false, null, 48);
        }
    }

    public final void LIZLLL() {
        ILinkPlayerInfoBridge anchorInfo;
        ILinkPlayerInfoBridge anchorInfo2;
        String ownerUserIdString;
        IMicDress micDress;
        IVoiceWave voiceWave;
        String dressId;
        IVoiceLiveTheme iVoiceLiveTheme = this.r;
        if ((iVoiceLiveTheme != null && IVoiceLiveThemeKt.isVoiceAnimInvalid(iVoiceLiveTheme)) || ((anchorInfo = getAnchorInfo()) != null && ILinkPlayerInfoBridgeKt.hasSpecialRadioEffect(anchorInfo))) {
            if (!this.A && (anchorInfo2 = getAnchorInfo()) != null && ILinkPlayerInfoBridgeKt.hasSpecialRadioEffect(anchorInfo2)) {
                IRoom iRoom = this.l;
                String str = "";
                if (iRoom == null || (ownerUserIdString = iRoom.getOwnerUserIdString()) == null) {
                    ownerUserIdString = "";
                }
                ILinkPlayerInfoBridge anchorInfo3 = getAnchorInfo();
                if (anchorInfo3 != null && (micDress = anchorInfo3.getMicDress()) != null && (voiceWave = micDress.getVoiceWave()) != null && (dressId = voiceWave.getDressId()) != null) {
                    str = dressId;
                }
                C658640Plj.LIZ(ownerUserIdString, str);
                this.A = true;
            }
            VolumeAnimUtils volumeAnimUtils = this.s;
            if (volumeAnimUtils != null) {
                volumeAnimUtils.stopWhenAnimEnd();
                return;
            }
            return;
        }
        this.d.setController(null);
        this.d.setVisibility(4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        String idString;
        IBaseUser user;
        RequestSongMicSeatView requestSongMicSeatView;
        super.onDetachedFromWindow();
        this.x.clear();
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter();
        if (linkUserInfoCenter != null) {
            linkUserInfoCenter.B(this.v);
        }
        this.i.LJJIII();
        C663380PtN c663380PtN = this.n;
        if (c663380PtN != null && (requestSongMicSeatView = c663380PtN.LIZ) != null) {
            requestSongMicSeatView.LJFF();
        }
        C665230PwM c665230PwM = this.y;
        if (c665230PwM != null) {
            ILinkPlayerInfoBridge anchorInfo = getAnchorInfo();
            if (anchorInfo != null && (user = anchorInfo.getUser()) != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            c665230PwM.LIZIZ(idString);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
    }

    public final void setUserNameVisibility(int i) {
        this.g.setVisibility(i);
    }

    private final void set_anchorInfo(ILinkPlayerInfoBridge iLinkPlayerInfoBridge) {
        C663380PtN c663380PtN = this.n;
        if (c663380PtN != null) {
            c663380PtN.LIZJ = iLinkPlayerInfoBridge;
        }
        this.f5979t = iLinkPlayerInfoBridge;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, VoiceChatRoomAnchorView.class.getName());
            LIZIZ(this, view);
        }
    }

    public final void setDataCenter(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.k = dataCenter;
        Object obj = dataCenter.get("data_is_anchor", (String) Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        ((Boolean) obj).booleanValue();
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.voi1.v.VoiceChatRoomAnchorView", "com_bytedance_android_live_liveinteract_voicechat_view_VoiceChatRoomAnchorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(ILinkPlayerInfoBridge iLinkPlayerInfoBridge) {
        boolean z;
        AnimatedDrawable2 animatedDrawable2;
        IMicDress micDress;
        IVoiceWave voiceWave;
        IImageModel mediumImg;
        List<String> urls;
        String str;
        String ownerUserIdString;
        IMicDress micDress2;
        IVoiceWave voiceWave2;
        String dressId;
        if (iLinkPlayerInfoBridge == null) {
            iLinkPlayerInfoBridge = getAnchorInfo();
        }
        if (iLinkPlayerInfoBridge != null && ILinkPlayerInfoBridgeKt.hasSpecialRadioEffect(iLinkPlayerInfoBridge)) {
            z = true;
        } else {
            z = false;
        }
        Animatable animatable = null;
        if (!z) {
            this.d.setController(null);
            return;
        }
        if (iLinkPlayerInfoBridge != null && ILinkPlayerInfoBridgeKt.hasSpecialRadioEffect(iLinkPlayerInfoBridge) && !this.A && C309430Bxq.LJIILL() && !LinkMicPlayMode.isEqualOnVoice(this.l)) {
            IRoom iRoom = this.l;
            String str2 = "";
            if (iRoom == null || (ownerUserIdString = iRoom.getOwnerUserIdString()) == null) {
                ownerUserIdString = "";
            }
            if (iLinkPlayerInfoBridge != null && (micDress2 = iLinkPlayerInfoBridge.getMicDress()) != null && (voiceWave2 = micDress2.getVoiceWave()) != null && (dressId = voiceWave2.getDressId()) != null) {
                str2 = dressId;
            }
            C658640Plj.LIZ(ownerUserIdString, str2);
            this.A = true;
        }
        HSImageView hSImageView = this.e;
        if (hSImageView != null) {
            TimonTransmit.android_view_View_post(hSImageView, new Runnable() { // from class: X.0PtL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int height = (int) (this.a.e.getHeight() / 0.75d);
                    UIUtils.updateLayout(this.a.d, height, height);
                }
            });
        }
        this.d.setVisibility(0);
        if (this.d.getController() == null && iLinkPlayerInfoBridge != null && (micDress = iLinkPlayerInfoBridge.getMicDress()) != null && (voiceWave = micDress.getVoiceWave()) != null && (mediumImg = voiceWave.getMediumImg()) != null && (urls = mediumImg.getUrls()) != null && (str = (String) CollectionsKt___CollectionsKt.getOrNull(urls, 0)) != null) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(Uri.parse(str));
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(this.d.getController());
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(false);
            AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
            Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
            this.d.setController(abstractDraweeControllerBuild);
        }
        DraweeController controller = this.d.getController();
        if (controller != null) {
            animatable = controller.getAnimatable();
        }
        if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable) != null) {
            animatedDrawable2.stop();
            animatedDrawable2.jumpToFrame(1);
        }
    }

    public final void LJI(IRoom room) {
        String nickName;
        Intrinsics.checkNotNullParameter(room, "room");
        this.l = room;
        C663380PtN c663380PtN = this.n;
        if (c663380PtN != null) {
            c663380PtN.LIZIZ = room;
        }
        IBaseUser baseOwner = room.getBaseOwner();
        if (baseOwner != null) {
            int iLIZJ = C1621630sBy.LIZJ(60.0f);
            LiveImageUtils.LJIL(this.e, baseOwner.getAvatarMedium(), iLIZJ, iLIZJ);
            LiveAccessibilityHelper.LIZIZ(this.e, baseOwner.getNickName(), true);
        }
        TextView textView = this.g;
        IBaseUser baseOwner2 = room.getBaseOwner();
        if (baseOwner2 != null) {
            nickName = baseOwner2.getNickName();
        } else {
            nickName = null;
        }
        textView.setText(nickName);
        String ownerUserIdString = room.getOwnerUserIdString();
        Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
        this.w = ownerUserIdString;
        ILinkPlayerInfoBridge anchorInfo = getAnchorInfo();
        if (anchorInfo != null) {
            anchorInfo.getInteractId();
        }
        UtilityKotlinExtentionsKt.LJIJI(this.h);
        this.f.setEmojiCallback(new InterfaceC663270PtC() { // from class: X.0PtK
            @Override // X.InterfaceC663270PtC
            public void onEmojiAnimEvent(AbstractC659210Pme event) {
                DynamicEmojiCoreInfo dynamicEmojiCoreInfo;
                TalkRoomBaseDynamicEmoji talkRoomBaseDynamicEmoji;
                DataCenter dataCenter;
                Intrinsics.checkNotNullParameter(event, "event");
                if ((event instanceof C659190Pmc) && (dynamicEmojiCoreInfo = ((C659190Pmc) event).LIZ) != null && (talkRoomBaseDynamicEmoji = dynamicEmojiCoreInfo.LIZIZ) != null && talkRoomBaseDynamicEmoji.isRandomEmoji && (dataCenter = this.a.k) != null) {
                    dataCenter.lambda$put$1("cmd_show_dynamic_emoji_in_comment", IMessageConstructHelper.getLinkMicDynamicEmojiMessage(dynamicEmojiCoreInfo));
                }
            }
        });
        SeatAnimationView seatAnimationView = this.f;
        int iLIZJ2 = C1621630sBy.LIZJ(60.0f);
        int iLIZJ3 = C1621630sBy.LIZJ(60.0f);
        seatAnimationView.o = iLIZJ2;
        seatAnimationView.p = iLIZJ3;
        SeatAnimationView.LJFF(iLIZJ2, iLIZJ3, seatAnimationView.e);
        UIUtils.updateLayout(this.d, UtilityKotlinExtentionsKt.LJIIJ(80), UtilityKotlinExtentionsKt.LJIIJ(80));
        LIZJ(null);
    }

    public final void LJ(int i) {
        IVoiceLiveTheme iVoiceLiveTheme;
        ILinkPlayerInfoBridge anchorInfo;
        boolean z;
        Integer numValueOf;
        IImageModel volumeAnim;
        VolumeAnimUtils volumeAnimUtils;
        IMicDress micDress;
        IVoiceWave voiceWave;
        int iIntValue;
        IBaseUser baseOwner;
        ILinkPlayerInfoBridge anchorInfo2;
        if (this.p != i) {
            this.p = i;
            if (i > 0) {
                if (!this.q && (((iVoiceLiveTheme = this.r) != null && IVoiceLiveThemeKt.isVoiceAnimInvalid(iVoiceLiveTheme)) || ((anchorInfo = getAnchorInfo()) != null && ILinkPlayerInfoBridgeKt.hasSpecialRadioEffect(anchorInfo)))) {
                    IVoiceLiveTheme iVoiceLiveTheme2 = this.r;
                    if (iVoiceLiveTheme2 != null && IVoiceLiveThemeKt.isVoiceAnimInvalid(iVoiceLiveTheme2)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    IImageModel animByState = null;
                    if (z || ((anchorInfo2 = getAnchorInfo()) != null && ILinkPlayerInfoBridgeKt.hasSpecialRadioEffect(anchorInfo2))) {
                        IRoom iRoom = this.l;
                        if (iRoom != null && (baseOwner = iRoom.getBaseOwner()) != null) {
                            numValueOf = Integer.valueOf(baseOwner.getGender());
                        } else {
                            numValueOf = null;
                        }
                        IVoiceLiveTheme iVoiceLiveTheme3 = this.r;
                        if (iVoiceLiveTheme3 != null) {
                            if (numValueOf != null) {
                                iIntValue = numValueOf.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            volumeAnim = IVoiceLiveThemeKt.getVolumeAnim(iVoiceLiveTheme3, 3, i, iIntValue, C658700Plp.LIZ(), false);
                        } else {
                            volumeAnim = null;
                        }
                        ILinkPlayerInfoBridge anchorInfo3 = getAnchorInfo();
                        if (anchorInfo3 != null && ILinkPlayerInfoBridgeKt.hasSpecialRadioEffect(anchorInfo3)) {
                            int height = (int) (this.e.getHeight() / 0.75d);
                            UIUtils.updateLayout(this.d, height, height);
                            ILinkPlayerInfoBridge anchorInfo4 = getAnchorInfo();
                            if (anchorInfo4 != null && (micDress = anchorInfo4.getMicDress()) != null && (voiceWave = micDress.getVoiceWave()) != null) {
                                animByState = IVoiceWaveKt.getAnimByState(voiceWave, i);
                            }
                            this.d.setVisibility(0);
                            VolumeAnimUtils volumeAnimUtils2 = this.s;
                            if (volumeAnimUtils2 != null) {
                                volumeAnimUtils2.invalidateStateWithEffect(animByState);
                                return;
                            }
                            return;
                        }
                        UIUtils.updateLayout(this.d, UtilityKotlinExtentionsKt.LJIIJ(80), UtilityKotlinExtentionsKt.LJIIJ(80));
                        if (volumeAnim != null && (volumeAnimUtils = this.s) != null) {
                            volumeAnimUtils.invalidateState(volumeAnim);
                        }
                    } else {
                        HSImageView hSImageView = this.d;
                        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                        IVoiceLiveTheme iVoiceLiveTheme4 = this.r;
                        if (iVoiceLiveTheme4 != null) {
                            animByState = iVoiceLiveTheme4.getEffectAvatarTalk();
                        }
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(LiveImageUtils.LIZIZ(-1, animByState));
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(this.d.getController());
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                        hSImageView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                    }
                    this.d.setVisibility(0);
                    return;
                }
                String strLJIJJ = C0Q6W.LJIJJ();
                if (TextUtils.isEmpty(strLJIJJ)) {
                    ALogger.e(this.b, "radio effect is null");
                    return;
                }
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder2 = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setUri(Uri.parse(strLJIJJ));
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setOldController(this.d.getController());
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setAutoPlayAnimations(true);
                AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.build();
                Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
                this.d.setController(abstractDraweeControllerBuild);
                this.d.setVisibility(0);
                return;
            }
            LIZLLL();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(final com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r10) {
        /*
            Method dump skipped, instructions count: 429
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.voicechat.view.VoiceChatRoomAnchorView.LJFF(com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZIZ(VoiceChatRoomAnchorView voiceChatRoomAnchorView, View view) {
        boolean z;
        IRoom iRoom;
        String str;
        Object obj;
        IVoiceChatGuestService iVoiceChatGuestServiceLIZ;
        String simpleName;
        InterfaceC1591810rPs interfaceC1591810rPsLJIILJJIL;
        InterfaceC1162204Zt<Integer> cleanMode;
        voiceChatRoomAnchorView.getClass();
        IVoiceChatGuestService.Companion.getClass();
        IVoiceChatGuestService iVoiceChatGuestServiceLIZ2 = C313820CBt.LIZ();
        if (iVoiceChatGuestServiceLIZ2 != null && !iVoiceChatGuestServiceLIZ2.isEngineOn()) {
            z = true;
        } else {
            z = false;
        }
        if (z && (interfaceC1591810rPsLJIILJJIL = C309360Bxj.LJIILJJIL(0L, voiceChatRoomAnchorView.k)) != null && (cleanMode = interfaceC1591810rPsLJIILJJIL.getCleanMode()) != null && cleanMode.getValue().intValue() == 2 && C0Q6W.LJJLIIIJLLLLLLLZ()) {
            ALogger.w(voiceChatRoomAnchorView.b, "rejected anchor view click for pure clean mode");
        } else if (view != null) {
            int id = view.getId();
            if (id == R.id._08__res_0x7f0ab104) {
                DataCenter dataCenter = voiceChatRoomAnchorView.k;
                if (dataCenter != null) {
                    dataCenter.lambda$put$1("cmd_open_interact_manage_dialog_by_anchor", Boolean.TRUE);
                }
                if (voiceChatRoomAnchorView.k == null) {
                    if (C309430Bxq.LJIIL()) {
                        InterfaceC309820ByT.LJJJJL.getClass();
                        InterfaceC309820ByT interfaceC309820ByTLIZ = C313830CBu.LIZ();
                        if (interfaceC309820ByTLIZ != null) {
                            interfaceC309820ByTLIZ.onVoiceAnchorAvatarClicked();
                        }
                    } else if (C0C7H.LJIIJ().LJIIL() && (iVoiceChatGuestServiceLIZ = C313820CBt.LIZ()) != null) {
                        iVoiceChatGuestServiceLIZ.onVoiceAnchorAvatarClicked();
                    }
                }
                IRoom iRoom2 = voiceChatRoomAnchorView.l;
                Intrinsics.checkNotNull(iRoom2);
                IBaseUser owner = iRoom2.getOwner();
                if (owner != null) {
                    if (Intrinsics.areEqual(((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr(), owner.getIdString())) {
                        str = "oneself";
                    } else {
                        str = "anchor";
                    }
                    HashMap map = new HashMap();
                    String idString = owner.getIdString();
                    idString.toString();
                    map.put("user_id", idString);
                    map.put("user_type", str);
                    map.put("user_cnt", String.valueOf(C309430Bxq.LJJJI()));
                    TalkRoomLogUtils.LJLZ(map);
                    Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
                    if (num == null || num.intValue() != 2) {
                        obj = "0";
                    } else {
                        obj = ProfileManager.VERSION;
                    }
                    map.put("is_user_guest", obj);
                    map.put("is_audience_enlarged_currently", "0");
                    TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
                    map.put("enlarge_open_from", String.valueOf(TalkRoomLogUtils.LJ()));
                    MiddlewareLiveLogger.inst().sendLog("livesdk_seat_head_click", map, C274780Aj3.class, IRoom.class);
                }
            } else if ((id == R.id.ka9 || id == R.id.z2c) && (iRoom = voiceChatRoomAnchorView.l) != null) {
                iRoom.getOwner();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(voiceChatRoomAnchorView.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.voi1.v.VoiceChatRoomAnchorView", "com_bytedance_android_live_liveinteract_voicechat_view_VoiceChatRoomAnchorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0171 A[PHI: r9
      0x0171: PHI (r9v3 com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge) = 
      (r9v2 com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge)
      (r9v5 com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge)
     binds: [B:9:0x0150, B:18:0x016f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0CAI, X.0PNs] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public VoiceChatRoomAnchorView(android.content.Context r23, android.util.AttributeSet r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 590
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.voicechat.view.VoiceChatRoomAnchorView.<init>(android.content.Context, android.util.AttributeSet):void");
    }
}
