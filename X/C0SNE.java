package X;

import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SNE, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SNE {
    public final NLETrackSlot LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0SNE) {
            return CheckNpe.checkEqual(((C0SNE) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MainTrackSlotMoveEvent:%s,%s,%s", LIZ());
    }

    public C0SNE(NLETrackSlot nleTrackSlot, int i, int i2) {
        Intrinsics.checkNotNullParameter(nleTrackSlot, "nleTrackSlot");
        this.LIZ = nleTrackSlot;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
