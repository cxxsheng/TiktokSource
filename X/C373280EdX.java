package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0EdX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C373280EdX implements InterfaceC371120Ea3 {
    public final float a;
    public final float b;

    public final Object[] LIZLLL() {
        return new Object[]{Float.valueOf(this.a), Float.valueOf(this.b)};
    }

    public final /* synthetic */ long LJ(float f) {
        return C0F05.LIZIZ(this, f);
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

    @Override // X.InterfaceC371130Ea4
    public final /* synthetic */ float LJJJIL(long j) {
        return C0F05.LIZ(this, j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C373280EdX) {
            return CheckNpe.checkEqual(((C373280EdX) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DensityImpl:%s,%s", LIZLLL());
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

    @Override // X.InterfaceC371120Ea3
    public final long LJJIIZI(float f) {
        return LJ(LJLJLJ(f));
    }

    public C373280EdX(float f, float f2) {
        this.a = f;
        this.b = f2;
    }
}
