package X;

import androidx.compose.ui.text.MultiParagraphIntrinsics;
import androidx.compose.ui.unit.LayoutDirection;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;
import kotlin.ULong;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0FCH, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FCH {
    public final InterfaceC376370EiW LIZ;
    public final InterfaceC371120Ea3 LIZIZ;
    public final LayoutDirection LIZJ;
    public final C0FCG LIZLLL;

    public C0FCH(InterfaceC376370EiW interfaceC376370EiW, InterfaceC371120Ea3 interfaceC371120Ea3, LayoutDirection layoutDirection, int i) {
        C0FCG c0fcg;
        this.LIZ = interfaceC376370EiW;
        this.LIZIZ = interfaceC371120Ea3;
        this.LIZJ = layoutDirection;
        if (i > 0) {
            c0fcg = new C0FCG(i);
        } else {
            c0fcg = null;
        }
        this.LIZLLL = c0fcg;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C391700FHh LIZ(C0FCH c0fch, String str, C0FI8 c0fi8, int i, int i2) {
        int i3;
        boolean z;
        long jLIZ;
        LayoutDirection layoutDirection;
        InterfaceC371120Ea3 interfaceC371120Ea3;
        C391700FHh c391700FHh;
        int i4 = i;
        C0FI8 c0fi82 = c0fi8;
        if ((i2 & 2) != 0) {
            c0fi82 = C0FI8.LIZLLL;
        }
        if ((i2 & 4) != 0) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        if ((i2 & 8) != 0) {
            z = true;
        } else {
            z = false;
        }
        int i5 = i2 & 16;
        int iCoerceIn = UserPublishActiveness.INVALID_VALUE;
        if (i5 != 0) {
            i4 = UserPublishActiveness.INVALID_VALUE;
        }
        if ((i2 & 32) != 0) {
            jLIZ = C0F42.LIZ(0, UserPublishActiveness.INVALID_VALUE, 0, UserPublishActiveness.INVALID_VALUE);
        } else {
            jLIZ = 0;
        }
        InterfaceC376370EiW interfaceC376370EiW = null;
        if ((i2 & 64) != 0) {
            layoutDirection = c0fch.LIZJ;
        } else {
            layoutDirection = null;
        }
        if ((i2 & 128) != 0) {
            interfaceC371120Ea3 = c0fch.LIZIZ;
        } else {
            interfaceC371120Ea3 = null;
        }
        if ((i2 & 256) != 0) {
            interfaceC376370EiW = c0fch.LIZ;
        }
        c0fch.getClass();
        C391850FHw c391850FHw = new C391850FHw(str);
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        final C0FHM c0fhm = new C0FHM(c391850FHw, c0fi82, listEmptyList, i4, z, i3, interfaceC371120Ea3, layoutDirection, interfaceC376370EiW, jLIZ);
        C0FCG c0fcg = c0fch.LIZLLL;
        if (c0fcg != null && (c391700FHh = (C391700FHh) c0fcg.LIZ.LIZ(new Object(c0fhm) { // from class: X.0FHO
            public final C0FHM LIZ;

            public final int hashCode() {
                int i6;
                int i7;
                int i8;
                int iHashCode;
                int iHashCode2;
                int iFloatToIntBits;
                int iHashCode3;
                int iHashCode4;
                int i9;
                C0FHM c0fhm2 = this.LIZ;
                int iHashCode5 = c0fhm2.LIZ.hashCode() * 31;
                C0FI8 c0fi83 = c0fhm2.LIZIZ;
                C0FI9 c0fi9 = c0fi83.LIZ;
                int iLIZLLL = C0FIR.LIZLLL(c0fi9.LIZIZ) * 31;
                C387540F1h c387540F1h = c0fi9.LIZJ;
                int iHashCode6 = 0;
                if (c387540F1h != null) {
                    i6 = c387540F1h.a;
                } else {
                    i6 = 0;
                }
                int i10 = (iLIZLLL + i6) * 31;
                C0FD4 c0fd4 = c0fi9.LIZLLL;
                if (c0fd4 != null) {
                    i7 = c0fd4.LIZ;
                } else {
                    i7 = 0;
                }
                int i11 = (i10 + i7) * 31;
                C0FIK c0fik = c0fi9.LJ;
                if (c0fik != null) {
                    i8 = c0fik.LIZ;
                } else {
                    i8 = 0;
                }
                int i12 = (i11 + i8) * 31;
                C0FOV c0fov = c0fi9.LJFF;
                if (c0fov != null) {
                    iHashCode = c0fov.hashCode();
                } else {
                    iHashCode = 0;
                }
                int i13 = (i12 + iHashCode) * 31;
                String str2 = c0fi9.LJI;
                if (str2 != null) {
                    iHashCode2 = str2.hashCode();
                } else {
                    iHashCode2 = 0;
                }
                int iLIZLLL2 = (((i13 + iHashCode2) * 31) + C0FIR.LIZLLL(c0fi9.LJII)) * 31;
                C369730EUu c369730EUu = c0fi9.LJIIIIZZ;
                if (c369730EUu != null) {
                    iFloatToIntBits = Float.floatToIntBits(c369730EUu.LIZ);
                } else {
                    iFloatToIntBits = 0;
                }
                int i14 = (iLIZLLL2 + iFloatToIntBits) * 31;
                C0FIZ c0fiz = c0fi9.LJIIIZ;
                if (c0fiz != null) {
                    iHashCode3 = c0fiz.hashCode();
                } else {
                    iHashCode3 = 0;
                }
                int i15 = (i14 + iHashCode3) * 31;
                C0FIV c0fiv = c0fi9.LJIIJ;
                if (c0fiv != null) {
                    iHashCode4 = c0fiv.hashCode();
                } else {
                    iHashCode4 = 0;
                }
                int i16 = (i15 + iHashCode4) * 31;
                long j = c0fi9.LJIIJJI;
                int i17 = C0FBA.LJIIIIZZ;
                int iM2052hashCodeimpl = (((i16 + ULong.m2052hashCodeimpl(j)) * 31 * 31) + c0fi83.LIZIZ.hashCode()) * 31;
                C0FHX c0fhx = c0fi83.LIZJ;
                if (c0fhx != null) {
                    iHashCode6 = c0fhx.hashCode();
                }
                int iHashCode7 = (((((iHashCode5 + iM2052hashCodeimpl + iHashCode6) * 31) + c0fhm2.LIZJ.hashCode()) * 31) + c0fhm2.LIZLLL) * 31;
                if (c0fhm2.LJ) {
                    i9 = 1231;
                } else {
                    i9 = 1237;
                }
                return ((((((((((((iHashCode7 + i9) * 31) + c0fhm2.LJFF) * 31) + c0fhm2.LJI.hashCode()) * 31) + c0fhm2.LJII.hashCode()) * 31) + c0fhm2.LJIIIIZZ.hashCode()) * 31) + C0F43.LJII(c0fhm2.LJIIIZ)) * 31) + C0F43.LJI(c0fhm2.LJIIIZ);
            }

            {
                this.LIZ = c0fhm;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0FHO)) {
                    return false;
                }
                C0FHM c0fhm2 = this.LIZ;
                C0FHO c0fho = (C0FHO) obj;
                if (!Intrinsics.areEqual(c0fhm2.LIZ, c0fho.LIZ.LIZ) || !c0fhm2.LIZIZ.LIZJ(c0fho.LIZ.LIZIZ) || !Intrinsics.areEqual(c0fhm2.LIZJ, c0fho.LIZ.LIZJ)) {
                    return false;
                }
                int i6 = c0fhm2.LIZLLL;
                C0FHM c0fhm3 = c0fho.LIZ;
                if (i6 != c0fhm3.LIZLLL || c0fhm2.LJ != c0fhm3.LJ || c0fhm2.LJFF != c0fhm3.LJFF || !Intrinsics.areEqual(c0fhm2.LJI, c0fhm3.LJI)) {
                    return false;
                }
                LayoutDirection layoutDirection2 = c0fhm2.LJII;
                C0FHM c0fhm4 = c0fho.LIZ;
                if (layoutDirection2 == c0fhm4.LJII && c0fhm2.LJIIIIZZ == c0fhm4.LJIIIIZZ && C0F43.LJII(c0fhm2.LJIIIZ) == C0F43.LJII(c0fho.LIZ.LJIIIZ) && C0F43.LJI(c0fhm2.LJIIIZ) == C0F43.LJI(c0fho.LIZ.LJIIIZ)) {
                    return true;
                }
                return false;
            }
        })) != null && !c391700FHh.LIZIZ.LIZ.LIZ()) {
            return new C391700FHh(c0fhm, c391700FHh.LIZIZ, C0F42.LIZJ(jLIZ, C386400Eyh.LIZ((int) Math.ceil(c391700FHh.LIZIZ.LIZLLL), (int) Math.ceil(c391700FHh.LIZIZ.LJ))));
        }
        MultiParagraphIntrinsics multiParagraphIntrinsics = new MultiParagraphIntrinsics(c391850FHw, C0FI6.LIZ(c0fi82, layoutDirection), listEmptyList, interfaceC371120Ea3, interfaceC376370EiW);
        int iLJIIIZ = C0F43.LJIIIZ(jLIZ);
        if (z && C0F43.LIZLLL(jLIZ)) {
            iCoerceIn = C0F43.LJII(jLIZ);
        }
        if (iLJIIIZ != iCoerceIn) {
            iCoerceIn = RangesKt___RangesKt.coerceIn((int) Math.ceil(multiParagraphIntrinsics.LIZJ()), iLJIIIZ, iCoerceIn);
        }
        C391700FHh c391700FHh2 = new C391700FHh(c0fhm, new C391690FHg(multiParagraphIntrinsics, C0F42.LIZ(0, iCoerceIn, 0, C0F43.LJI(jLIZ)), i4, false), C0F42.LIZJ(jLIZ, C386400Eyh.LIZ((int) Math.ceil(r11.LIZLLL), (int) Math.ceil(r11.LJ))));
        C0FCG c0fcg2 = c0fch.LIZLLL;
        if (c0fcg2 == null) {
            return c391700FHh2;
        }
        c0fcg2.LIZ.LIZIZ(new Object(c0fhm) { // from class: X.0FHO
            public final C0FHM LIZ;

            public final int hashCode() {
                int i6;
                int i7;
                int i8;
                int iHashCode;
                int iHashCode2;
                int iFloatToIntBits;
                int iHashCode3;
                int iHashCode4;
                int i9;
                C0FHM c0fhm2 = this.LIZ;
                int iHashCode5 = c0fhm2.LIZ.hashCode() * 31;
                C0FI8 c0fi83 = c0fhm2.LIZIZ;
                C0FI9 c0fi9 = c0fi83.LIZ;
                int iLIZLLL = C0FIR.LIZLLL(c0fi9.LIZIZ) * 31;
                C387540F1h c387540F1h = c0fi9.LIZJ;
                int iHashCode6 = 0;
                if (c387540F1h != null) {
                    i6 = c387540F1h.a;
                } else {
                    i6 = 0;
                }
                int i10 = (iLIZLLL + i6) * 31;
                C0FD4 c0fd4 = c0fi9.LIZLLL;
                if (c0fd4 != null) {
                    i7 = c0fd4.LIZ;
                } else {
                    i7 = 0;
                }
                int i11 = (i10 + i7) * 31;
                C0FIK c0fik = c0fi9.LJ;
                if (c0fik != null) {
                    i8 = c0fik.LIZ;
                } else {
                    i8 = 0;
                }
                int i12 = (i11 + i8) * 31;
                C0FOV c0fov = c0fi9.LJFF;
                if (c0fov != null) {
                    iHashCode = c0fov.hashCode();
                } else {
                    iHashCode = 0;
                }
                int i13 = (i12 + iHashCode) * 31;
                String str2 = c0fi9.LJI;
                if (str2 != null) {
                    iHashCode2 = str2.hashCode();
                } else {
                    iHashCode2 = 0;
                }
                int iLIZLLL2 = (((i13 + iHashCode2) * 31) + C0FIR.LIZLLL(c0fi9.LJII)) * 31;
                C369730EUu c369730EUu = c0fi9.LJIIIIZZ;
                if (c369730EUu != null) {
                    iFloatToIntBits = Float.floatToIntBits(c369730EUu.LIZ);
                } else {
                    iFloatToIntBits = 0;
                }
                int i14 = (iLIZLLL2 + iFloatToIntBits) * 31;
                C0FIZ c0fiz = c0fi9.LJIIIZ;
                if (c0fiz != null) {
                    iHashCode3 = c0fiz.hashCode();
                } else {
                    iHashCode3 = 0;
                }
                int i15 = (i14 + iHashCode3) * 31;
                C0FIV c0fiv = c0fi9.LJIIJ;
                if (c0fiv != null) {
                    iHashCode4 = c0fiv.hashCode();
                } else {
                    iHashCode4 = 0;
                }
                int i16 = (i15 + iHashCode4) * 31;
                long j = c0fi9.LJIIJJI;
                int i17 = C0FBA.LJIIIIZZ;
                int iM2052hashCodeimpl = (((i16 + ULong.m2052hashCodeimpl(j)) * 31 * 31) + c0fi83.LIZIZ.hashCode()) * 31;
                C0FHX c0fhx = c0fi83.LIZJ;
                if (c0fhx != null) {
                    iHashCode6 = c0fhx.hashCode();
                }
                int iHashCode7 = (((((iHashCode5 + iM2052hashCodeimpl + iHashCode6) * 31) + c0fhm2.LIZJ.hashCode()) * 31) + c0fhm2.LIZLLL) * 31;
                if (c0fhm2.LJ) {
                    i9 = 1231;
                } else {
                    i9 = 1237;
                }
                return ((((((((((((iHashCode7 + i9) * 31) + c0fhm2.LJFF) * 31) + c0fhm2.LJI.hashCode()) * 31) + c0fhm2.LJII.hashCode()) * 31) + c0fhm2.LJIIIIZZ.hashCode()) * 31) + C0F43.LJII(c0fhm2.LJIIIZ)) * 31) + C0F43.LJI(c0fhm2.LJIIIZ);
            }

            {
                this.LIZ = c0fhm;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0FHO)) {
                    return false;
                }
                C0FHM c0fhm2 = this.LIZ;
                C0FHO c0fho = (C0FHO) obj;
                if (!Intrinsics.areEqual(c0fhm2.LIZ, c0fho.LIZ.LIZ) || !c0fhm2.LIZIZ.LIZJ(c0fho.LIZ.LIZIZ) || !Intrinsics.areEqual(c0fhm2.LIZJ, c0fho.LIZ.LIZJ)) {
                    return false;
                }
                int i6 = c0fhm2.LIZLLL;
                C0FHM c0fhm3 = c0fho.LIZ;
                if (i6 != c0fhm3.LIZLLL || c0fhm2.LJ != c0fhm3.LJ || c0fhm2.LJFF != c0fhm3.LJFF || !Intrinsics.areEqual(c0fhm2.LJI, c0fhm3.LJI)) {
                    return false;
                }
                LayoutDirection layoutDirection2 = c0fhm2.LJII;
                C0FHM c0fhm4 = c0fho.LIZ;
                if (layoutDirection2 == c0fhm4.LJII && c0fhm2.LJIIIIZZ == c0fhm4.LJIIIIZZ && C0F43.LJII(c0fhm2.LJIIIZ) == C0F43.LJII(c0fho.LIZ.LJIIIZ) && C0F43.LJI(c0fhm2.LJIIIZ) == C0F43.LJI(c0fho.LIZ.LJIIIZ)) {
                    return true;
                }
                return false;
            }
        }, c391700FHh2);
        return c391700FHh2;
    }
}
