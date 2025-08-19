package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.03BH, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03BH {

    @SerializedName("task_list")
    public final List<String> LIZ;

    @SerializedName("delay_task_list")
    public final List<String> LIZIZ;

    @SerializedName("task_settings")
    public final HashMap<String, JSONObject> LIZJ;

    @SerializedName("global_dialog")
    public final Boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C03BH)) {
            return false;
        }
        C03BH c03bh = (C03BH) obj;
        return Intrinsics.areEqual(this.LIZ, c03bh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c03bh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c03bh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c03bh.LIZLLL);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        HashMap<String, JSONObject> map = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Data(taskList=");
        sb.append(this.LIZ);
        sb.append(", delayTaskList=");
        sb.append(this.LIZIZ);
        sb.append(", taskSettings=");
        sb.append(this.LIZJ);
        sb.append(", globalDialog=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C03BH() {
        this(null, null, null, Boolean.FALSE);
    }

    public C03BH(List<String> list, List<String> list2, HashMap<String, JSONObject> map, Boolean bool) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = map;
        this.LIZLLL = bool;
    }
}
