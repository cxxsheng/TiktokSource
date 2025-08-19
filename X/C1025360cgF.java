package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cgF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1025360cgF {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1025360cgF)) {
            return false;
        }
        C1025360cgF c1025360cgF = (C1025360cgF) obj;
        return Intrinsics.areEqual(this.LIZ, c1025360cgF.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1025360cgF.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PitayaSnackResult(actionName=");
        sb.append(this.LIZ);
        sb.append(", traceId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1025360cgF(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
