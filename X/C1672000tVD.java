package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tVD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1672000tVD {
    public final C1672020tVF LIZ;
    public final C1672010tVE LIZIZ;
    public final float LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Float.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1672000tVD) {
            return CheckNpe.checkEqual(((C1672000tVD) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BehaviorTagUI:%s,%s,%s", LIZ());
    }

    public C1672000tVD(C1672020tVF textTag, C1672010tVE avatarTag, float f) {
        Intrinsics.checkNotNullParameter(textTag, "textTag");
        Intrinsics.checkNotNullParameter(avatarTag, "avatarTag");
        this.LIZ = textTag;
        this.LIZIZ = avatarTag;
        this.LIZJ = f;
    }
}
