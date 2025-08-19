package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sdx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1638980sdx {
    public final String LIZ;
    public final String LIZIZ;
    public final Long LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1638980sdx)) {
            return false;
        }
        C1638980sdx c1638980sdx = (C1638980sdx) obj;
        return Intrinsics.areEqual(this.LIZ, c1638980sdx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1638980sdx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1638980sdx.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1638980sdx.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Long l = this.LIZJ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.LIZLLL;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextAssetInfo(placeHolderKey=");
        sb.append(this.LIZ);
        sb.append(", content=");
        sb.append(this.LIZIZ);
        sb.append(", fontSize=");
        sb.append(this.LIZJ);
        sb.append(", fontColor=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1638980sdx(String placeHolderKey, String content, Long l, String str) {
        Intrinsics.checkNotNullParameter(placeHolderKey, "placeHolderKey");
        Intrinsics.checkNotNullParameter(content, "content");
        this.LIZ = placeHolderKey;
        this.LIZIZ = content;
        this.LIZJ = l;
        this.LIZLLL = str;
    }
}
