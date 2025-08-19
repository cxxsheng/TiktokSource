package X;

import androidx.compose.ui.unit.LayoutDirection;

/* renamed from: X.0F8O, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F8O implements InterfaceC371120Ea3 {
    public C0F8W a = new C0F8W() { // from class: X.0F8U
        public static final long b = C387000Ezf.LIZJ;
        public static final LayoutDirection c = LayoutDirection.Ltr;
        public static final C373280EdX d = new C373280EdX(1.0f, 1.0f);

        @Override // X.C0F8W
        public final long LIZIZ() {
            return b;
        }

        @Override // X.C0F8W
        public final InterfaceC371120Ea3 getDensity() {
            return d;
        }

        @Override // X.C0F8W
        public final LayoutDirection getLayoutDirection() {
            return c;
        }
    };
    public C0F8V b;

    public final /* synthetic */ long LIZLLL(float f) {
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

    public final long LIZIZ() {
        return this.a.LIZIZ();
    }

    @Override // X.InterfaceC371120Ea3
    public final float getDensity() {
        return this.a.getDensity().getDensity();
    }

    @Override // X.InterfaceC371130Ea4
    public final float getFontScale() {
        return this.a.getDensity().getFontScale();
    }

    @Override // X.InterfaceC371120Ea3
    public final float LJJLIIIJJIZ(float f) {
        return f * getDensity();
    }

    @Override // X.InterfaceC371120Ea3
    public final float LJLJL(int i) {
        return i / getDensity();
    }

    @Override // X.InterfaceC371120Ea3
    public final float LJLJLJ(float f) {
        return f / getDensity();
    }

    @Override // X.InterfaceC371120Ea3
    public final long LJJIIZI(float f) {
        return LIZLLL(LJLJLJ(f));
    }
}
