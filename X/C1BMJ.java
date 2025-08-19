package X;

import android.view.ViewConfiguration;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BMJ, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BMJ {
    public static final /* synthetic */ int LJFF = 0;
    public final int LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final C18DX LJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1BMJ) {
            return CheckNpe.checkEqual(((C1BMJ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TouchConfig:%s,%s,%s,%s,%s", LIZ());
    }

    public C1BMJ() {
        this(-1, ViewConfiguration.getLongPressTimeout(), true, true, new C18DX(0));
    }

    public C1BMJ(int i, int i2, boolean z, boolean z2, C18DX doubleClickAdaptionConfig) {
        Intrinsics.checkNotNullParameter(doubleClickAdaptionConfig, "doubleClickAdaptionConfig");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = doubleClickAdaptionConfig;
    }
}
