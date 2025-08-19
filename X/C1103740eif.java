package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eif, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1103740eif {

    @SerializedName("action_toast")
    public final C1103750eig LIZ;

    @SerializedName("action_submit_task")
    public final C1104370ejg LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1103740eif)) {
            return false;
        }
        C1103740eif c1103740eif = (C1103740eif) obj;
        return Intrinsics.areEqual(this.LIZ, c1103740eif.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1103740eif.LIZIZ);
    }

    public final int hashCode() {
        C1103750eig c1103750eig = this.LIZ;
        int iHashCode = (c1103750eig == null ? 0 : c1103750eig.hashCode()) * 31;
        C1104370ejg c1104370ejg = this.LIZIZ;
        return iHashCode + (c1104370ejg != null ? c1104370ejg.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskFinishAction(actionToast=");
        sb.append(this.LIZ);
        sb.append(", taskSubmitBean=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1103750eig LIZ() {
        return this.LIZ;
    }

    public final C1104370ejg LIZIZ() {
        return this.LIZIZ;
    }

    public C1103740eif() {
        this(null, null);
    }

    public C1103740eif(C1103750eig c1103750eig, C1104370ejg c1104370ejg) {
        this.LIZ = c1103750eig;
        this.LIZIZ = c1104370ejg;
    }
}
