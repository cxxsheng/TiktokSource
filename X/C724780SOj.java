package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.android.editor.base.theme.resource.Position;
import java.util.Objects;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SOj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C724780SOj {
    public final boolean LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final Position LJI;
    public final Position LJII;
    public final Pair<Integer, Integer> LJIIIIZZ;
    public final boolean LJIIIZ;

    public C724780SOj() {
        this(null);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), this.LJI, this.LJII, this.LJIIIIZZ, Boolean.valueOf(this.LJIIIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C724780SOj) {
            return CheckNpe.checkEqual(((C724780SOj) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SeekBarConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C724780SOj(Object obj) {
        Position seekBarPosition = Position.UP;
        Pair<Integer, Integer> circleProcessBarRange = TuplesKt.to(0, 100);
        Intrinsics.checkNotNullParameter(seekBarPosition, "seekBarPosition");
        Intrinsics.checkNotNullParameter(circleProcessBarRange, "circleProcessBarRange");
        this.LIZ = true;
        this.LIZIZ = "";
        this.LIZJ = false;
        this.LIZLLL = R.color.__res_0x7f0623c5;
        this.LJ = R.color.__res_0x7f0623c5;
        this.LJFF = R.color.__res_0x7f061496;
        this.LJI = seekBarPosition;
        this.LJII = seekBarPosition;
        this.LJIIIIZZ = circleProcessBarRange;
        this.LJIIIZ = false;
    }
}
