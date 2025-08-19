package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Nl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C365801Nl {

    @SerializedName("afr_data")
    public final List<C0UC8> LIZ;

    @SerializedName("key")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C365801Nl)) {
            return false;
        }
        C365801Nl c365801Nl = (C365801Nl) obj;
        return Intrinsics.areEqual(this.LIZ, c365801Nl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c365801Nl.LIZIZ);
    }

    public final int hashCode() {
        List<C0UC8> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Data(afr_data=");
        sb.append(this.LIZ);
        sb.append(", key=");
        sb.append((Object) this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C0UC8> LIZ() {
        return this.LIZ;
    }

    public C365801Nl(List<C0UC8> list, String str) {
        this.LIZ = list;
        this.LIZIZ = str;
    }
}
