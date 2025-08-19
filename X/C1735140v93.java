package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v93, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1735140v93 {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1735140v93) {
            return CheckNpe.checkEqual(((C1735140v93) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LightInteractionClickedEvent:%s,%s", LIZ());
    }

    public C1735140v93(String scene, String uniqueId) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        this.LIZ = scene;
        this.LIZIZ = uniqueId;
    }
}
