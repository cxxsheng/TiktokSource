package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06ur, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1801806ur extends RoomRecyclableWidget implements OnMessageListener {
    public IMessageManager a;
    public C1802006ut b;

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
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        this.b = new C1802006ut(dataCenter);
        IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager", (String) null);
        this.a = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(1002, this);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        int intType;
        Integer numLIZ;
        if (iMessage != null && 1001 <= (intType = iMessage.getIntType()) && intType < 2001 && (numLIZ = C922900a0z.LIZ(iMessage)) != null) {
            int iIntValue = numLIZ.intValue();
            C1802006ut c1802006ut = this.b;
            if (c1802006ut != null) {
                c1802006ut.LIZ(iIntValue);
            }
            if (iIntValue == 10) {
                C1867007Cv.LJ(this.dataCenter, true);
                C1803506v8.LIZIZ(this.dataCenter);
            }
        }
    }
}
