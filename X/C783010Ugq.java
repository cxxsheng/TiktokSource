package X;

import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ugq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C783010Ugq {
    public final LifecycleOwner LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StoryFlowEmptyViewParam:%s", this.LIZ);
    }

    public C783010Ugq(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ = lifecycleOwner;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C783010Ugq)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C783010Ugq) obj).LIZ}, new Object[]{this.LIZ});
    }
}
