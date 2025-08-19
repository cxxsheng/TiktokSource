package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fu0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408970Fu0 {

    @SerializedName("Uri")
    public final String LIZ;

    @SerializedName("UrlList")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C408970Fu0)) {
            return false;
        }
        C408970Fu0 c408970Fu0 = (C408970Fu0) obj;
        return Intrinsics.areEqual(this.LIZ, c408970Fu0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c408970Fu0.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuideCoverUrl(uri=");
        sb.append(this.LIZ);
        sb.append(", urlList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public C408970Fu0() {
        this("", new ArrayList());
    }

    public C408970Fu0(String str, List<String> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
