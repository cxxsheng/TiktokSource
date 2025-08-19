package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter;
import com.bytedance.android.livesdk.interactivity.medialink.contract.MediaMultiAnchorLinkContext;
import com.bytedance.android.livesdk.message.model.LinkMicSignalMessage;
import com.bytedance.android.livesdk.message.model.LinkerMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerLeaveContent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Id, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21048017Id extends WidgetPresenter<C17L9> implements OnMessageListener {
    public final MediaMultiAnchorLinkContext c;
    public Room d;

    public C21048017Id(MediaMultiAnchorLinkContext mediaMultiAnchorLinkContext) {
        this.c = mediaMultiAnchorLinkContext;
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter
    /* renamed from: LJJJJL, reason: merged with bridge method [inline-methods] */
    public final void attachView(C17L9 c17l9) {
        super.attachView((C21048017Id) c17l9);
        this.d = (Room) this.mDataCenter.get("data_room");
        IMessageManager iMessageManager = this.mMessageManager;
        iMessageManager.addMessageListener(MessageType.LINKER.getIntType(), this);
        iMessageManager.addMessageListener(MessageType.LINK_MIC_SIGNAL.getIntType(), this);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        C0CIQ linkMicSignal;
        C17L9 c17l9;
        C17L9 c17l92;
        LinkerLeaveContent linkerLeaveContent;
        String ownerUserIdString;
        C17L9 c17l93;
        if (iMessage == null) {
            return;
        }
        if (iMessage instanceof LinkerMessage) {
            LinkerMessage linkerMessage = (LinkerMessage) iMessage;
            int i = linkerMessage.mScene;
            if (i != 7 && i != 2) {
                return;
            }
            int i2 = linkerMessage.mType;
            if (i2 != 2) {
                if (i2 != 6) {
                    if (i2 == 7 && (linkerLeaveContent = linkerMessage.mLeave) != null) {
                        String userIdStr = linkerLeaveContent.getUserIdStr();
                        Room room = this.d;
                        if (room != null) {
                            ownerUserIdString = room.getOwnerUserIdString();
                        } else {
                            ownerUserIdString = null;
                        }
                        if (Intrinsics.areEqual(userIdStr, ownerUserIdString) && (c17l93 = (C17L9) getViewInterface()) != null) {
                            c17l93.pL("receive_link_message_7", false);
                        }
                    }
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("audience reset channelId ");
                    sb.append(linkerMessage.mLinkerId);
                    ALogger.w("MediaLinkTracer", StringBuilderCache.release(sb));
                    MediaMultiAnchorLinkContext mediaMultiAnchorLinkContext = this.c;
                    if (mediaMultiAnchorLinkContext != null) {
                        mediaMultiAnchorLinkContext.Zk1(linkerMessage.mLinkerId);
                    }
                }
            } else {
                long j = linkerMessage.mLinkerId;
                MediaMultiAnchorLinkContext.o.getClass();
                if (j == C20893716ii.LIZ() && (c17l92 = (C17L9) getViewInterface()) != null) {
                    c17l92.pL("receive_link_message_2", false);
                }
            }
        }
        if (!(iMessage instanceof LinkMicSignalMessage) || (linkMicSignal = ((LinkMicSignalMessage) iMessage).getLinkMicSignal()) == null) {
            return;
        }
        try {
            String str = linkMicSignal.LJI;
            if (str == null) {
                str = linkMicSignal.LJFF;
            }
            int i3 = linkMicSignal.LJIIIIZZ;
            if (i3 == 100101) {
                C17L9 c17l94 = (C17L9) getViewInterface();
                if (c17l94 != null) {
                    c17l94.LLLZLL(str, true);
                    return;
                }
                return;
            }
            if (i3 == 100102 && (c17l9 = (C17L9) getViewInterface()) != null) {
                c17l9.LLLZLL(str, false);
            }
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.med2.w.pre.med43", "ome", "java/lang/NumberFormatException", ProfileManager.VERSION);
        }
    }
}
