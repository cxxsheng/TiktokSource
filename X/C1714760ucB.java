package X;

import Y.ACallableS127S0200000_34;
import com.bytedance.im.core.model.IMessageObserver;
import com.bytedance.im.core.model.LocalPropertyItem;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.model.SendMsgMetrics;
import com.ss.android.ugc.aweme.im.abtest.RealTimeUpdateSetting;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.realtimeupdate.MsgCardCheckAndUpdateHelper;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ucB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1714760ucB implements IMessageObserver {
    public final /* synthetic */ MsgCardCheckAndUpdateHelper a;

    @Override // com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onAddMessage(int i, Message message) {
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onDelMessage(Message message) {
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onGetFirstStrangerMessage(List list, int i, ReceiveMsgExtra receiveMsgExtra) {
        IMessageObserver.CC.$default$onGetFirstStrangerMessage(this, list, i, receiveMsgExtra);
    }

    @Override // com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onGetMessage(List<Message> list, int i, ReceiveMsgExtra receiveMsgExtra) {
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onGetModifyPropertyMsg(Message message, Map<String, List<LocalPropertyItem>> map, Map<String, List<LocalPropertyItem>> map2) {
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onLoadFrom(String str) {
        IMessageObserver.CC.$default$onLoadFrom(this, str);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onLoadMsgByIndexV2(List list) {
        IMessageObserver.CC.$default$onLoadMsgByIndexV2(this, list);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onLoadNewer(List<Message> list, boolean z) {
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onLoadOlder(List<Message> list, boolean z) {
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onMinIndexUpdated() {
        IMessageObserver.CC.$default$onMinIndexUpdated(this);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onRecallMessage(Message message) {
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onRegisterStickObserver(List<Message> list) {
    }

    @Override // com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onSendMessage(int i, Message message, SendMsgMetrics sendMsgMetrics) {
    }

    @Override // com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onSendMessageAsyncResp(Message message, boolean z) {
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onSendModifyPropertyMsg(int i, ModifyMsgPropertyMsg modifyMsgPropertyMsg) {
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onUpdateMessage(List<Message> list, int i) {
    }

    public C1714760ucB(MsgCardCheckAndUpdateHelper msgCardCheckAndUpdateHelper) {
        this.a = msgCardCheckAndUpdateHelper;
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onClearMessage(String conversationId, boolean z) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onQueryMessage(List<Message> list, int i, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (RealTimeUpdateSetting.LIZ()) {
            MsgCardCheckAndUpdateHelper msgCardCheckAndUpdateHelper = this.a;
            msgCardCheckAndUpdateHelper.getClass();
            ImTask.callInBackground("MsgCardCheckAndUpdateHelper_handleMessageQueryAsync", new ACallableS127S0200000_34(msgCardCheckAndUpdateHelper, list, 0));
        }
    }
}
