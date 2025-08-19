package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdk.message.model.VisibilityRangeChangeMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.067d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C15974067d extends RoomRecyclableWidget implements OnMessageListener, Observer<KVData> {
    public IMessageManager a;
    public final List<Integer> b = CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(MessageType.VISIBILITY_RANGE_CHANGE_MESSAGE.getIntType()));

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        IMessageManager iMessageManager = this.a;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        DataCenter dataCenter = this.dataCenter;
        IMessageManager iMessageManager = null;
        if (dataCenter != null) {
            iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null);
        }
        this.a = iMessageManager;
        if (iMessageManager != null) {
            Iterator<T> it = this.b.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                IMessageManager iMessageManager2 = this.a;
                if (iMessageManager2 != null) {
                    iMessageManager2.addMessageListener(iIntValue, this);
                }
            }
            return;
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.observe("data_message_manager", this);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        DataCenter dataCenter;
        Room room;
        Integer numValueOf;
        if ((iMessage instanceof VisibilityRangeChangeMessage) && (dataCenter = this.dataCenter) != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null) {
            Long l = ((VisibilityRangeChangeMessage) iMessage).a;
            if (l != null) {
                numValueOf = Integer.valueOf((int) l.longValue());
            } else {
                numValueOf = null;
            }
            Intrinsics.checkNotNull(numValueOf);
            room.visibilityRange = numValueOf.intValue();
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        IMessageManager iMessageManager;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == -1434292000 && key.equals("data_message_manager") && (iMessageManager = (IMessageManager) kVData.getData()) != null) {
            this.a = iMessageManager;
            Iterator<T> it = this.b.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                IMessageManager iMessageManager2 = this.a;
                if (iMessageManager2 != null) {
                    iMessageManager2.addMessageListener(iIntValue, this);
                }
            }
        }
    }
}
