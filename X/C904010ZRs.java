package X;

import com.bytedance.android.livesdk.feedback.condition.trigger.base.TriggerId;
import com.bytedance.android.livesdk.message.model.FeedbackCardMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* renamed from: X.0ZRs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C904010ZRs extends C0ZS3<FeedbackCardMessage> implements OnMessageListener, Observer<KVData> {
    public final DataCenter c;
    public final List<Integer> d = CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(MessageType.FEEDBACK_CARD_MESSAGE.getIntType()));
    public final TriggerId e = TriggerId.RECEIVE_LIVE_ROOM_FEEDBACK_MSG;
    public IMessageManager f;

    @Override // X.C0ZS4
    public final TriggerId getId() {
        return this.e;
    }

    @Override // X.C0ZS3, X.C0ZS4
    public final void reset() {
        super.reset();
        IMessageManager iMessageManager = this.f;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
    }

    @Override // X.C0ZS3, X.C0ZS4
    public final void startObserve() {
        super.startObserve();
        DataCenter dataCenter = this.c;
        IMessageManager iMessageManager = null;
        if (dataCenter != null) {
            iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null);
        }
        this.f = iMessageManager;
        if (iMessageManager != null) {
            Iterator<T> it = this.d.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                IMessageManager iMessageManager2 = this.f;
                if (iMessageManager2 != null) {
                    iMessageManager2.addMessageListener(iIntValue, this);
                }
            }
            return;
        }
        DataCenter dataCenter2 = this.c;
        if (dataCenter2 != null) {
            dataCenter2.observe("data_message_manager", this);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (iMessage != null && (iMessage instanceof FeedbackCardMessage)) {
            LJ(iMessage);
        }
    }

    public C904010ZRs(DataCenter dataCenter) {
        this.c = dataCenter;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        IMessageManager iMessageManager;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == -1434292000 && key.equals("data_message_manager") && (iMessageManager = (IMessageManager) kVData.getData()) != null) {
            this.f = iMessageManager;
            Iterator<T> it = this.d.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                IMessageManager iMessageManager2 = this.f;
                if (iMessageManager2 != null) {
                    iMessageManager2.addMessageListener(iIntValue, this);
                }
            }
        }
    }
}
