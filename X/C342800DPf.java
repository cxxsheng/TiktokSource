package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DPf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C342800DPf {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C342800DPf)) {
            return false;
        }
        C342800DPf c342800DPf = (C342800DPf) obj;
        return Intrinsics.areEqual(this.LIZ, c342800DPf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c342800DPf.LIZIZ) && this.LIZJ == c342800DPf.LIZJ && Intrinsics.areEqual(this.LIZLLL, c342800DPf.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        long j = this.LIZJ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        String str = this.LIZLLL;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkuDetail(skuId=");
        sb.append(this.LIZ);
        sb.append(", specInfo=");
        sb.append(this.LIZIZ);
        sb.append(", count=");
        sb.append(this.LIZJ);
        sb.append(", skuChosenPrice=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C342800DPf(String str, String str2, int i) {
        long j;
        String str3 = (i & 2) != 0 ? "" : str2;
        if ((i & 4) != 0) {
            j = 1;
        } else {
            j = 0;
        }
        this(str, str3, j, null);
    }

    public C342800DPf(String skuId, String specInfo, long j, String str) {
        Intrinsics.checkNotNullParameter(skuId, "skuId");
        Intrinsics.checkNotNullParameter(specInfo, "specInfo");
        this.LIZ = skuId;
        this.LIZIZ = specInfo;
        this.LIZJ = j;
        this.LIZLLL = str;
    }
}
