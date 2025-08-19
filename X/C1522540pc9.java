package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pc9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1522540pc9 {

    @SerializedName("rule")
    public final String LIZ;

    @SerializedName("pre_load_config")
    public final C1499250p0a[] LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1522540pc9)) {
            return false;
        }
        C1522540pc9 c1522540pc9 = (C1522540pc9) obj;
        return Intrinsics.areEqual(this.LIZ, c1522540pc9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1522540pc9.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C1499250p0a[] c1499250p0aArr = this.LIZIZ;
        return iHashCode + (c1499250p0aArr != null ? Arrays.hashCode(c1499250p0aArr) : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FullyPreloadEntity(rule=");
        sb.append(this.LIZ);
        sb.append(", preLoadConfig=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1499250p0a[] LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C1522540pc9() {
        this(null, null);
    }

    public C1522540pc9(String str, C1499250p0a[] c1499250p0aArr) {
        this.LIZ = str;
        this.LIZIZ = c1499250p0aArr;
    }
}
