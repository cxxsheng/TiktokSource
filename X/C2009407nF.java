package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07nF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2009407nF {

    @SerializedName("handleOverrideUrlScenes")
    public List<String> LIZ;

    @SerializedName("blockList")
    public List<C01I6> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2009407nF)) {
            return false;
        }
        C2009407nF c2009407nF = (C2009407nF) obj;
        return Intrinsics.areEqual(this.LIZ, c2009407nF.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2009407nF.LIZIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<C01I6> list2 = this.LIZIZ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SecLinkConfig(handleOverrideUrlScenes=");
        sb.append(this.LIZ);
        sb.append(", blockList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C01I6> LIZ() {
        return this.LIZIZ;
    }

    public C2009407nF() {
        this(null, null);
    }

    public C2009407nF(List<String> list, List<C01I6> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
