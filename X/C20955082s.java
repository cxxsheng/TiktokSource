package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.082s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C20955082s {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("template")
    public final List<Object> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20955082s)) {
            return false;
        }
        C20955082s c20955082s = (C20955082s) obj;
        return Intrinsics.areEqual(this.LIZ, c20955082s.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20955082s.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<Object> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BarText(text=");
        sb.append(this.LIZ);
        sb.append(", template=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C20955082s() {
        this(null, null);
    }

    public C20955082s(String str, List<Object> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
