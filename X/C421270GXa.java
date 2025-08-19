package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GXa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C421270GXa {
    public final C0GXY LIZ;
    public final C0GXY LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C421270GXa) {
            return CheckNpe.checkEqual(((C421270GXa) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("QuickSelectorAreaProperty:%s,%s", LIZ());
    }

    public C421270GXa(C0GXY containerSize, C0GXY listSize) {
        Intrinsics.checkNotNullParameter(containerSize, "containerSize");
        Intrinsics.checkNotNullParameter(listSize, "listSize");
        this.LIZ = containerSize;
        this.LIZIZ = listSize;
    }
}
