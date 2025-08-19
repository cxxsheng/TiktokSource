package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GQD, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GQD {

    @SerializedName("user_id")
    public final long LIZ;

    @SerializedName("model_id_list")
    public final List<String> LIZIZ;

    @SerializedName("task_status_list")
    public final List<Integer> LIZJ;

    @SerializedName("cursor")
    public final Long LIZLLL;

    @SerializedName("count")
    public final Long LJ;

    @SerializedName("record_type_list")
    public final List<Integer> LJFF;

    public final Long LIZ() {
        return this.LJ;
    }

    public final Long LIZIZ() {
        return this.LIZLLL;
    }

    public final List<String> LIZJ() {
        return this.LIZIZ;
    }

    public final List<Integer> LIZLLL() {
        return this.LJFF;
    }

    public final List<Integer> LJ() {
        return this.LIZJ;
    }

    public final long LJFF() {
        return this.LIZ;
    }

    public C0GQD(long j, List<String> modelIdList, List<Integer> taskStatusList, Long l, Long l2, List<Integer> list) {
        Intrinsics.checkNotNullParameter(modelIdList, "modelIdList");
        Intrinsics.checkNotNullParameter(taskStatusList, "taskStatusList");
        this.LIZ = j;
        this.LIZIZ = modelIdList;
        this.LIZJ = taskStatusList;
        this.LIZLLL = l;
        this.LJ = l2;
        this.LJFF = list;
    }
}
