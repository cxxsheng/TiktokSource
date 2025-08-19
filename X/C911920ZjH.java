package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.ai.api.IAiService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdk.message.model.ChatMessage;
import com.bytedance.android.livesdk.message.model.RoomStatsMessage;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ZjH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C911920ZjH extends RoomRecyclableWidget implements OnMessageListener {
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager", (String) null);
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager", (String) null);
        if (iMessageManager != null) {
            iMessageManager.addMessageListener("WebcastChatMessage", this);
            iMessageManager.addMessageListener("WebcastRoomStatsMessage", this);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) throws JSONException {
        String messageMethod;
        RoomStatsMessage roomStatsMessage;
        IAiService iAiService;
        ChatMessage chatMessage;
        JSONObject jSONObject = new JSONObject();
        Object objValueOf = null;
        if (iMessage != null) {
            messageMethod = iMessage.getMessageMethod();
        } else {
            messageMethod = null;
        }
        if (Intrinsics.areEqual(messageMethod, "WebcastChatMessage")) {
            if (iMessage instanceof ChatMessage) {
                chatMessage = (ChatMessage) iMessage;
            } else {
                chatMessage = null;
            }
            JSONObject jSONObjectPutOpt = jSONObject.putOpt(PushMessageHelper.MESSAGE_TYPE, "ChatMessage");
            if (chatMessage != null) {
                objValueOf = chatMessage.getContent();
            }
            jSONObjectPutOpt.putOpt("message_content", objValueOf);
        } else if (Intrinsics.areEqual(messageMethod, "WebcastRoomStatsMessage")) {
            if (iMessage instanceof RoomStatsMessage) {
                roomStatsMessage = (RoomStatsMessage) iMessage;
            } else {
                roomStatsMessage = null;
            }
            JSONObject jSONObjectPutOpt2 = jSONObject.putOpt(PushMessageHelper.MESSAGE_TYPE, "RoomStatsMessage");
            if (roomStatsMessage != null) {
                objValueOf = Long.valueOf(roomStatsMessage.getDisplayValue());
            }
            jSONObjectPutOpt2.putOpt("user_count", objValueOf);
        }
        if (jSONObject.length() > 0 && (iAiService = (IAiService) ServiceManager.getService(IAiService.class)) != null) {
            iAiService.handleMessage(jSONObject);
        }
    }
}
