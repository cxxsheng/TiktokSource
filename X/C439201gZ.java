package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01gZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C439201gZ {

    @SerializedName("entrance")
    public String LIZ;

    @SerializedName("item")
    public List<C021K> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C439201gZ)) {
            return false;
        }
        C439201gZ c439201gZ = (C439201gZ) obj;
        return Intrinsics.areEqual(this.LIZ, c439201gZ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c439201gZ.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<C021K> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PanelConfig(entrance=");
        sb.append(this.LIZ);
        sb.append(", items=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final List<C021K> LIZIZ() {
        return this.LIZIZ;
    }

    public C439201gZ() {
        this(null, null);
    }

    public C439201gZ(String str, List<C021K> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
