package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FZS, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FZS {

    @SerializedName("task_list")
    public final List<C1FZQ> LIZ;

    public final List<C1FZQ> LIZ() {
        return this.LIZ;
    }

    public C1FZS() {
        this(CollectionsKt__CollectionsKt.emptyList());
    }

    public C1FZS(List<C1FZQ> taskList) {
        Intrinsics.checkNotNullParameter(taskList, "taskList");
        this.LIZ = taskList;
    }
}
