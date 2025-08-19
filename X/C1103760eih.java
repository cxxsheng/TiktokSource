package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eih, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1103760eih {

    @SerializedName("action_toast")
    public final C1103750eig LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1103760eih) && Intrinsics.areEqual(this.LIZ, ((C1103760eih) obj).LIZ);
    }

    public final int hashCode() {
        C1103750eig c1103750eig = this.LIZ;
        if (c1103750eig == null) {
            return 0;
        }
        return c1103750eig.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskPauseAction(actionToast=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1103750eig LIZ() {
        return this.LIZ;
    }

    public C1103760eih() {
        this(null);
    }

    public C1103760eih(C1103750eig c1103750eig) {
        this.LIZ = c1103750eig;
    }
}
