package X;

import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.msg.replay.ReplayBufferConfig;
import java.util.HashMap;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rlZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1605260rlZ {
    public final LinkedList<IMessage> LIZ;
    public final HashMap<Integer, LinkedList<IMessage>> LIZIZ;
    public final HashMap<String, LinkedList<IMessage>> LIZJ;
    public final ReplayBufferConfig LIZLLL;

    public final void LIZ() {
        int size;
        int i = this.LIZLLL.LIZ;
        if (i != -1 && i > 0 && (size = this.LIZ.size() - this.LIZLLL.LIZ) > 0) {
            int i2 = 0;
            do {
                if (!this.LIZ.isEmpty()) {
                    IMessage removedMessage = this.LIZ.removeFirst();
                    HashMap<Integer, LinkedList<IMessage>> map = this.LIZIZ;
                    Intrinsics.checkNotNullExpressionValue(removedMessage, "removedMessage");
                    LinkedList<IMessage> linkedList = map.get(Integer.valueOf(removedMessage.getIntType()));
                    if (linkedList != null) {
                        linkedList.remove(removedMessage);
                    }
                    LinkedList<IMessage> linkedList2 = this.LIZJ.get(removedMessage.getMessageMethod());
                    if (linkedList2 != null) {
                        linkedList2.remove(removedMessage);
                    }
                }
                i2++;
            } while (i2 < size);
        }
    }

    public C1605260rlZ(ReplayBufferConfig replayBufferConfig) {
        Intrinsics.checkNotNullParameter(replayBufferConfig, "replayBufferConfig");
        this.LIZLLL = replayBufferConfig;
        this.LIZ = new LinkedList<>();
        this.LIZIZ = new HashMap<>();
        this.LIZJ = new HashMap<>();
    }
}
