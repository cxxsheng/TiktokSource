package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.083R, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C083R {

    @SerializedName("tab_id")
    public String LIZ;

    @SerializedName("tab_list")
    public final List<C083R> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C083R)) {
            return false;
        }
        C083R c083r = (C083R) obj;
        return Intrinsics.areEqual(this.LIZ, c083r.LIZ) && Intrinsics.areEqual(this.LIZIZ, c083r.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabStruct(tabId=");
        sb.append(this.LIZ);
        sb.append(", tabList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C083R> LIZ() {
        return this.LIZIZ;
    }

    public C083R() {
        this(null, new ArrayList());
    }

    public C083R(String str, List<C083R> tabList) {
        Intrinsics.checkNotNullParameter(tabList, "tabList");
        this.LIZ = str;
        this.LIZIZ = tabList;
    }
}
