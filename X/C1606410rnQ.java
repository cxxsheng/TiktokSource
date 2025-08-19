package X;

import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.message.ILiveMessage;
import com.bytedance.android.livesdk.config.LIVE_ROOM_MESSAGE_FILTER_OTHER_ROOM;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interceptor.IInterceptorWithName;

/* renamed from: X.0rnQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1606410rnQ implements IInterceptorWithName {
    public long a;
    public final long b;

    @Override // com.ss.ugc.live.sdk.message.interceptor.IInterceptorWithName
    public final String getName() {
        return "RoomIdCheck";
    }

    public C1606410rnQ(long j) {
        this.a = j;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IInterceptor
    public final boolean onMessage(IMessage iMessage) {
        ICommonMessageData baseMessage;
        if (!(iMessage instanceof AbstractC1602990rhu)) {
            if (!(iMessage instanceof ILiveMessage)) {
                return false;
            }
            baseMessage = ((ILiveMessage) iMessage).getCommon();
        } else {
            baseMessage = ((AbstractC1602990rhu) iMessage).getBaseMessage();
        }
        if (baseMessage == null) {
            return true;
        }
        if (LIVE_ROOM_MESSAGE_FILTER_OTHER_ROOM.INSTANCE.getValue().booleanValue()) {
            if (iMessage.isGlobalMessage()) {
                return false;
            }
            if (iMessage instanceof C265080AKh) {
                ((AbstractC1602990rhu) iMessage).getBaseMessage().setRoomId(this.a);
                return false;
            }
            if (iMessage instanceof C0A6W) {
                ((AbstractC1602990rhu) iMessage).getBaseMessage().setRoomId(this.a);
                return false;
            }
            if (this.b > 0) {
                if (baseMessage.getRoomId() == this.a || baseMessage.getRoomId() == this.b) {
                    return false;
                }
                return true;
            }
            if (baseMessage.getRoomId() == this.a) {
                return false;
            }
            return true;
        }
        baseMessage.setRoomId(this.a);
        return false;
    }

    public C1606410rnQ(long j, long j2) {
        this.a = j;
        this.b = j2;
    }
}
