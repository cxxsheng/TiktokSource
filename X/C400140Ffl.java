package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ffl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C400140Ffl {

    @SerializedName("section")
    public String LIZ;

    @SerializedName("area")
    public List<C1327980kYL> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C400140Ffl)) {
            return false;
        }
        C400140Ffl c400140Ffl = (C400140Ffl) obj;
        return Intrinsics.areEqual(this.LIZ, c400140Ffl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c400140Ffl.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<C1327980kYL> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RegionWrapper(section=");
        sb.append(this.LIZ);
        sb.append(", area=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C1327980kYL> LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C400140Ffl() {
        this(null, new ArrayList());
    }

    public C400140Ffl(String str, List<C1327980kYL> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
