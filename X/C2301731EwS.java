package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EwS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301731EwS {
    public final C2226908hE LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2301731EwS)) {
            return false;
        }
        C2301731EwS c2301731EwS = (C2301731EwS) obj;
        return Intrinsics.areEqual(this.LIZ, c2301731EwS.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2301731EwS.LIZIZ);
    }

    public final int hashCode() {
        C2226908hE c2226908hE = this.LIZ;
        int iHashCode = (c2226908hE == null ? 0 : c2226908hE.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SimpleUser(avatarUrl=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2301731EwS(C2226908hE c2226908hE, String str) {
        this.LIZ = c2226908hE;
        this.LIZIZ = str;
    }
}
