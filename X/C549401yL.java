package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01yL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C549401yL {

    @SerializedName("msg_type")
    public final Integer LIZ;

    @SerializedName("awe_type_list")
    public final List<Integer> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C549401yL)) {
            return false;
        }
        C549401yL c549401yL = (C549401yL) obj;
        return Intrinsics.areEqual(this.LIZ, c549401yL.LIZ) && Intrinsics.areEqual(this.LIZIZ, c549401yL.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<Integer> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMMsgFoldItemMsgConfig(msgType=");
        sb.append(this.LIZ);
        sb.append(", aweTypes=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Integer> LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public C549401yL() {
        this(null, null);
    }

    public C549401yL(Integer num, List<Integer> list) {
        this.LIZ = num;
        this.LIZIZ = list;
    }
}
