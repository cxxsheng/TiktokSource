package X;

import android.graphics.drawable.GradientDrawable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zg0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1909330zg0 implements InterfaceC1909320zfz {
    public final GradientDrawable LIZ;

    @Override // X.InterfaceC1909320zfz
    public final void setCornerRadius(float f) {
        this.LIZ.setCornerRadius(f);
    }

    @Override // X.InterfaceC1909320zfz
    public final void setSolidColor(int i) {
        this.LIZ.setColor(i);
    }

    public C1909330zg0(GradientDrawable target) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.LIZ = target;
    }

    @Override // X.InterfaceC1909320zfz
    public final void LIZ(AbstractC1909300zfx value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ.setShape(value.LIZ);
    }

    @Override // X.InterfaceC1909320zfz
    public final void setColors(int[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ.setColors(value);
    }

    @Override // X.InterfaceC1909320zfz
    public final void setOrientation(GradientDrawable.Orientation value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ.setOrientation(value);
    }

    @Override // X.InterfaceC1909320zfz
    public final C0URR stroke(Function1<? super C0URR, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        C0URR c0urr = new C0URR(0);
        init.invoke(c0urr);
        this.LIZ.setStroke(c0urr.LIZ, c0urr.LIZIZ, 0.0f, 0.0f);
        return c0urr;
    }

    @Override // X.InterfaceC1909320zfz
    public final C1759110vli corners(Function1<? super C1759110vli, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        C1759110vli c1759110vli = new C1759110vli(0);
        init.invoke(c1759110vli);
        this.LIZ.setCornerRadii(new float[]{c1759110vli.LIZIZ(c1759110vli.LIZIZ), c1759110vli.LIZIZ(c1759110vli.LIZIZ), c1759110vli.LIZIZ(c1759110vli.LIZJ), c1759110vli.LIZIZ(c1759110vli.LIZJ), c1759110vli.LIZIZ(Float.NaN), c1759110vli.LIZIZ(Float.NaN), c1759110vli.LIZIZ(Float.NaN), c1759110vli.LIZIZ(Float.NaN)});
        return c1759110vli;
    }
}
