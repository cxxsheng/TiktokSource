package X;

import android.text.SpannableStringBuilder;
import java.util.List;

/* renamed from: X.0E3I, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E3I {
    public final SpannableStringBuilder LIZ;
    public final long LIZIZ;
    public final boolean LIZJ;
    public final InterfaceC1877730yr2 LIZLLL;
    public final Float LJ;
    public final List<InterfaceC1877730yr2> LJFF;

    public C0E3I(SpannableStringBuilder spannableStringBuilder, long j, boolean z, C1883740z0j c1883740z0j, Float f, List list, int i) {
        spannableStringBuilder = (i & 1) != 0 ? null : spannableStringBuilder;
        j = (i & 2) != 0 ? 0L : j;
        z = (i & 4) != 0 ? false : z;
        c1883740z0j = (i & 8) != 0 ? null : c1883740z0j;
        f = (i & 16) != 0 ? null : f;
        list = (i & 32) != 0 ? null : list;
        this.LIZ = spannableStringBuilder;
        this.LIZIZ = j;
        this.LIZJ = z;
        this.LIZLLL = c1883740z0j;
        this.LJ = f;
        this.LJFF = list;
    }
}
