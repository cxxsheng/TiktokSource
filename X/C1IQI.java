package X;

import com.ss.ugc.android.editor.preview.RefreshLevel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IQI, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IQI {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final int LJ;
    public final float LJFF;
    public final int LJI;
    public final float LJII;
    public final float LJIIIIZZ;
    public final int LJIIIZ;
    public final float LJIIJ;
    public final RefreshLevel LJIIJJI;
    public final boolean LJIIL;
    public final Function0<Unit> LJIILIIL;

    public C1IQI(int i, RefreshLevel refreshLevel, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        float fLIZIZ;
        int i3;
        float fLIZIZ2;
        float fLIZIZ3;
        int i4 = i;
        RefreshLevel refreshLevelDurationOperation = refreshLevel;
        if ((i2 & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i2 & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((i2 & 4) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if ((i2 & 8) != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        i4 = (i2 & 16) != 0 ? -1 : i4;
        if ((i2 & 32) != 0) {
            fLIZIZ = C0SOF.LIZIZ(1.0f);
        } else {
            fLIZIZ = 0.0f;
        }
        if ((i2 & 64) != 0) {
            i3 = -1;
        } else {
            i3 = 0;
        }
        if ((i2 & 128) != 0) {
            fLIZIZ2 = C0SOF.LIZIZ(2.0f);
        } else {
            fLIZIZ2 = 0.0f;
        }
        if ((i2 & 256) != 0) {
            fLIZIZ3 = C0SOF.LIZIZ(20.0f);
        } else {
            fLIZIZ3 = 0.0f;
        }
        int i5 = (i2 & 512) == 0 ? 0 : -1;
        float fLIZIZ4 = (i2 & 1024) != 0 ? C0SOF.LIZIZ(2.0f) : 0.0f;
        refreshLevelDurationOperation = (i2 & 2048) != 0 ? RefreshLevel.ALL : refreshLevelDurationOperation;
        boolean z5 = (i2 & 4096) == 0;
        Intrinsics.checkNotNullParameter(refreshLevelDurationOperation, "refreshLevelDurationOperation");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = i4;
        this.LJFF = fLIZIZ;
        this.LJI = i3;
        this.LJII = fLIZIZ2;
        this.LJIIIIZZ = fLIZIZ3;
        this.LJIIIZ = i5;
        this.LJIIJ = fLIZIZ4;
        this.LJIIJJI = refreshLevelDurationOperation;
        this.LJIIL = z5;
        this.LJIILIIL = null;
    }
}
