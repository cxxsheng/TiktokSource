package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UbH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C779560UbH {

    @SerializedName("image_mode")
    public final List<Integer> LIZ;

    @SerializedName("ad_type")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C779560UbH)) {
            return false;
        }
        C779560UbH c779560UbH = (C779560UbH) obj;
        return Intrinsics.areEqual(this.LIZ, c779560UbH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c779560UbH.LIZIZ);
    }

    public final int hashCode() {
        List<Integer> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Scene(imageMode=");
        sb.append(this.LIZ);
        sb.append(", adType=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final List<Integer> LIZIZ() {
        return this.LIZ;
    }

    public C779560UbH() {
        this(null, null);
    }

    public C779560UbH(List<Integer> list, String str) {
        this.LIZ = list;
        this.LIZIZ = str;
    }
}
