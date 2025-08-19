package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0usf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1724980usf extends AbstractC575740MbJ {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1724980usf)) {
            return false;
        }
        C1724980usf c1724980usf = (C1724980usf) obj;
        return Intrinsics.areEqual(this.LIZ, c1724980usf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1724980usf.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterpriseCustomizedCardMsgContent(templates=");
        sb.append(this.LIZ);
        sb.append(", cardId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1724980usf() {
        this(null, null);
    }

    public C1724980usf(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
