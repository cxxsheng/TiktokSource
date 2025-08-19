package X;

import Y.AConsumerS94S0100000_6;
import Y.AObserverS239S0100000_6;
import android.text.TextUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage;
import com.bytedance.android.live.liveinteract.plantform.linksecurity.LinkSecurityManager;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.BusinessDegradeStrategy;
import com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.message.model.LinkMicGuideMessage;
import com.bytedance.android.livesdk.message.model.VoiceLiveThemeMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerRemoveWaitingUserContent;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;

/* renamed from: X.0CBA, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CBA extends WidgetPresenter<C0CCH> implements OnMessageListener {
    public boolean d;
    public final IRoom e;
    public final C0C62 f;
    public final DataCenter h;
    public final C0C8G i;
    public final AObserverS239S0100000_6 l;
    public int c = CameraPositionSearchWaitTime.DEFAULT;
    public boolean g = true;
    public final HashSet<Long> j = new HashSet<>();
    public final CompositeDisposable k = new CompositeDisposable();

    public final String LJJJJLI() {
        return ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
    }

    public final InterfaceC313400CAd LJJJJLL() {
        if (getViewInterface() != 0 && ((C0CCH) getViewInterface()).B1() != null) {
            return ((C0CCH) getViewInterface()).B1();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter, X.C06GX
    public final void detachView() {
        this.h.removeObserver("cmd_interact_state_change", this.l);
        this.k.dispose();
        super.detachView();
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter
    /* renamed from: LJJJJL, reason: merged with bridge method [inline-methods] */
    public final void attachView(C0CCH c0cch) {
        super.attachView((C0CBA) c0cch);
        IMessageManager iMessageManager = this.mMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.LINK_MIC.getIntType(), this);
            this.mMessageManager.addMessageListener(MessageType.LINKER.getIntType(), this);
            this.mMessageManager.addMessageListener(MessageType.LINK_MIC_GUIDE_MESSAGE.getIntType(), this);
            this.mMessageManager.addMessageListener(MessageType.CONTROL.getIntType(), this);
            this.mMessageManager.addMessageListener(MessageType.LINK_MIC_ENLARGE_GUEST_MESSAGE.getIntType(), this);
            this.mMessageManager.addMessageListener(MessageType.VOICE_LIVE_THEME_MESSAGE.getIntType(), this);
        }
        this.h.observeForever("cmd_interact_state_change", this.l);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) throws JSONException {
        LinkerRemoveWaitingUserContent linkerRemoveWaitingUserContent;
        List<LinkMicGuideMessage.AnchorGuideInfoItem> list;
        if (getViewInterface() == 0) {
            return;
        }
        if (iMessage instanceof LinkMicGuideMessage) {
            LinkMicGuideMessage linkMicGuideMessage = (LinkMicGuideMessage) iMessage;
            if (linkMicGuideMessage.guidelineType == 0 && C0Q6X.LJIIIIZZ()) {
                if (!this.g) {
                    ALogger.e("voice_chat", "intercept guide since message too often");
                    return;
                }
                C0C62 c0c62 = this.f;
                if (c0c62 != null && c0c62.Ka().getValue().booleanValue()) {
                    ALogger.e("voice_chat", "intercept guide since in ktv mode");
                    return;
                }
                if (this.d) {
                    ALogger.d("voice_chat", "intercept guide since user already online");
                    return;
                }
                if (!this.i.Gh().LIZJ() && !this.i.Gh().LIZ() && !this.i.Gh().LJ()) {
                    if (((Integer) C0C7H.LJIIJ().LIZIZ).intValue() != 1 && ((Integer) C0C7H.LJIIJ().LIZIZ).intValue() != 2) {
                        LinkMicGuideMessage.AnchorGuideInfo anchorGuideInfo = linkMicGuideMessage.anchorGuideInfo;
                        if (anchorGuideInfo != null && (list = anchorGuideInfo.infoItems) != null && list.size() == 3) {
                            if (((C0CCH) getViewInterface()).LLILLL(linkMicGuideMessage.audienceLimit, linkMicGuideMessage.anchorGuideInfo)) {
                                this.g = false;
                                ((InterfaceC918970Zue) Observable.timer(C0Q6X.LIZ().LIZJ, TimeUnit.SECONDS).as(autoDispose())).LIZ(new AConsumerS94S0100000_6(this, 435));
                                return;
                            }
                            return;
                        }
                        ALogger.e("voice_chat", "intercept guide since message not complete");
                        return;
                    }
                    ALogger.e("voice_chat", "intercept guide since guest is not idle");
                    return;
                }
                ALogger.e("voice_chat", "intercept guide since during request");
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
            if (C0Q6X.LJFF() && TextUtils.equals(iLinkMicMessageBridge.getToUserId(), LJJJJLI())) {
                if (iLinkMicMessageBridge.getType() == 10) {
                    if (!TextUtils.equals(iLinkMicMessageBridge.getFromUserIdStr(), LJJJJLI())) {
                        LinkSecurityManager.LIZIZ(iLinkMicMessageBridge.getToUserId(), iLinkMicMessageBridge.getAckMessage(), LinkSecurityManager.AckFromSource.VOICE_CHAT_SILENCE_MESSAGE);
                    }
                    C0CKM c0ckm = C0CKM.LJFF;
                    c0ckm.getClass();
                    C0CKM.LJIIL(c0ckm);
                    ((C0CCH) getViewInterface()).LJIL(2);
                    return;
                }
                if (iLinkMicMessageBridge.getType() == 11) {
                    ((C0CCH) getViewInterface()).LJIL(0);
                    return;
                } else {
                    if (iLinkMicMessageBridge.getType() == 16) {
                        ((C0CCH) getViewInterface()).LJIL(3);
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
                if (type2 != 13) {
                    if (type2 == 56 && ((Integer) C0C7H.LJIIJ().LIZIZ).intValue() == 1) {
                        C0CC1.LJIIJJI.getClass();
                        if (C0CC0.LIZ() != null) {
                            C0CC0.LIZ().cancelApply(null, true, "leave_from_remove_apply_msg");
                        }
                        if (iMessage != null && (linkerRemoveWaitingUserContent = ((ILinkerMessageBridge) iMessage).getLinkerRemoveWaitingUserContent()) != null && linkerRemoveWaitingUserContent.getWaitingUserToast() != null) {
                            ToastUtil.centerToast(linkerRemoveWaitingUserContent.getWaitingUserToast());
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (getViewInterface() == 0) {
                    return;
                }
                ((C0CCH) getViewInterface()).LJLIIIL(iLinkerMessageBridge);
                return;
            }
            if (!C0Q6X.LJFF() && iLinkerMessageBridge.getMUpdateUser().isSilenceStatusUpdate() && iLinkerMessageBridge.getMUpdateUser() != null && TextUtils.equals(iLinkerMessageBridge.getMUpdateUser().getToUserIdString(), LJJJJLI())) {
                if (!TextUtils.equals(iLinkerMessageBridge.getMUpdateUser().getFromUserIdString(), iLinkerMessageBridge.getMUpdateUser().getToUserIdString())) {
                    int silenceStatus = iLinkerMessageBridge.getMUpdateUser().getSilenceStatus();
                    if (silenceStatus == 2) {
                        LinkSecurityManager.LIZIZ(iLinkerMessageBridge.getMUpdateUser().getToUserIdString(), iLinkerMessageBridge.getMUpdateUser().getAckMessage(), LinkSecurityManager.AckFromSource.VOICE_CHAT_SILENCE_MESSAGE);
                    }
                    ((C0CCH) getViewInterface()).LJIL(silenceStatus);
                    return;
                }
                return;
            }
            return;
        }
        if (iMessage instanceof VoiceLiveThemeMessage) {
            VoiceLiveThemeMessage voiceLiveThemeMessage = (VoiceLiveThemeMessage) iMessage;
            if (voiceLiveThemeMessage.voiceLiveTheme != null && voiceLiveThemeMessage.bgType == 1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IM, type:");
                sb.append(voiceLiveThemeMessage.bgType);
                sb.append(",theme:");
                sb.append(voiceLiveThemeMessage.voiceLiveTheme);
                ALogger.i("KtvRoomGuestPresenter", StringBuilderCache.release(sb));
                C0Q7B themeManager = ((IInteractService) ServiceManager.getService(IInteractService.class)).getThemeManager(false);
                if (themeManager != null) {
                    themeManager.LIZJ(voiceLiveThemeMessage.voiceLiveTheme, 1);
                }
            }
        }
    }

    public C0CBA(IRoom iRoom, DataCenter dataCenter, C0C62 c0c62, C0C8G c0c8g) {
        BusinessDegradeStrategy degradeStrategy = BusinessDegradeStrategy.getDegradeStrategy("ktv_pre_linkmic_warning");
        this.l = new AObserverS239S0100000_6(this, 12);
        this.e = iRoom;
        this.h = dataCenter;
        this.f = c0c62;
        this.i = c0c8g;
        ((IInteractService) ServiceManager.getService(IInteractService.class)).addBusinessDegradeStrategy(degradeStrategy);
    }
}
