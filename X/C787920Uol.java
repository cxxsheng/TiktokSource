package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uol, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C787920Uol {

    @SerializedName("enable_pre_decode")
    public final Boolean LIZ;

    @SerializedName("append_queries")
    public final C993130bqG[] LIZIZ;

    @SerializedName("schema_list")
    public final String[] LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C787920Uol)) {
            return false;
        }
        C787920Uol c787920Uol = (C787920Uol) obj;
        return Intrinsics.areEqual(this.LIZ, c787920Uol.LIZ) && Intrinsics.areEqual(this.LIZIZ, c787920Uol.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c787920Uol.LIZJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        C993130bqG[] c993130bqGArr = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c993130bqGArr == null ? 0 : Arrays.hashCode(c993130bqGArr))) * 31;
        String[] strArr = this.LIZJ;
        return iHashCode2 + (strArr != null ? Arrays.hashCode(strArr) : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GrouponDiamondLynxDecodeOptConfig(enablePreDecode=");
        sb.append(this.LIZ);
        sb.append(", appendQueries=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(", schemaList=");
        sb.append(Arrays.toString(this.LIZJ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C993130bqG[] LIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZ;
    }

    public final String[] LIZJ() {
        return this.LIZJ;
    }

    public C787920Uol() {
        this(Boolean.FALSE, null, null);
    }

    public C787920Uol(Boolean bool, C993130bqG[] c993130bqGArr, String[] strArr) {
        this.LIZ = bool;
        this.LIZIZ = c993130bqGArr;
        this.LIZJ = strArr;
    }
}
