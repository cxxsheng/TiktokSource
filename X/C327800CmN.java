package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CmN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C327800CmN {
    public static final /* synthetic */ int LIZLLL = 0;

    @SerializedName("url_path")
    public final String LIZ;

    @SerializedName("use_post")
    public final Boolean LIZIZ;

    @SerializedName("params")
    public final Map<String, String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C327800CmN)) {
            return false;
        }
        C327800CmN c327800CmN = (C327800CmN) obj;
        return Intrinsics.areEqual(this.LIZ, c327800CmN.LIZ) && Intrinsics.areEqual(this.LIZIZ, c327800CmN.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c327800CmN.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Map<String, String> map = this.LIZJ;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FetchDataParams(urlPath=");
        sb.append(this.LIZ);
        sb.append(", usePost=");
        sb.append(this.LIZIZ);
        sb.append(", params=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final Boolean LIZJ() {
        return this.LIZIZ;
    }

    public C327800CmN() {
        this(null, Boolean.FALSE, null);
    }

    public C327800CmN(String str, Boolean bool, Map<String, String> map) {
        this.LIZ = str;
        this.LIZIZ = bool;
        this.LIZJ = map;
    }
}
