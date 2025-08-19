package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01dg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C421301dg {

    @SerializedName("extension_entrance_config")
    public final List<Object> LIZ;

    @SerializedName("author_type")
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C421301dg)) {
            return false;
        }
        C421301dg c421301dg = (C421301dg) obj;
        return Intrinsics.areEqual(this.LIZ, c421301dg.LIZ) && this.LIZIZ == c421301dg.LIZIZ;
    }

    public final int hashCode() {
        List<Object> list = this.LIZ;
        return ((list == null ? 0 : list.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CreatorServicesList(list=");
        sb.append(this.LIZ);
        sb.append(", authorType=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C421301dg() {
        this(new ArrayList(), -1);
    }

    public C421301dg(List<Object> list, int i) {
        this.LIZ = list;
        this.LIZIZ = i;
    }
}
