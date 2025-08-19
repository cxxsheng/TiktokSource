package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ftz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408960Ftz {

    @SerializedName("uri")
    public final String LIZ;

    @SerializedName("url_list")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C408960Ftz)) {
            return false;
        }
        C408960Ftz c408960Ftz = (C408960Ftz) obj;
        return Intrinsics.areEqual(this.LIZ, c408960Ftz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c408960Ftz.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SwitchUserInfoAvatarData(uri=");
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

    public C408960Ftz() {
        this(null, CollectionsKt__CollectionsKt.emptyList());
    }

    public C408960Ftz(String str, List<String> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
