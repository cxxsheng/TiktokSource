package X;

import Y.AConsumerS94S0100000_6;
import Y.AObserverS239S0100000_6;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.message.ILinkmicEnlargeGuestMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage;
import com.bytedance.android.live.liveinteract.plantform.linksecurity.LinkSecurityManager;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.BusinessDegradeStrategy;
import com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicGuideMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerRemoveWaitingUserContent;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashSet;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;

/* renamed from: X.0CB8, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CB8 extends WidgetPresenter<C0CCN> implements OnMessageListener {
    public boolean d;
    public int e;
    public final IRoom f;
    public final C0C62 g;
    public final DataCenter i;
    public final C0C8G j;
    public final CompositeDisposable k;
    public final AObserverS239S0100000_6 l;
    public int c = CameraPositionSearchWaitTime.DEFAULT;
    public boolean h = true;

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter, X.C06GX
    public final void detachView() {
        this.i.removeObserver("cmd_interact_state_change", this.l);
        this.k.dispose();
        super.detachView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJJJJLI() {
        if (this.d) {
            ALogger.d("voice_chat", "intercept guide since user already online");
            return true;
        }
        C0C8G c0c8g = this.j;
        if (c0c8g != null && c0c8g.Gh() != null && (this.j.Gh().LIZJ() || this.j.Gh().LIZ() || this.j.Gh().LJ())) {
            ALogger.e("voice_chat", "intercept guide since during request");
            return true;
        }
        if (((Integer) C0C7H.LJIIJ().LIZIZ).intValue() != 1 && ((Integer) C0C7H.LJIIJ().LIZIZ).intValue() != 2) {
            return false;
        }
        ALogger.e("voice_chat", "intercept guide since guest is not idle");
        return true;
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter
    /* renamed from: LJJJJL, reason: merged with bridge method [inline-methods] */
    public final void attachView(C0CCN c0ccn) {
        super.attachView((C0CB8) c0ccn);
        IMessageManager iMessageManager = this.mMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.LINK_MIC.getWsMethod(), this);
            this.mMessageManager.addMessageListener(MessageType.LINKER.getWsMethod(), this);
            this.mMessageManager.addMessageListener(MessageType.LINK_MIC_GUIDE_MESSAGE.getWsMethod(), this);
            this.mMessageManager.addMessageListener(MessageType.CONTROL.getWsMethod(), this);
            this.mMessageManager.addMessageListener(MessageType.LINK_MIC_ENLARGE_GUEST_MESSAGE.getWsMethod(), this);
        }
        this.i.observeForever("cmd_interact_state_change", this.l);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) throws JSONException {
        C0C62 c0c62LJFF;
        LinkerRemoveWaitingUserContent linkerRemoveWaitingUserContent;
        if (getViewInterface() == 0) {
            return;
        }
        if (iMessage instanceof ILinkMicGuideMessageBridge) {
            ILinkMicGuideMessageBridge iLinkMicGuideMessageBridge = (ILinkMicGuideMessageBridge) iMessage;
            if (iLinkMicGuideMessageBridge.getGuidelineType() == 0 && C0Q6X.LJIIIIZZ()) {
                if (!this.h) {
                    ALogger.e("voice_chat", "intercept guide since message too often");
                    return;
                }
                C0C62 c0c62 = this.g;
                if (c0c62 != null && c0c62.Ka().getValue().booleanValue()) {
                    ALogger.e("voice_chat", "intercept guide since in ktv mode");
                    return;
                }
                if (LJJJJLI()) {
                    return;
                }
                if (iLinkMicGuideMessageBridge.getAnchorGuideInfo() != null && iLinkMicGuideMessageBridge.getAnchorGuideInfo().getInfoItems() != null && iLinkMicGuideMessageBridge.getAnchorGuideInfo().getInfoItems().size() == 3) {
                    if (((C0CCN) getViewInterface()).wd(iLinkMicGuideMessageBridge.getAudienceLimit(), iLinkMicGuideMessageBridge.getAnchorGuideInfo())) {
                        this.h = false;
                        ((InterfaceC918970Zue) Observable.timer(C0Q6X.LIZ().LIZJ, TimeUnit.SECONDS).as(autoDispose())).LIZ(new AConsumerS94S0100000_6(this, 288));
                        return;
                    }
                    return;
                }
                ALogger.e("voice_chat", "intercept guide since message not complete");
                return;
            }
            return;
        }
        if (iMessage instanceof ILinkMicMessageBridge) {
            ILinkMicMessageBridge iLinkMicMessageBridge = (ILinkMicMessageBridge) iMessage;
            long messageId = iLinkMicMessageBridge.getMessageId();
            int type = (int) iLinkMicMessageBridge.getType();
            if (type != 10 && type != 11) {
                if (type != 13) {
                    if (type != 16) {
                        return;
                    }
                } else {
                    C0CB7.LIZIZ(iLinkMicMessageBridge.getReplyType(), messageId);
                    InteractLinkFullLinkMonitor.LJJIJIL((ILinkMicMessage) iLinkMicMessageBridge.castTo(ILinkMicMessage.class));
                    TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                    ILinkMicMessage iLinkMicMessage = (ILinkMicMessage) iLinkMicMessageBridge.castTo(ILinkMicMessage.class);
                    talkRoomBusinessFullLinkMonitor.getClass();
                    TalkRoomBusinessFullLinkMonitor.LJLI(iLinkMicMessage);
                    if (((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().isTalkRoomAdmin() && iLinkMicMessageBridge.getReplyType() != 1) {
                        if (!TextUtils.isEmpty(iLinkMicMessageBridge.getReplyPrompts())) {
                            ToastUtil.centerToast(iLinkMicMessageBridge.getReplyPrompts());
                            return;
                        } else {
                            ToastUtil.centerToast(R.string.__res_0x7f11a1d8);
                            return;
                        }
                    }
                    return;
                }
            }
            if (C0Q6X.LJFF() && iLinkMicMessageBridge.getToUserId().equals(((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUserIdStr())) {
                if (iLinkMicMessageBridge.getType() == 10) {
                    if (!TextUtils.equals(String.valueOf(iLinkMicMessageBridge.getFromUserIdStr()), ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUserIdStr())) {
                        LinkSecurityManager.LIZIZ(iLinkMicMessageBridge.getToUserId(), iLinkMicMessageBridge.getAckMessage(), LinkSecurityManager.AckFromSource.VOICE_CHAT_SILENCE_MESSAGE);
                    }
                    C0CKM c0ckm = C0CKM.LJFF;
                    c0ckm.getClass();
                    C0CKM.LJIIL(c0ckm);
                    ((C0CCN) getViewInterface()).LJIL(2);
                    return;
                }
                if (iLinkMicMessageBridge.getType() == 11) {
                    ((C0CCN) getViewInterface()).LJIL(0);
                    return;
                } else {
                    if (iLinkMicMessageBridge.getType() == 16) {
                        ((C0CCN) getViewInterface()).LJIL(3);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (iMessage instanceof ILinkerMessageBridge) {
            ILinkerMessageBridge iLinkerMessageBridge = (ILinkerMessageBridge) iMessage;
            int type2 = (int) iLinkerMessageBridge.getType();
            if (type2 != 12) {
                if (type2 != 56) {
                    if (type2 != 70) {
                        if (type2 != 36) {
                            if (type2 == 37) {
                                ((C0CCN) getViewInterface()).N3(iLinkerMessageBridge);
                                return;
                            }
                            return;
                        }
                        ((C0CCN) getViewInterface()).wf(iLinkerMessageBridge);
                        return;
                    }
                    ((C0CCN) getViewInterface()).yh(iLinkerMessageBridge);
                    return;
                }
                if (((Integer) C0C7H.LJIIJ().LIZIZ).intValue() == 1) {
                    IVoiceChatGuestService.Companion.getClass();
                    if (C313820CBt.LIZ() != null) {
                        C313820CBt.LIZ().cancelApply(null, true, "leave_from_remove_apply_msg");
                    }
                    if (iMessage != null && (linkerRemoveWaitingUserContent = ((ILinkerMessageBridge) iMessage).getLinkerRemoveWaitingUserContent()) != null && linkerRemoveWaitingUserContent.getWaitingUserToast() != null) {
                        ToastUtil.centerToast(linkerRemoveWaitingUserContent.getWaitingUserToast());
                        return;
                    }
                    return;
                }
                return;
            }
            if (!C0Q6X.LJFF() && iLinkerMessageBridge.getMUpdateUser().isSilenceStatusUpdate() && iLinkerMessageBridge.getMUpdateUser() != null && Objects.equals(iLinkerMessageBridge.getMUpdateUser().getToUserIdString(), ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUserIdStr())) {
                if (!Objects.equals(iLinkerMessageBridge.getMUpdateUser().getFromUserIdString(), iLinkerMessageBridge.getMUpdateUser().getToUserIdString())) {
                    int silenceStatus = iLinkerMessageBridge.getMUpdateUser().getSilenceStatus();
                    if (silenceStatus == 2) {
                        LinkSecurityManager.LIZIZ(iLinkerMessageBridge.getMUpdateUser().getToUserIdString(), iLinkerMessageBridge.getMUpdateUser().getAckMessage(), LinkSecurityManager.AckFromSource.VOICE_CHAT_SILENCE_MESSAGE);
                    }
                    ((C0CCN) getViewInterface()).LJIL(silenceStatus);
                    return;
                }
                return;
            }
            return;
        }
        if (iMessage instanceof ILinkmicEnlargeGuestMessage) {
            ILinkmicEnlargeGuestMessage iLinkmicEnlargeGuestMessage = (ILinkmicEnlargeGuestMessage) iMessage;
            if (iLinkmicEnlargeGuestMessage.getTurn_on_content() != null) {
                this.e = iLinkmicEnlargeGuestMessage.getTurn_on_content().getSource();
                C0C62 c0c62LJFF2 = C309360Bxj.LJFF();
                if (c0c62LJFF2 != null && c0c62LJFF2.LJIJ() != null) {
                    c0c62LJFF2.LJIJ().getValue().Zk1(13);
                }
            }
            if (iLinkmicEnlargeGuestMessage.getTurn_off_content() != null && (c0c62LJFF = C309360Bxj.LJFF()) != null && c0c62LJFF.LJIJ() != null) {
                c0c62LJFF.LJIJ().getValue().cl1(13);
            }
        }
    }

    public C0CB8(IRoom iRoom, DataCenter dataCenter, C0C62 c0c62, C0C8G c0c8g) {
        new HashSet();
        this.k = new CompositeDisposable();
        BusinessDegradeStrategy degradeStrategy = BusinessDegradeStrategy.getDegradeStrategy("ktv_pre_linkmic_warning");
        this.l = new AObserverS239S0100000_6(this, 2);
        this.f = iRoom;
        this.i = dataCenter;
        this.g = c0c62;
        this.j = c0c8g;
        ((IInteractService) ServiceManager.getService(IInteractService.class)).addBusinessDegradeStrategy(degradeStrategy);
        if (iRoom != null && iRoom.getLinkerDetail() != null) {
            this.e = (int) iRoom.getLinkerDetail().getEnlargeGuestTurnOnSource();
        }
    }
}
