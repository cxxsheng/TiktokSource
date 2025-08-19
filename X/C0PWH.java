package X;

import com.bytedance.android.livesdk.ktvapi.KtvConflictScene;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PWH, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PWH {
    public final KtvConflictScene LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0PWH) {
            return CheckNpe.checkEqual(((C0PWH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("KtvConflictTip:%s,%s", LIZ());
    }

    public C0PWH(KtvConflictScene conflictScene, int i) {
        Intrinsics.checkNotNullParameter(conflictScene, "conflictScene");
        this.LIZ = conflictScene;
        this.LIZIZ = i;
    }
}
