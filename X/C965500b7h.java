package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b7h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965500b7h {

    @SerializedName("show_event")
    public final String LIZ;

    @SerializedName("click_event")
    public final String LIZIZ;

    @SerializedName("logpb")
    public final Map<String, String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C965500b7h)) {
            return false;
        }
        C965500b7h c965500b7h = (C965500b7h) obj;
        return Intrinsics.areEqual(this.LIZ, c965500b7h.LIZ) && Intrinsics.areEqual(this.LIZIZ, c965500b7h.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c965500b7h.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, String> map = this.LIZJ;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EventListItem(showEvent=");
        sb.append(this.LIZ);
        sb.append(", clickEvent=");
        sb.append(this.LIZIZ);
        sb.append(", logpb=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final Map<String, String> LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C965500b7h() {
        this(null, null, null);
    }

    public C965500b7h(String str, String str2, Map<String, String> map) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = map;
    }
}
