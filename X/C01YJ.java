package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01YJ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01YJ {

    @SerializedName("uri")
    public final String LIZ;

    @SerializedName("url_list")
    public final String[] LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01YJ)) {
            return false;
        }
        C01YJ c01yj = (C01YJ) obj;
        return Intrinsics.areEqual(this.LIZ, c01yj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01yj.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String[] strArr = this.LIZIZ;
        return iHashCode + (strArr != null ? Arrays.hashCode(strArr) : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UrlStruct(uri=");
        sb.append(this.LIZ);
        sb.append(", urlList=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String[] LIZIZ() {
        return this.LIZIZ;
    }

    public C01YJ() {
        this("", null);
    }

    public C01YJ(String str, String[] strArr) {
        this.LIZ = str;
        this.LIZIZ = strArr;
    }
}
