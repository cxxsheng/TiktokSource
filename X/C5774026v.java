package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.026v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5774026v {

    @SerializedName("blackList")
    public final List<String> LIZ;

    @SerializedName("whiteList")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5774026v)) {
            return false;
        }
        C5774026v c5774026v = (C5774026v) obj;
        return Intrinsics.areEqual(this.LIZ, c5774026v.LIZ) && Intrinsics.areEqual(this.LIZIZ, c5774026v.LIZIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BridgeList(blackList=");
        sb.append(this.LIZ);
        sb.append(", whiteList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public C5774026v() {
        this(new ArrayList(), new ArrayList());
    }

    public C5774026v(List<String> list, List<String> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
