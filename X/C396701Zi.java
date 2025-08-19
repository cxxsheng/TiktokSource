package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Zi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C396701Zi {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C396701Zi)) {
            return false;
        }
        C396701Zi c396701Zi = (C396701Zi) obj;
        return Intrinsics.areEqual(this.LIZ, c396701Zi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c396701Zi.LIZIZ) && this.LIZJ == c396701Zi.LIZJ && Intrinsics.areEqual(this.LIZLLL, c396701Zi.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AtomicTaskMobStruct(from=");
        sb.append(this.LIZ);
        sb.append(", taskId=");
        sb.append(this.LIZIZ);
        sb.append(", code=");
        sb.append(this.LIZJ);
        sb.append(", msg=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> LIZ() {
        Pair[] pairArr = new Pair[4];
        String str = this.LIZ;
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("from", str);
        pairArr[1] = TuplesKt.to("task_id", this.LIZIZ);
        pairArr[2] = TuplesKt.to("code", String.valueOf(this.LIZJ));
        pairArr[3] = TuplesKt.to("msg", this.LIZLLL);
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    public C396701Zi(String taskId, int i, String msg) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ = "default";
        this.LIZIZ = taskId;
        this.LIZJ = i;
        this.LIZLLL = msg;
    }
}
