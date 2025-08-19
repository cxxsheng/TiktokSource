package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01KX, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01KX {

    @SerializedName("species_placeholder")
    public List<String> LIZ;

    @SerializedName("hashtag_placeholder")
    public List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01KX)) {
            return false;
        }
        C01KX c01kx = (C01KX) obj;
        return Intrinsics.areEqual(this.LIZ, c01kx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01kx.LIZIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GrootUrlModel(speciesPlaceHolder=");
        sb.append(this.LIZ);
        sb.append(", hashTagPlaceHolder=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZ;
    }

    public C01KX() {
        this(null, null);
    }

    public C01KX(List<String> list, List<String> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
