package X;

import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter;
import com.bytedance.android.livesdk.interactivity.medialink.contract.MediaMultiAnchorLinkContext;
import com.bytedance.android.livesdk.message.linker.LinkerCloseContent;
import com.bytedance.android.livesdk.message.model.CrossRoomRTCInfoContent;
import com.bytedance.android.livesdk.message.model.LinkMicSignalMessage;
import com.bytedance.android.livesdk.message.model.LinkerMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.linker.MultiChannelInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;

/* renamed from: X.17If, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21048217If extends WidgetPresenter<InterfaceC21054617Kr> implements OnMessageListener {
    public final MediaMultiAnchorLinkContext c;

    public C21048217If(MediaMultiAnchorLinkContext mediaMultiAnchorLinkContext) {
        this.c = mediaMultiAnchorLinkContext;
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter
    /* renamed from: LJJJJL, reason: merged with bridge method [inline-methods] */
    public final void attachView(InterfaceC21054617Kr interfaceC21054617Kr) {
        super.attachView((C21048217If) interfaceC21054617Kr);
        this.mDataCenter.get("data_room");
        this.mMessageManager.addMessageListener(MessageType.LINKER.getIntType(), this);
        this.mMessageManager.addMessageListener(MessageType.LINK_MIC_SIGNAL.getIntType(), this);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        InterfaceC21054617Kr interfaceC21054617Kr;
        MultiChannelInfo multiChannelInfo;
        if (iMessage instanceof LinkerMessage) {
            LinkerMessage linkerMessage = (LinkerMessage) iMessage;
            if (linkerMessage.mScene != 17) {
                return;
            }
            int i = linkerMessage.mType;
            if (i != 2) {
                if (i != 13) {
                    if (i == 49) {
                        MediaMultiAnchorLinkContext mediaMultiAnchorLinkContext = this.c;
                        if (mediaMultiAnchorLinkContext != null) {
                            CrossRoomRTCInfoContent crossRoomRTCInfoContent = linkerMessage.crossRoomRTCInfoContent;
                            if (crossRoomRTCInfoContent != null) {
                                multiChannelInfo = crossRoomRTCInfoContent.multiChannelInfo;
                            } else {
                                multiChannelInfo = null;
                            }
                            C20893716ii c20893716ii = MediaMultiAnchorLinkContext.o;
                            mediaMultiAnchorLinkContext.al1(multiChannelInfo, false);
                        }
                        InterfaceC21054617Kr interfaceC21054617Kr2 = (InterfaceC21054617Kr) getViewInterface();
                        if (interfaceC21054617Kr2 != null) {
                            interfaceC21054617Kr2.b70();
                            return;
                        }
                        return;
                    }
                    return;
                }
                long j = linkerMessage.mLinkerId;
                MediaMultiAnchorLinkContext.o.getClass();
                if (j == C20893716ii.LIZ() && (interfaceC21054617Kr = (InterfaceC21054617Kr) getViewInterface()) != null) {
                    interfaceC21054617Kr.YE0("receive_link_message_13", false);
                    return;
                }
                return;
            }
            long j2 = linkerMessage.mLinkerId;
            MediaMultiAnchorLinkContext.o.getClass();
            if (j2 == C20893716ii.LIZ()) {
                LinkerCloseContent linkerCloseContent = linkerMessage.mClose;
                if (linkerCloseContent != null && linkerCloseContent.source == 1) {
                    return;
                }
                if (!C21047817Ib.LJ()) {
                    ToastUtil.centerToast(R.string.__res_0x7f11a5d2);
                }
                InterfaceC21054617Kr interfaceC21054617Kr3 = (InterfaceC21054617Kr) getViewInterface();
                if (interfaceC21054617Kr3 != null) {
                    interfaceC21054617Kr3.YE0("receive_link_message_2", false);
                    return;
                }
                return;
            }
            return;
        }
        if (iMessage instanceof LinkMicSignalMessage) {
            LinkMicSignalMessage linkMicSignalMessage = (LinkMicSignalMessage) iMessage;
            if (linkMicSignalMessage.getLinkMicSignal() == null) {
                return;
            }
            C0CIQ linkMicSignal = linkMicSignalMessage.getLinkMicSignal();
            try {
                int i2 = linkMicSignal.LJIIIIZZ;
                if (i2 == 100102) {
                    String str = linkMicSignal.LJI;
                    if (str == null) {
                        str = linkMicSignal.LJFF;
                    }
                    ((InterfaceC21054617Kr) getViewInterface()).LLLZLL(str, true);
                    return;
                }
                if (i2 == 100101) {
                    String str2 = linkMicSignal.LJI;
                    if (str2 == null) {
                        str2 = linkMicSignal.LJFF;
                    }
                    ((InterfaceC21054617Kr) getViewInterface()).LLLZLL(str2, false);
                }
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.med2.w.pre.med55", "ome", "java/lang/NumberFormatException", ProfileManager.VERSION);
            }
        }
    }
}
