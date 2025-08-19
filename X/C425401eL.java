package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01eL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C425401eL {

    @SerializedName("bubble_id_list")
    public List<String> LIZ;

    @SerializedName("all_bubble")
    public int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C425401eL)) {
            return false;
        }
        C425401eL c425401eL = (C425401eL) obj;
        return Intrinsics.areEqual(this.LIZ, c425401eL.LIZ) && this.LIZIZ == c425401eL.LIZIZ;
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        return ((list == null ? 0 : list.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CacheSettingDetailStruct(blackList=");
        sb.append(this.LIZ);
        sb.append(", allBubbleDisable=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZ;
    }

    public C425401eL() {
        this(new ArrayList(), 0);
    }

    public C425401eL(List<String> list, int i) {
        this.LIZ = list;
        this.LIZIZ = i;
    }
}
