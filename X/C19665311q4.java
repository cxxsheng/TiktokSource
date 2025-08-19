package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11q4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19665311q4 {
    public final C19665211q3 LIZ;
    public final C19649911na LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19665311q4) {
            return CheckNpe.checkEqual(((C19665311q4) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScaffoldUIStyle:%s,%s", LIZ());
    }

    public C19665311q4(C19665211q3 tabUIStyle, C19649911na titleBarStyle) {
        Intrinsics.checkNotNullParameter(tabUIStyle, "tabUIStyle");
        Intrinsics.checkNotNullParameter(titleBarStyle, "titleBarStyle");
        this.LIZ = tabUIStyle;
        this.LIZIZ = titleBarStyle;
    }
}
