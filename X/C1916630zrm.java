package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zrm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1916630zrm {

    @SerializedName("constant_pool")
    public final List<C087Z> LIZ;

    @SerializedName("enabled")
    public final boolean LIZIZ;

    @SerializedName("encode_version")
    public final int LIZJ;

    @SerializedName("version")
    public String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1916630zrm)) {
            return false;
        }
        C1916630zrm c1916630zrm = (C1916630zrm) obj;
        return Intrinsics.areEqual(this.LIZ, c1916630zrm.LIZ) && this.LIZIZ == c1916630zrm.LIZIZ && this.LIZJ == c1916630zrm.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1916630zrm.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ) * 31;
        String str = this.LIZLLL;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DitoCompressInfo(constantPool=");
        sb.append(this.LIZ);
        sb.append(", enabled=");
        sb.append(this.LIZIZ);
        sb.append(", encodeVersion=");
        sb.append(this.LIZJ);
        sb.append(", version=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C087Z> LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public C1916630zrm() {
        this(CollectionsKt__CollectionsKt.emptyList(), false, 0, null);
    }

    public C1916630zrm(List<C087Z> constantPool, boolean z, int i, String str) {
        Intrinsics.checkNotNullParameter(constantPool, "constantPool");
        this.LIZ = constantPool;
        this.LIZIZ = z;
        this.LIZJ = i;
        this.LIZLLL = str;
    }
}
