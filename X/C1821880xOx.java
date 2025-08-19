package X;

import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "旧版小窗/上下屏位置监测", replaceWith = @ReplaceWith(expression = "XrRegionDetectScaleViewListener", imports = {}))
/* renamed from: X.0xOx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1821880xOx extends AbstractC1821840xOt {
    public boolean LJIIIZ;

    @Override // X.AbstractC1821840xOt
    public final float LJIIJJI() {
        return 1.0f;
    }

    @Override // X.AbstractC1821840xOt
    public final void LJIIIZ(Float f) {
        this.LIZ.animate();
        throw null;
    }

    @Override // X.AbstractC1821840xOt, X.InterfaceC1823720xRv
    public final void LIZIZ(int i, int i2) {
        if (!this.LIZJ) {
            return;
        }
        if (this.LJIIIZ) {
            this.LJIIIZ = false;
            this.LJ = i;
            this.LJFF = i2;
            this.LJI = this.LIZ.getTranslationX();
            this.LJII = this.LIZ.getTranslationY();
        }
        throw null;
    }

    @Override // X.AbstractC1821840xOt, X.InterfaceC1823720xRv
    public final void LJI(int i, int i2) {
        if (!this.LIZJ) {
            return;
        }
        this.LJ = i;
        this.LJFF = i2;
        this.LJI = this.LIZ.getTranslationX();
        this.LJII = this.LIZ.getTranslationY();
        Intrinsics.checkNotNull(this.LIZ, "null cannot be cast to non-null type com.bytedance.android.xr.business.floatwindow.MovedRelativeLayout");
        throw null;
    }
}
