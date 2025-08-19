package X;

import android.animation.ObjectAnimator;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yku, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1873930yku {
    public final ObjectAnimator LIZ;
    public final C1873960ykx LIZIZ;
    public boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1873930yku) {
            return CheckNpe.checkEqual(((C1873930yku) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TempoAnimatorData:%s,%s,%s", LIZ());
    }

    public C1873930yku(ObjectAnimator animator, C1873960ykx animationInfo) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Intrinsics.checkNotNullParameter(animationInfo, "animationInfo");
        this.LIZ = animator;
        this.LIZIZ = animationInfo;
        this.LIZJ = false;
    }
}
