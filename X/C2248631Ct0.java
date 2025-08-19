package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ct0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2248631Ct0 {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2248631Ct0)) {
            return false;
        }
        C2248631Ct0 c2248631Ct0 = (C2248631Ct0) obj;
        return Intrinsics.areEqual(this.LIZ, c2248631Ct0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2248631Ct0.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NetSendInfo(msgId=");
        sb.append(this.LIZ);
        sb.append(", conversationId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2248631Ct0(String msgId, String str) {
        Intrinsics.checkNotNullParameter(msgId, "msgId");
        this.LIZ = msgId;
        this.LIZIZ = str;
    }
}
