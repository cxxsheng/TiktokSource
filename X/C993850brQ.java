package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0brQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C993850brQ {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C993850brQ)) {
            return false;
        }
        C993850brQ c993850brQ = (C993850brQ) obj;
        return Intrinsics.areEqual(this.LIZ, c993850brQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c993850brQ.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyMobStruct(key=");
        sb.append(this.LIZ);
        sb.append(", value=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C993850brQ() {
        this("", "");
    }

    public C993850brQ(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ = key;
        this.LIZIZ = str;
    }
}
