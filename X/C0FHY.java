package X;

import androidx.compose.ui.text.AndroidParagraph;
import androidx.compose.ui.unit.LayoutDirection;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0FHY, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FHY {
    public String LIZ;
    public C0FI8 LIZIZ;
    public InterfaceC376370EiW LIZJ;
    public int LIZLLL;
    public boolean LJ;
    public int LJFF;
    public int LJI;
    public InterfaceC371120Ea3 LJIIIIZZ;
    public AndroidParagraph LJIIIZ;
    public boolean LJIIJ;
    public C391640FHb LJIIL;
    public InterfaceC391670FHe LJIILIIL;
    public LayoutDirection LJIILJJIL;
    public long LJII = C0FHS.LIZ;
    public long LJIIJJI = C386400Eyh.LIZ(0, 0);
    public long LJIILL = C0F41.LIZJ(0, 0);
    public int LJIILLIIL = -1;
    public int LJIIZILJ = -1;

    public final void LIZJ() {
        this.LJIIIZ = null;
        this.LJIILIIL = null;
        this.LJIILJJIL = null;
        this.LJIILLIIL = -1;
        this.LJIIZILJ = -1;
        this.LJIILL = C0F41.LIZJ(0, 0);
        this.LJIIJJI = C386400Eyh.LIZ(0, 0);
        this.LJIIJ = false;
    }

    public final void LIZLLL(InterfaceC371120Ea3 interfaceC371120Ea3) {
        long jFloatToRawIntBits;
        InterfaceC371120Ea3 interfaceC371120Ea32 = this.LJIIIIZZ;
        if (interfaceC371120Ea3 != null) {
            int i = C0FHS.LIZIZ;
            float density = interfaceC371120Ea3.getDensity();
            float fontScale = interfaceC371120Ea3.getFontScale();
            jFloatToRawIntBits = (Float.floatToRawIntBits(fontScale) & 4294967295L) | (Float.floatToRawIntBits(density) << 32);
        } else {
            jFloatToRawIntBits = C0FHS.LIZ;
        }
        if (interfaceC371120Ea32 == null) {
            this.LJIIIIZZ = interfaceC371120Ea3;
            this.LJII = jFloatToRawIntBits;
        } else {
            if (interfaceC371120Ea3 != null && this.LJII == jFloatToRawIntBits) {
                return;
            }
            this.LJIIIIZZ = interfaceC371120Ea3;
            this.LJII = jFloatToRawIntBits;
            LIZJ();
        }
    }

    public final InterfaceC391670FHe LJ(LayoutDirection layoutDirection) {
        InterfaceC391670FHe c0fiu = this.LJIILIIL;
        if (c0fiu == null || layoutDirection != this.LJIILJJIL || c0fiu.LIZ()) {
            this.LJIILJJIL = layoutDirection;
            String str = this.LIZ;
            C0FI8 c0fi8LIZ = C0FI6.LIZ(this.LIZIZ, layoutDirection);
            InterfaceC371120Ea3 interfaceC371120Ea3 = this.LJIIIIZZ;
            Intrinsics.checkNotNull(interfaceC371120Ea3);
            c0fiu = new C0FIU(c0fi8LIZ, this.LIZJ, interfaceC371120Ea3, str, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
        }
        this.LJIILIIL = c0fiu;
        return c0fiu;
    }

    public final int LIZ(int i, LayoutDirection layoutDirection) {
        int i2 = this.LJIILLIIL;
        int i3 = this.LJIIZILJ;
        if (i == i2 && i2 != -1) {
            return i3;
        }
        int iLIZ = C0FHQ.LIZ(LIZIZ(C0F42.LIZ(0, i, 0, UserPublishActiveness.INVALID_VALUE), layoutDirection).getHeight());
        this.LJIILLIIL = i;
        this.LJIIZILJ = iLIZ;
        return iLIZ;
    }

    public final AndroidParagraph LIZIZ(long j, LayoutDirection layoutDirection) {
        int iCoerceAtLeast;
        boolean z;
        InterfaceC391670FHe interfaceC391670FHeLJ = LJ(layoutDirection);
        long jLIZ = C0FHN.LIZ(this.LIZLLL, interfaceC391670FHeLJ.LIZJ(), j, this.LJ);
        boolean z2 = this.LJ;
        int i = this.LIZLLL;
        int i2 = this.LJFF;
        if (!z2 && i == 2) {
            iCoerceAtLeast = 1;
        } else {
            iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(i2, 1);
        }
        if (this.LIZLLL == 2) {
            z = true;
        } else {
            z = false;
        }
        Intrinsics.checkNotNull(interfaceC391670FHeLJ, "null cannot be cast to non-null type androidx.compose.ui.text.platform.AndroidParagraphIntrinsics");
        return new AndroidParagraph((C0FIU) interfaceC391670FHeLJ, iCoerceAtLeast, z, jLIZ);
    }

    public C0FHY(String str, C0FI8 c0fi8, InterfaceC376370EiW interfaceC376370EiW, int i, boolean z, int i2, int i3) {
        this.LIZ = str;
        this.LIZIZ = c0fi8;
        this.LIZJ = interfaceC376370EiW;
        this.LIZLLL = i;
        this.LJ = z;
        this.LJFF = i2;
        this.LJI = i3;
    }
}
