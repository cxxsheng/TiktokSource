package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gLH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1166120gLH {

    @SerializedName("key_list")
    public final List<String> LIZ;

    @SerializedName("value")
    public final C1166140gLJ LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1166120gLH)) {
            return false;
        }
        C1166120gLH c1166120gLH = (C1166120gLH) obj;
        return Intrinsics.areEqual(this.LIZ, c1166120gLH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1166120gLH.LIZIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        C1166140gLJ c1166140gLJ = this.LIZIZ;
        return iHashCode + (c1166140gLJ != null ? c1166140gLJ.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BtmConfigSetting(keyList=");
        sb.append(this.LIZ);
        sb.append(", searchBtmBean=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final C1166140gLJ LIZIZ() {
        return this.LIZIZ;
    }

    public C1166120gLH() {
        this(null, null);
    }

    public C1166120gLH(List<String> list, C1166140gLJ c1166140gLJ) {
        this.LIZ = list;
        this.LIZIZ = c1166140gLJ;
    }
}
