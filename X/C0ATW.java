package X;

import com.bytedance.android.livesdk.message.model.OpenFollowInfo;
import com.bytedance.android.livesdk.message.model.OpenGameFollowStatusMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ATW, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ATW implements InterfaceC1466170o9E<C0ATZ>, OnMessageListener {
    public final IMessageManager a;
    public InterfaceC1466190o9G b;

    @Override // X.InterfaceC1466170o9E
    public final void release() {
        this.a.removeMessageListener(this);
    }

    public C0ATW(IMessageManager messageManager) {
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        this.a = messageManager;
    }

    @Override // X.InterfaceC1466170o9E
    public final void LIZ(InterfaceC1466190o9G queue) {
        Intrinsics.checkNotNullParameter(queue, "queue");
        this.b = queue;
        this.a.addMessageListener(MessageType.OPEN_GAME_FOLLOW_STATUS_MESSAGE.getIntType(), this);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage message) {
        C1472630oJe c1472630oJe;
        Intrinsics.checkNotNullParameter(message, "message");
        if (message instanceof OpenGameFollowStatusMessage) {
            List<OpenFollowInfo> list = ((OpenGameFollowStatusMessage) message).a;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (OpenFollowInfo openFollowInfo : list) {
                if (!openFollowInfo.a.isEmpty()) {
                    c1472630oJe = new C1472630oJe(openFollowInfo.d, openFollowInfo.b, openFollowInfo.c, String.valueOf(openFollowInfo.e), openFollowInfo.a);
                } else {
                    c1472630oJe = new C1472630oJe(openFollowInfo.d, openFollowInfo.b, openFollowInfo.c, String.valueOf(openFollowInfo.e), openFollowInfo.a);
                }
                arrayList.add(c1472630oJe);
            }
            InterfaceC1466190o9G interfaceC1466190o9G = this.b;
            if (interfaceC1466190o9G != null) {
                interfaceC1466190o9G.LIZ(new C0ATZ(arrayList));
            }
        }
    }
}
