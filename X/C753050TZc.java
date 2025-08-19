package X;

import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TZc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C753050TZc {
    public final WaveNode LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NodeGroup:%s", this.LIZ);
    }

    public C753050TZc(WaveNode endNode) {
        Intrinsics.checkNotNullParameter(endNode, "endNode");
        this.LIZ = endNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C753050TZc)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C753050TZc) obj).LIZ}, new Object[]{this.LIZ});
    }
}
