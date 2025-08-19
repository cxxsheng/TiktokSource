package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eOF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1091080eOF {
    public final String LIZ;
    public final boolean LIZIZ;

    public /* synthetic */ C1091080eOF() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1091080eOF) {
            return CheckNpe.checkEqual(((C1091080eOF) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EffectManagementEvent:%s,%s", LIZ());
    }

    public C1091080eOF(String effectId, boolean z) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        this.LIZ = effectId;
        this.LIZIZ = z;
    }
}
