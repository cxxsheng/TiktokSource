package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05QX, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05QX {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public List<String> LIZIZ;

    @SerializedName("type")
    public int LIZJ;

    @SerializedName("links")
    public HashMap<String, String> LIZLLL;

    @SerializedName("default_show")
    public final Boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C05QX)) {
            return false;
        }
        C05QX c05qx = (C05QX) obj;
        return Intrinsics.areEqual(this.LIZ, c05qx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c05qx.LIZIZ) && this.LIZJ == c05qx.LIZJ && Intrinsics.areEqual(this.LIZLLL, c05qx.LIZLLL) && Intrinsics.areEqual(this.LJ, c05qx.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.LIZJ) * 31;
        HashMap<String, String> map = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        Boolean bool = this.LJ;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UnifiedTipsVO(title=");
        sb.append(this.LIZ);
        sb.append(", contents=");
        sb.append(this.LIZIZ);
        sb.append(", type=");
        sb.append(this.LIZJ);
        sb.append(", links=");
        sb.append(this.LIZLLL);
        sb.append(", defaultShow=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZIZ() {
        return this.LJ;
    }

    public final HashMap<String, String> LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LIZJ;
    }

    public C05QX() {
        this(null, null, 0, null, null);
    }

    public C05QX(String str, List<String> list, int i, HashMap<String, String> map, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = i;
        this.LIZLLL = map;
        this.LJ = bool;
    }
}
