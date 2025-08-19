package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fff, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C400080Fff {

    @SerializedName("sub_region")
    public final List<C400070Ffe> LIZ;

    @SerializedName("name")
    public final String LIZIZ;

    @SerializedName("geoname_id")
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C400080Fff)) {
            return false;
        }
        C400080Fff c400080Fff = (C400080Fff) obj;
        return Intrinsics.areEqual(this.LIZ, c400080Fff.LIZ) && Intrinsics.areEqual(this.LIZIZ, c400080Fff.LIZIZ) && this.LIZJ == c400080Fff.LIZJ;
    }

    public final int hashCode() {
        List<C400070Ffe> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProvinceData(cityData=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(", id=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C400070Ffe> LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C400080Fff(List<C400070Ffe> list, String str, int i) {
        this.LIZ = list;
        this.LIZIZ = str;
        this.LIZJ = i;
    }
}
