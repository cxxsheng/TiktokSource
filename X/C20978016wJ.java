package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16wJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20978016wJ {
    public final AbstractC284170AyC LIZ;
    public final C17F6 LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20978016wJ) {
            return CheckNpe.checkEqual(((C20978016wJ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LayoutConfigSnap:%s,%s", LIZ());
    }

    public C20978016wJ(AbstractC284170AyC uiLayoutIndex, C17F6 config) {
        Intrinsics.checkNotNullParameter(uiLayoutIndex, "uiLayoutIndex");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = uiLayoutIndex;
        this.LIZIZ = config;
    }
}
