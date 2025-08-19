package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.android.editor.base.theme.ThemeStore;
import java.util.Objects;

/* renamed from: X.0SOU, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SOU {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;

    public C0SOU() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0SOU) {
            return CheckNpe.checkEqual(((C0SOU) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OptPanelViewConfig:%s,%s,%s,%s,%s", LIZ());
    }

    public C0SOU(int i) {
        int i2 = ThemeStore.LJIIIIZZ().LIZLLL;
        int i3 = ThemeStore.LJIIIIZZ().LIZLLL;
        this.LIZ = 0;
        this.LIZIZ = i2;
        this.LIZJ = 0;
        this.LIZLLL = 0;
        this.LJ = i3;
    }
}
