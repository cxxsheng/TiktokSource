package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Hl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19517411Hl {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19517411Hl)) {
            return false;
        }
        C19517411Hl c19517411Hl = (C19517411Hl) obj;
        return Intrinsics.areEqual(this.LIZ, c19517411Hl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19517411Hl.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LifeAccountInfo(id=");
        sb.append(this.LIZ);
        sb.append(", authorType=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19517411Hl(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
