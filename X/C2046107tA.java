package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07tA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2046107tA {

    @SerializedName("task_scene_id")
    public String LIZ;

    @SerializedName("task_playlet_type")
    public List<Integer> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2046107tA)) {
            return false;
        }
        C2046107tA c2046107tA = (C2046107tA) obj;
        return Intrinsics.areEqual(this.LIZ, c2046107tA.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2046107tA.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<Integer> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayletSchemaTransferParams(taskSceneId=");
        sb.append(this.LIZ);
        sb.append(", taskPlayletType=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Integer> LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C2046107tA() {
        this(null, null);
    }

    public C2046107tA(String str, List<Integer> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
