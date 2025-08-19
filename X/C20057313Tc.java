package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.13Tc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20057313Tc extends C20065113Wc {
    public final String LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZIZ, Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20057313Tc) {
            return CheckNpe.checkEqual(((C20057313Tc) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    @Override // X.C20065113Wc
    public final String toString() {
        return CheckNpe.toStringFormat("RenderEvent:%s,%s,%s,%s,%s", LIZIZ());
    }

    @Override // X.C20065113Wc
    public final String LIZ() {
        return this.LIZIZ;
    }

    public C20057313Tc(String str, boolean z, boolean z2, boolean z3, int i) {
        super(str);
        this.LIZIZ = str;
        this.LIZJ = i;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = z3;
    }
}
