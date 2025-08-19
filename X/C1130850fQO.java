package X;

import android.view.View;
import com.ss.android.ugc.pendant.config.FloatStaySide;
import com.ss.android.ugc.pendant.config.PendantState;
import com.ss.android.ugc.pendant.config.PendantType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fQO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1130850fQO {
    public PendantType LIZ;
    public final PendantState LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;
    public FloatStaySide LJ;
    public float LJFF;
    public float LJI;
    public float LJII;
    public float LJIIIIZZ;
    public float LJIIIZ;
    public float LJIIJ;
    public final long LJIIJJI;
    public final Function0<String> LJIIL;
    public final Function0<Unit> LJIILIIL;
    public final InterfaceC1102320egN LJIILJJIL;
    public View.OnClickListener LJIILL;
    public final int LJIILLIIL;

    public C1130850fQO(PendantType pendantType, int i, float f, float f2, float f3, float f4, int i2, int i3) {
        PendantState state;
        boolean z;
        FloatStaySide staySide;
        long j;
        PendantType type = pendantType;
        int i4 = i;
        float f5 = f;
        float f6 = f2;
        float f7 = f3;
        float f8 = f4;
        type = (i3 & 1) != 0 ? PendantType.NONE : type;
        if ((i3 & 2) != 0) {
            state = PendantState.COUNT_DOWN;
        } else {
            state = null;
        }
        i4 = (i3 & 8) != 0 ? 30 : i4;
        if ((i3 & 16) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i3 & 32) != 0) {
            staySide = FloatStaySide.SideLeft;
        } else {
            staySide = null;
        }
        f5 = (i3 & 128) != 0 ? 0.0f : f5;
        f6 = (i3 & 256) != 0 ? 0.0f : f6;
        f7 = (i3 & 1024) != 0 ? 0.0f : f7;
        f8 = (i3 & 2048) != 0 ? 0.0f : f8;
        if ((i3 & 4096) != 0) {
            j = 50;
        } else {
            j = 0;
        }
        int i5 = (i3 & 262144) == 0 ? i2 : 0;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(staySide, "staySide");
        this.LIZ = type;
        this.LIZIZ = state;
        this.LIZJ = i4;
        this.LIZLLL = z;
        this.LJ = staySide;
        this.LJFF = 0.0f;
        this.LJI = f5;
        this.LJII = f6;
        this.LJIIIIZZ = 0.0f;
        this.LJIIIZ = f7;
        this.LJIIJ = f8;
        this.LJIIJJI = j;
        this.LJIIL = null;
        this.LJIILIIL = null;
        this.LJIILJJIL = null;
        this.LJIILL = null;
        this.LJIILLIIL = i5;
        new Object() { // from class: X.0fQY
        };
    }
}
