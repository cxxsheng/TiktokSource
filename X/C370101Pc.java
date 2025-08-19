package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Pc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C370101Pc {
    public final String LIZ;

    @SerializedName("url_list")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C370101Pc)) {
            return false;
        }
        C370101Pc c370101Pc = (C370101Pc) obj;
        return Intrinsics.areEqual(this.LIZ, c370101Pc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c370101Pc.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiHeadImage(uri=");
        sb.append(this.LIZ);
        sb.append(", uriList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C370101Pc() {
        this(null, null);
    }

    public C370101Pc(String str, List<String> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
