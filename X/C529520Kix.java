package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kix, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C529520Kix {

    @SerializedName("context")
    public final C529540Kiz LIZ;

    @SerializedName("archives")
    public final Map<String, C529590Kj4> LIZIZ;

    @SerializedName(Constants.EXTRA_KEY_TOPICS)
    public final List<C529530Kiy> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C529520Kix)) {
            return false;
        }
        C529520Kix c529520Kix = (C529520Kix) obj;
        return Intrinsics.areEqual(this.LIZ, c529520Kix.LIZ) && Intrinsics.areEqual(this.LIZIZ, c529520Kix.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c529520Kix.LIZJ);
    }

    public final int hashCode() {
        C529540Kiz c529540Kiz = this.LIZ;
        int iHashCode = (c529540Kiz == null ? 0 : c529540Kiz.hashCode()) * 31;
        Map<String, C529590Kj4> map = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        List<C529530Kiy> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MsgAIContextInfo(context=");
        sb.append(this.LIZ);
        sb.append(", archives=");
        sb.append(this.LIZIZ);
        sb.append(", topics=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C529520Kix() {
        this(null, null, null);
    }

    public C529520Kix(C529540Kiz c529540Kiz, Map<String, C529590Kj4> map, List<C529530Kiy> list) {
        this.LIZ = c529540Kiz;
        this.LIZIZ = map;
        this.LIZJ = list;
    }
}
