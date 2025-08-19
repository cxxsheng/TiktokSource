package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10eJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19337610eJ {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public /* synthetic */ C19337610eJ() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19337610eJ)) {
            return false;
        }
        C19337610eJ c19337610eJ = (C19337610eJ) obj;
        return Intrinsics.areEqual(this.LIZ, c19337610eJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19337610eJ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19337610eJ.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecUserBigCardImpressionEvent(awemeUniqueKey=");
        sb.append(this.LIZ);
        sb.append(", uid=");
        sb.append(this.LIZIZ);
        sb.append(", eventType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19337610eJ(String awemeUniqueKey, String str, String str2) {
        Intrinsics.checkNotNullParameter(awemeUniqueKey, "awemeUniqueKey");
        this.LIZ = awemeUniqueKey;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
