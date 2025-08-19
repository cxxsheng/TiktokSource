package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FuN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2325921FuN {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2325921FuN)) {
            return false;
        }
        C2325921FuN c2325921FuN = (C2325921FuN) obj;
        return Intrinsics.areEqual(this.LIZ, c2325921FuN.LIZ) && this.LIZIZ == c2325921FuN.LIZIZ && Intrinsics.areEqual(this.LIZJ, c2325921FuN.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2325921FuN.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31;
        String str = this.LIZLLL;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NetChatInfo(answerType=");
        sb.append(this.LIZ);
        sb.append(", dataFrom=");
        sb.append(this.LIZIZ);
        sb.append(", msgId=");
        sb.append(this.LIZJ);
        sb.append(", strategyType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2325921FuN(String answerType, int i, String msgId, String str) {
        Intrinsics.checkNotNullParameter(answerType, "answerType");
        Intrinsics.checkNotNullParameter(msgId, "msgId");
        this.LIZ = answerType;
        this.LIZIZ = i;
        this.LIZJ = msgId;
        this.LIZLLL = str;
    }
}
