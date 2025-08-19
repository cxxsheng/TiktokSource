package X;

import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.setting.NewCommonSlotOpt;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.msg.replay.IReplayMessageManager;
import java.util.Set;
import kotlin.collections.SetsKt__SetsJVMKt;

/* renamed from: X.05v2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1548105v2 implements OnMessageListener {
    public final boolean a = new SSettingKey<Boolean>() { // from class: X.05v6
        {
            Boolean bool = Boolean.TRUE;
        }
    }.getValue().booleanValue();
    public InterfaceC1528805rv b;
    public IMessageManager c;
    public C1560005wx d;

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        InterfaceC1528805rv interfaceC1528805rv = this.b;
        if (interfaceC1528805rv != null) {
            interfaceC1528805rv.onMessage((BaseLiveMessage) iMessage);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.05wx, X.0638] */
    public final void LIZ(InterfaceC1528805rv interfaceC1528805rv, IMessageManager iMessageManager) {
        IReplayMessageManager iReplayMessageManager;
        this.b = interfaceC1528805rv;
        if (iMessageManager != null) {
            if (this.a) {
                final Set of = SetsKt__SetsJVMKt.setOf(Integer.valueOf(MessageType.MEMBER.getIntType()));
                ?? r1 = new AnonymousClass0638(of) { // from class: X.05wx
                    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
                    public final void onMessage(IMessage iMessage) {
                        OnMessageListener onMessageListener = this;
                        if (onMessageListener != null) {
                            onMessageListener.onMessage(iMessage);
                        }
                    }
                };
                if ((iMessageManager instanceof IReplayMessageManager) && (iReplayMessageManager = (IReplayMessageManager) iMessageManager) != 0) {
                    iReplayMessageManager.LJI(r1);
                }
                this.d = r1;
            } else {
                iMessageManager.addMessageListener(MessageType.MEMBER.getIntType(), this);
            }
            iMessageManager.addMessageListener(MessageType.REMIND.getIntType(), this);
            iMessageManager.addMessageListener(MessageType.COMMON_TOAST.getIntType(), this);
            iMessageManager.addMessageListener(MessageType.FOLLOW_GUIDE.getIntType(), this);
            iMessageManager.addMessageListener(MessageType.SHOW_LINKED_ROOM_MESSAGE.getIntType(), this);
            iMessageManager.addMessageListener(MessageType.SHOW_VS_CAMERA_MESSAGE.getIntType(), this);
            iMessageManager.addMessageListener(MessageType.GUIDE_MESSAGE.getIntType(), this);
            iMessageManager.addMessageListener(MessageType.COMMON_GUIDE.getIntType(), this);
            iMessageManager.addMessageListener(MessageType.VS_SCHEDULE_MESSAGE.getIntType(), this);
            boolean z = LiveFlavorUtils.isDouyin;
            if (z) {
                iMessageManager.addMessageListener(MessageType.DOU_PLUS_MESSAGE.getIntType(), this);
                iMessageManager.addMessageListener(MessageType.ROOM_CHALLENGE_MESSAGE.getIntType(), this);
                iMessageManager.addMessageListener(MessageType.ROOM_HOTSPOT_MESSAGE.getIntType(), this);
            }
            iMessageManager.addMessageListener(MessageType.CEREMONY_MESSAGE.getIntType(), this);
            iMessageManager.addMessageListener(MessageType.RECOMMEND_USER_MESSAGE.getIntType(), this);
            iMessageManager.addMessageListener(MessageType.ROOM_AUTH_MESSAGE.getIntType(), this);
            if (z) {
                iMessageManager.addMessageListener(MessageType.COVER_MESSAGE.getIntType(), this);
            }
            iMessageManager.addMessageListener(MessageType.ROOM.getIntType(), this);
            iMessageManager.addMessageListener(MessageType.USER_SEQ.getIntType(), this);
            iMessageManager.addMessageListener(MessageType.STREAM_CONTROL_MESSAGE.getIntType(), this);
            iMessageManager.addMessageListener(MessageType.PULL_STREAM_CHANGE.getIntType(), this);
            iMessageManager.addMessageListener(MessageType.PULL_STREAM_UPDATE.getIntType(), this);
            iMessageManager.addMessageListener(MessageType.ADMIN_RECORD_MESSAGE.getIntType(), this);
            iMessageManager.addMessageListener(MessageType.ADMIN_RECORD_HANDLE_RESULT_MESSAGE.getIntType(), this);
            iMessageManager.addMessageListener(MessageType.GAME_CP_USER_DOWNLOAD_MESSAGE.getIntType(), this);
            iMessageManager.addMessageListener(MessageType.SKY_EYE_ANCHOR_SET_MESSAGE.getIntType(), this);
            iMessageManager.addMessageListener(MessageType.ROOM_UNION_LIVE_MESSAGE.getIntType(), this);
            iMessageManager.addMessageListener(MessageType.UNION_LIVE_NOTICE_MESSAGE.getIntType(), this);
            iMessageManager.addMessageListener(MessageType.ANCHOR_COMMON_DIALOG_MESSAGE.getIntType(), this);
            if (NewCommonSlotOpt.LIZ() && C669060Q6b.LIZ.getValue().booleanValue()) {
                iMessageManager.addMessageListener(MessageType.TOOLBAR_CONTROL_MESSAGE.getIntType(), this);
            }
        }
    }
}
