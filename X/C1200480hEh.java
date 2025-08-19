package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hEh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1200480hEh {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1200480hEh)) {
            return false;
        }
        C1200480hEh c1200480hEh = (C1200480hEh) obj;
        return Intrinsics.areEqual(this.LIZ, c1200480hEh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1200480hEh.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiCopilotImageData(copilotLogoLight=");
        sb.append(this.LIZ);
        sb.append(", copilotLogoDark=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1200480hEh() {
        this(null, null);
    }

    public C1200480hEh(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
