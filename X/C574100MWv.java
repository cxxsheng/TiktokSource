package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MWv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C574100MWv {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C574100MWv)) {
            return false;
        }
        C574100MWv c574100MWv = (C574100MWv) obj;
        return Intrinsics.areEqual(this.LIZ, c574100MWv.LIZ) && this.LIZIZ == c574100MWv.LIZIZ && this.LIZJ == c574100MWv.LIZJ && Intrinsics.areEqual(this.LIZLLL, c574100MWv.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        String str = this.LIZLLL;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImUpdateCollectCardMsgEvent(msgId=");
        sb.append(this.LIZ);
        sb.append(", aweType=");
        sb.append(this.LIZIZ);
        sb.append(", toStatus=");
        sb.append(this.LIZJ);
        sb.append(", schema=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C574100MWv(String msgId, int i, int i2, String str) {
        Intrinsics.checkNotNullParameter(msgId, "msgId");
        this.LIZ = msgId;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = str;
    }
}
