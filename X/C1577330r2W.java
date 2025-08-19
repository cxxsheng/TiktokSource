package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r2W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1577330r2W {

    @SerializedName("tab")
    public final List<C1219620hjZ> LIZ;

    @SerializedName("default_tab_id")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1577330r2W)) {
            return false;
        }
        C1577330r2W c1577330r2W = (C1577330r2W) obj;
        return Intrinsics.areEqual(this.LIZ, c1577330r2W.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1577330r2W.LIZIZ);
    }

    public final int hashCode() {
        List<C1219620hjZ> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BookTabs(tabs=");
        sb.append(this.LIZ);
        sb.append(", defaultTabId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final List<C1219620hjZ> LIZIZ() {
        return this.LIZ;
    }

    public C1577330r2W() {
        this(null, null);
    }

    public C1577330r2W(List<C1219620hjZ> list, String str) {
        this.LIZ = list;
        this.LIZIZ = str;
    }
}
