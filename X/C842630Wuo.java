package X;

import com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.PhysicalParametersType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wuo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C842630Wuo {
    public final float LIZ;
    public final float LIZIZ;
    public final PhysicalParametersType LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C842630Wuo) {
            return CheckNpe.checkEqual(((C842630Wuo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlayerPhysicalParameters:%s,%s,%s", LIZ());
    }

    public C842630Wuo(float f, float f2, PhysicalParametersType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = type;
    }
}
