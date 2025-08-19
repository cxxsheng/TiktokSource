package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ffe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C400070Ffe {

    @SerializedName("name")
    public final String LIZ;

    @SerializedName("geoname_id")
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C400070Ffe)) {
            return false;
        }
        C400070Ffe c400070Ffe = (C400070Ffe) obj;
        return Intrinsics.areEqual(this.LIZ, c400070Ffe.LIZ) && this.LIZIZ == c400070Ffe.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CityData(name=");
        sb.append(this.LIZ);
        sb.append(", id=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C400070Ffe(String str, int i) {
        this.LIZ = str;
        this.LIZIZ = i;
    }
}
