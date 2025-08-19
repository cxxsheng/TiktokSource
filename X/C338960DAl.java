package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DAl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C338960DAl {

    @SerializedName("entry")
    public final List<C338950DAk> LIZ;

    @SerializedName("buy_buttons")
    public final List<C339410DCe> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C338960DAl)) {
            return false;
        }
        C338960DAl c338960DAl = (C338960DAl) obj;
        return Intrinsics.areEqual(this.LIZ, c338960DAl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c338960DAl.LIZIZ);
    }

    public final int hashCode() {
        List<C338950DAk> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<C339410DCe> list2 = this.LIZIZ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActionBar(entryList=");
        sb.append(this.LIZ);
        sb.append(", buyButtons=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C339410DCe> LIZ() {
        return this.LIZIZ;
    }

    public final List<C338950DAk> LIZIZ() {
        return this.LIZ;
    }

    public C338960DAl() {
        this(null, null);
    }

    public C338960DAl(List<C338950DAk> list, List<C339410DCe> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
