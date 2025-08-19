package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s97, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1619860s97 {

    @SerializedName("version")
    public final String LIZ;

    @SerializedName("factors")
    public final List<C1619810s92> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1619860s97)) {
            return false;
        }
        C1619860s97 c1619860s97 = (C1619860s97) obj;
        return Intrinsics.areEqual(this.LIZ, c1619860s97.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1619860s97.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        List<C1619810s92> list = this.LIZIZ;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloudFactorData(version=");
        sb.append(this.LIZ);
        sb.append(", factors=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C1619810s92> LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1619860s97(String version, List<? extends C1619810s92> list) {
        Intrinsics.checkNotNullParameter(version, "version");
        this.LIZ = version;
        this.LIZIZ = list;
    }
}
