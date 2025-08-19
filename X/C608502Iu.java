package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Iu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C608502Iu {

    @SerializedName("filed_type")
    public Integer LIZ;

    @SerializedName("episode_details")
    public HashMap<String, C368320EPj> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C608502Iu)) {
            return false;
        }
        C608502Iu c608502Iu = (C608502Iu) obj;
        return Intrinsics.areEqual(this.LIZ, c608502Iu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c608502Iu.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        HashMap<String, C368320EPj> map = this.LIZIZ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProductRightResult(filedType=");
        sb.append(this.LIZ);
        sb.append(", episodeDetails=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final HashMap<String, C368320EPj> LIZ() {
        return this.LIZIZ;
    }

    public C608502Iu() {
        this(null, null);
    }

    public C608502Iu(Integer num, HashMap<String, C368320EPj> map) {
        this.LIZ = num;
        this.LIZIZ = map;
    }
}
