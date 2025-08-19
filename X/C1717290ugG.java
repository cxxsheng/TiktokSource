package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.ReadSendStateKey;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ugG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1717290ugG {
    public final ReadSendStateKey LIZ;
    public final Message LIZIZ;
    public final C1717300ugH LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1717290ugG() {
        this((ReadSendStateKey) null, (Message) (0 == true ? 1 : 0), 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1717290ugG)) {
            return false;
        }
        C1717290ugG c1717290ugG = (C1717290ugG) obj;
        return this.LIZ == c1717290ugG.LIZ && Intrinsics.areEqual(this.LIZIZ, c1717290ugG.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1717290ugG.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Message message = this.LIZIZ;
        return ((iHashCode + (message == null ? 0 : message.hashCode())) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReadSendStatusUIState(status=");
        sb.append(this.LIZ);
        sb.append(", message=");
        sb.append(this.LIZIZ);
        sb.append(", extraInfo=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1717290ugG(ReadSendStateKey readSendStateKey, Message message, int i) {
        this((i & 1) != 0 ? ReadSendStateKey.IDLE : readSendStateKey, (i & 2) != 0 ? null : message, (i & 4) != 0 ? new C1717300ugH((String) null, 3) : null);
    }

    public C1717290ugG(ReadSendStateKey status, Message message, C1717300ugH extraInfo) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        this.LIZ = status;
        this.LIZIZ = message;
        this.LIZJ = extraInfo;
    }
}
