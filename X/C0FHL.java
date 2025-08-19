package X;

import androidx.compose.ui.text.MultiParagraphIntrinsics;
import androidx.compose.ui.unit.LayoutDirection;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0FHL, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FHL {
    public C391850FHw LIZ;
    public C0FI8 LIZIZ;
    public InterfaceC376370EiW LIZJ;
    public int LIZLLL;
    public boolean LJ;
    public int LJFF;
    public int LJI;
    public List<C391860FHx<C0FIF>> LJII;
    public C391640FHb LJIIIIZZ;
    public InterfaceC371120Ea3 LJIIJ;
    public MultiParagraphIntrinsics LJIIJJI;
    public LayoutDirection LJIIL;
    public C391700FHh LJIILIIL;
    public long LJIIIZ = C0FHS.LIZ;
    public int LJIILJJIL = -1;
    public int LJIILL = -1;

    public final MultiParagraphIntrinsics LIZLLL(LayoutDirection layoutDirection) {
        MultiParagraphIntrinsics multiParagraphIntrinsics = this.LJIIJJI;
        if (multiParagraphIntrinsics == null || layoutDirection != this.LJIIL || multiParagraphIntrinsics.LIZ()) {
            this.LJIIL = layoutDirection;
            C391850FHw c391850FHw = this.LIZ;
            C0FI8 c0fi8LIZ = C0FI6.LIZ(this.LIZIZ, layoutDirection);
            InterfaceC371120Ea3 interfaceC371120Ea3 = this.LJIIJ;
            Intrinsics.checkNotNull(interfaceC371120Ea3);
            InterfaceC376370EiW interfaceC376370EiW = this.LIZJ;
            List<C391860FHx<C0FIF>> listEmptyList = this.LJII;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            multiParagraphIntrinsics = new MultiParagraphIntrinsics(c391850FHw, c0fi8LIZ, listEmptyList, interfaceC371120Ea3, interfaceC376370EiW);
        }
        this.LJIIJJI = multiParagraphIntrinsics;
        return multiParagraphIntrinsics;
    }

    public final void LIZJ(InterfaceC371120Ea3 interfaceC371120Ea3) {
        long jFloatToRawIntBits;
        InterfaceC371120Ea3 interfaceC371120Ea32 = this.LJIIJ;
        if (interfaceC371120Ea3 != null) {
            int i = C0FHS.LIZIZ;
            float density = interfaceC371120Ea3.getDensity();
            float fontScale = interfaceC371120Ea3.getFontScale();
            jFloatToRawIntBits = (Float.floatToRawIntBits(fontScale) & 4294967295L) | (Float.floatToRawIntBits(density) << 32);
        } else {
            jFloatToRawIntBits = C0FHS.LIZ;
        }
        if (interfaceC371120Ea32 == null) {
            this.LJIIJ = interfaceC371120Ea3;
            this.LJIIIZ = jFloatToRawIntBits;
        } else {
            if (interfaceC371120Ea3 != null && this.LJIIIZ == jFloatToRawIntBits) {
                return;
            }
            this.LJIIJ = interfaceC371120Ea3;
            this.LJIIIZ = jFloatToRawIntBits;
            this.LJIIJJI = null;
            this.LJIILIIL = null;
            this.LJIILL = -1;
            this.LJIILJJIL = -1;
        }
    }

    public final int LIZ(int i, LayoutDirection layoutDirection) {
        int i2 = this.LJIILJJIL;
        int i3 = this.LJIILL;
        if (i == i2 && i2 != -1) {
            return i3;
        }
        int iLIZ = C0FHQ.LIZ(LIZIZ(C0F42.LIZ(0, i, 0, UserPublishActiveness.INVALID_VALUE), layoutDirection).LJ);
        this.LJIILJJIL = i;
        this.LJIILL = iLIZ;
        return iLIZ;
    }

    public final C391690FHg LIZIZ(long j, LayoutDirection layoutDirection) {
        int iCoerceAtLeast;
        MultiParagraphIntrinsics multiParagraphIntrinsicsLIZLLL = LIZLLL(layoutDirection);
        long jLIZ = C0FHN.LIZ(this.LIZLLL, multiParagraphIntrinsicsLIZLLL.LIZJ(), j, this.LJ);
        boolean z = this.LJ;
        int i = this.LIZLLL;
        int i2 = this.LJFF;
        boolean z2 = true;
        if (!z && i == 2) {
            iCoerceAtLeast = 1;
        } else {
            iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(i2, 1);
        }
        if (this.LIZLLL != 2) {
            z2 = false;
        }
        return new C391690FHg(multiParagraphIntrinsicsLIZLLL, jLIZ, iCoerceAtLeast, z2);
    }

    public final C391700FHh LJ(LayoutDirection layoutDirection, long j, C391690FHg c391690FHg) {
        float fMin = Math.min(c391690FHg.LIZ.LIZJ(), c391690FHg.LIZLLL);
        C391850FHw c391850FHw = this.LIZ;
        C0FI8 c0fi8 = this.LIZIZ;
        List<C391860FHx<C0FIF>> listEmptyList = this.LJII;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        int i = this.LJFF;
        boolean z = this.LJ;
        int i2 = this.LIZLLL;
        InterfaceC371120Ea3 interfaceC371120Ea3 = this.LJIIJ;
        Intrinsics.checkNotNull(interfaceC371120Ea3);
        return new C391700FHh(new C0FHM(c391850FHw, c0fi8, listEmptyList, i, z, i2, interfaceC371120Ea3, layoutDirection, this.LIZJ, j), c391690FHg, C0F42.LIZJ(j, C386400Eyh.LIZ(C0FHQ.LIZ(fMin), C0FHQ.LIZ(c391690FHg.LJ))));
    }

    public C0FHL(C391850FHw c391850FHw, C0FI8 c0fi8, InterfaceC376370EiW interfaceC376370EiW, int i, boolean z, int i2, int i3, List list) {
        this.LIZ = c391850FHw;
        this.LIZIZ = c0fi8;
        this.LIZJ = interfaceC376370EiW;
        this.LIZLLL = i;
        this.LJ = z;
        this.LJFF = i2;
        this.LJI = i3;
        this.LJII = list;
    }
}
