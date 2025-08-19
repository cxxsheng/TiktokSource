package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.android.editor.base.theme.resource.Position;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SUy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C726490SUy {
    public final boolean LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final Position LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;

    public C726490SUy() {
        this(0, 0, null, 0, 0, NitaOptAB.OPEN_ALL);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), this.LIZLLL, Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C726490SUy) {
            return CheckNpe.checkEqual(((C726490SUy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ResourceTextConfig:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C726490SUy(int i, int i2, Position textPosition, int i3, int i4, int i5) {
        boolean z;
        if ((i5 & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        i = (i5 & 2) != 0 ? R.color.white : i;
        i2 = (i5 & 4) != 0 ? i : i2;
        textPosition = (i5 & 8) != 0 ? Position.UP : textPosition;
        int i6 = (i5 & 16) != 0 ? 12 : 0;
        i3 = (i5 & 32) != 0 ? 14 : i3;
        i4 = (i5 & 64) != 0 ? 3 : i4;
        Intrinsics.checkNotNullParameter(textPosition, "textPosition");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = textPosition;
        this.LJ = i6;
        this.LJFF = i3;
        this.LJI = i4;
    }
}
