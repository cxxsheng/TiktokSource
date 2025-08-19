package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07vJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2059407vJ {

    @SerializedName("entrys")
    public final List<C0WY4> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2059407vJ) && Intrinsics.areEqual(this.LIZ, ((C2059407vJ) obj).LIZ);
    }

    public final int hashCode() {
        List<C0WY4> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayletDataBean(playLets=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C0WY4> LIZ() {
        return this.LIZ;
    }

    public C2059407vJ() {
        this(null);
    }

    public C2059407vJ(List<C0WY4> list) {
        this.LIZ = list;
    }
}
