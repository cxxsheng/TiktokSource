package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fu1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408980Fu1 {

    @SerializedName("Uri")
    public final String LIZ;

    @SerializedName("UrlList")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C408980Fu1)) {
            return false;
        }
        C408980Fu1 c408980Fu1 = (C408980Fu1) obj;
        return Intrinsics.areEqual(this.LIZ, c408980Fu1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c408980Fu1.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UrlResult(uri=");
        sb.append(this.LIZ);
        sb.append(", urlList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public C408980Fu1() {
        this(null, new ArrayList());
    }

    public C408980Fu1(String str, List<String> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
