package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Rg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1140104Rg {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1140104Rg)) {
            return false;
        }
        C1140104Rg c1140104Rg = (C1140104Rg) obj;
        return Intrinsics.areEqual(this.LIZ, c1140104Rg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1140104Rg.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShowFansClubGuideEvent(content=");
        sb.append(this.LIZ);
        sb.append(", source=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1140104Rg(String content, String str) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.LIZ = content;
        this.LIZIZ = str;
    }
}
