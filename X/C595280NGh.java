package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.coremedia.iso.boxes.UserBox;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NGh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C595280NGh {

    @SerializedName("package_ver")
    public final String LIZ;

    @SerializedName(UserBox.TYPE)
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C595280NGh)) {
            return false;
        }
        C595280NGh c595280NGh = (C595280NGh) obj;
        return Intrinsics.areEqual(this.LIZ, c595280NGh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c595280NGh.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Algorithm(packageVersion=");
        sb.append(this.LIZ);
        sb.append(", uuid=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C595280NGh() {
        this(null, null);
    }

    public C595280NGh(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
