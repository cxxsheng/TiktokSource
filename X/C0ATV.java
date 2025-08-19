package X;

import com.bytedance.android.livesdk.message.model.OpenCommentInfo;
import com.bytedance.android.livesdk.message.model.OpenGameCommentMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ATV, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ATV implements InterfaceC1466170o9E<C267350ATa>, OnMessageListener {
    public final IMessageManager a;
    public InterfaceC1466190o9G b;

    @Override // X.InterfaceC1466170o9E
    public final void release() {
        this.a.removeMessageListener(this);
    }

    public C0ATV(IMessageManager messageManager) {
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        this.a = messageManager;
    }

    @Override // X.InterfaceC1466170o9E
    public final void LIZ(InterfaceC1466190o9G queue) {
        Intrinsics.checkNotNullParameter(queue, "queue");
        this.b = queue;
        this.a.addMessageListener(MessageType.OPEN_GAME_COMMENT_MESSAGE.getIntType(), this);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage message) {
        C1472620oJd c1472620oJd;
        Intrinsics.checkNotNullParameter(message, "message");
        if (message instanceof OpenGameCommentMessage) {
            List<OpenCommentInfo> list = ((OpenGameCommentMessage) message).a;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (OpenCommentInfo openCommentInfo : list) {
                if (!openCommentInfo.a.isEmpty()) {
                    c1472620oJd = new C1472620oJd(openCommentInfo.a, openCommentInfo.b, openCommentInfo.c, openCommentInfo.d, String.valueOf(openCommentInfo.e));
                } else {
                    c1472620oJd = new C1472620oJd(openCommentInfo.a, openCommentInfo.b, openCommentInfo.c, openCommentInfo.d, String.valueOf(openCommentInfo.e));
                }
                arrayList.add(c1472620oJd);
            }
            InterfaceC1466190o9G interfaceC1466190o9G = this.b;
            if (interfaceC1466190o9G != null) {
                interfaceC1466190o9G.LIZ(new C267350ATa(arrayList));
            }
        }
    }
}
