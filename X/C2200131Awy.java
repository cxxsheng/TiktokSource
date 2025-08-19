package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.minilunaplayer.views.seek.SeekBarType;
import com.ss.android.ugc.aweme.minilunaplayer.views.seek.UpdateSeekBarType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Awy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2200131Awy {
    public final UpdateSeekBarType LIZ;
    public final long LIZIZ;
    public final SeekBarType LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final boolean LJFF;
    public final C2198471AuI LJI;
    public final C2198471AuI LJII;
    public final boolean LJIIIIZZ;
    public final float LJIIIZ;
    public final float LJIIJ;
    public final boolean LJIIJJI;

    public C2200131Awy(UpdateSeekBarType updateSeekBarType, long j, SeekBarType seekBarType, boolean z, C2198471AuI c2198471AuI, C2198471AuI c2198471AuI2, boolean z2, float f, float f2, boolean z3, int i) {
        int i2;
        int i3;
        float f3 = f;
        if ((i & 8) != 0) {
            i2 = R.color.__res_0x7f061589;
        } else {
            i2 = 0;
        }
        if ((i & 16) != 0) {
            i3 = R.color.__res_0x7f06158a;
        } else {
            i3 = 0;
        }
        boolean z4 = (i & 32) == 0 ? z : false;
        c2198471AuI = (i & 64) != 0 ? null : c2198471AuI;
        C2198471AuI c2198471AuI3 = (i & 128) == 0 ? c2198471AuI2 : null;
        f3 = (i & 512) != 0 ? 0.0f : f3;
        float f4 = (i & 1024) == 0 ? f2 : 0.0f;
        Intrinsics.checkNotNullParameter(updateSeekBarType, "updateSeekBarType");
        Intrinsics.checkNotNullParameter(seekBarType, "seekBarType");
        this.LIZ = updateSeekBarType;
        this.LIZIZ = j;
        this.LIZJ = seekBarType;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = z4;
        this.LJI = c2198471AuI;
        this.LJII = c2198471AuI3;
        this.LJIIIIZZ = z2;
        this.LJIIIZ = f3;
        this.LJIIJ = f4;
        this.LJIIJJI = z3;
    }
}
