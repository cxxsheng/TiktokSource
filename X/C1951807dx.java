package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07dx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1951807dx {
    public static final /* synthetic */ int LJFF = 0;
    public final C1951907dy LIZ;
    public final C1951907dy LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final int LJ;

    public C1951807dx() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1951807dx) {
            return CheckNpe.checkEqual(((C1951807dx) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CenterSheetConfig:%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C1951807dx(int i) {
        this(new C1951907dy(0), new C1951907dy(0), true, false, -2);
    }

    public C1951807dx(C1951907dy keyboardOnStyle, C1951907dy keyboardOffStyle, boolean z, boolean z2, int i) {
        Intrinsics.checkNotNullParameter(keyboardOnStyle, "keyboardOnStyle");
        Intrinsics.checkNotNullParameter(keyboardOffStyle, "keyboardOffStyle");
        this.LIZ = keyboardOnStyle;
        this.LIZIZ = keyboardOffStyle;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = i;
    }
}
