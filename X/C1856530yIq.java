package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yIq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1856530yIq {

    @SerializedName("key")
    public final String LIZ;

    @SerializedName("members")
    public final List<C560020Lr3> LIZIZ;

    @SerializedName("abnormal")
    public final Boolean LIZJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1856530yIq)) {
            return false;
        }
        C1856530yIq c1856530yIq = (C1856530yIq) obj;
        return Intrinsics.areEqual(this.LIZ, c1856530yIq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1856530yIq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1856530yIq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1856530yIq.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<C560020Lr3> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Map<String, String> map = this.LIZLLL;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareSource(key=");
        sb.append(this.LIZ);
        sb.append(", members=");
        sb.append(this.LIZIZ);
        sb.append(", abnormal=");
        sb.append(this.LIZJ);
        sb.append(", extra=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZIZ() {
        return this.LIZJ;
    }

    public final Map<String, String> LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final List<C560020Lr3> LJ() {
        return this.LIZIZ;
    }

    public C1856530yIq() {
        this(null, null, null, null);
    }

    public static C1856530yIq LIZ(C1856530yIq c1856530yIq, List list) {
        return new C1856530yIq(c1856530yIq.LIZ, list, c1856530yIq.LIZJ, c1856530yIq.LIZLLL);
    }

    public C1856530yIq(String str, List<C560020Lr3> list, Boolean bool, Map<String, String> map) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = bool;
        this.LIZLLL = map;
    }
}
