package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ftw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408930Ftw {

    @SerializedName("uri")
    public final String LIZ;

    @SerializedName("url_list")
    public final List<String> LIZIZ;

    @SerializedName("activity_expire_time")
    public final Long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C408930Ftw)) {
            return false;
        }
        C408930Ftw c408930Ftw = (C408930Ftw) obj;
        return Intrinsics.areEqual(this.LIZ, c408930Ftw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c408930Ftw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c408930Ftw.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Long l = this.LIZJ;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SingleImageStaticResource(uri=");
        sb.append(this.LIZ);
        sb.append(", urlList=");
        sb.append(this.LIZIZ);
        sb.append(", activityExpireTime=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public C408930Ftw() {
        this("", null, null);
    }

    public C408930Ftw(String str, List<String> list, Long l) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = l;
    }
}
