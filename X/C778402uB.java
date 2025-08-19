package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.02uB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C778402uB extends C1207320hPj {
    public final int a = 1;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.a)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C778402uB) {
            return CheckNpe.checkEqual(((C778402uB) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DoubleFeedSkeletonLoadingModel:%s", LIZIZ());
    }
}
