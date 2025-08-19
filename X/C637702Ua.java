package X;

import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Ua, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C637702Ua {
    public final Function2<Integer, AICreationTaskInfo, Unit> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AigcUpdateTaskInfoOutPut:%s", this.LIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C637702Ua(Function2<? super Integer, ? super AICreationTaskInfo, Unit> onFinish) {
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        this.LIZ = onFinish;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C637702Ua)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C637702Ua) obj).LIZ}, new Object[]{this.LIZ});
    }
}
