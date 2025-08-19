package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0F03, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F03 implements InterfaceC371120Ea3 {
    public final float a;
    public final float b;
    public final C0F04 c;

    public final Object[] LIZLLL() {
        return new Object[]{Float.valueOf(this.a), Float.valueOf(this.b), this.c};
    }

    @Override // X.InterfaceC371120Ea3
    public final /* synthetic */ long LJJII(long j) {
        return C386950Eza.LIZJ(this, j);
    }

    @Override // X.InterfaceC371120Ea3
    public final /* synthetic */ int LJJIJIIJIL(float f) {
        return C386950Eza.LIZ(f, this);
    }

    @Override // X.InterfaceC371120Ea3
    public final /* synthetic */ float LJJIJIL(long j) {
        return C386950Eza.LIZIZ(this, j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0F03) {
            return CheckNpe.checkEqual(((C0F03) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DensityWithConverter:%s,%s,%s", LIZLLL());
    }

    @Override // X.InterfaceC371120Ea3
    public final float getDensity() {
        return this.a;
    }

    @Override // X.InterfaceC371130Ea4
    public final float getFontScale() {
        return this.b;
    }

    @Override // X.InterfaceC371120Ea3
    public final float LJJLIIIJJIZ(float f) {
        return f * getDensity();
    }

    @Override // X.InterfaceC371120Ea3
    public final float LJLJL(int i) {
        return i / this.a;
    }

    @Override // X.InterfaceC371120Ea3
    public final float LJLJLJ(float f) {
        return f / getDensity();
    }

    public final long LJ(float f) {
        return C0FIE.LIZIZ(this.c.LIZIZ(f));
    }

    @Override // X.InterfaceC371120Ea3
    public final long LJJIIZI(float f) {
        return LJ(LJLJLJ(f));
    }

    @Override // X.InterfaceC371130Ea4
    public final float LJJJIL(long j) {
        if (C392090FIu.LIZ(C0FIR.LIZIZ(j), 4294967296L)) {
            return this.c.LIZ(C0FIR.LIZJ(j));
        }
        "Only Sp can convert to Px".toString();
        throw new IllegalStateException("Only Sp can convert to Px");
    }

    public C0F03(float f, float f2, C0F04 c0f04) {
        this.a = f;
        this.b = f2;
        this.c = c0f04;
    }
}
