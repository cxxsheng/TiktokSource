package X;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xQi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1822970xQi extends C1823170xR2 {
    public final String LJ;
    public final int LJFF;
    public final long LJI;
    public final int LJII;
    public final List<Long> LJIIIIZZ;
    public final int LJIIIZ;
    public final long LJIIJ;
    public final int LJIIJJI;
    public final Long LJIIL;
    public final Long LJIILIIL;
    public final String LJIILJJIL;
    public String LJIILL;
    public final String LJIILLIIL;
    public final C1823010xQm LJIIZILJ;

    public C1822970xQi() {
        this(0, 0, 0, 0L, 0, null, null, null, null, null, null, 16383);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1822970xQi)) {
            return false;
        }
        C1822970xQi c1822970xQi = (C1822970xQi) obj;
        return Intrinsics.areEqual(this.LJ, c1822970xQi.LJ) && this.LJFF == c1822970xQi.LJFF && this.LJI == c1822970xQi.LJI && this.LJII == c1822970xQi.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c1822970xQi.LJIIIIZZ) && this.LJIIIZ == c1822970xQi.LJIIIZ && this.LJIIJ == c1822970xQi.LJIIJ && this.LJIIJJI == c1822970xQi.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c1822970xQi.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1822970xQi.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1822970xQi.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c1822970xQi.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c1822970xQi.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c1822970xQi.LJIIZILJ);
    }

    public final int hashCode() {
        String str = this.LJ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LJFF) * 31;
        long j = this.LJI;
        int iHashCode2 = (((((((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.LJII) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ) * 31;
        long j2 = this.LJIIJ;
        int i = (((iHashCode2 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LJIIJJI) * 31;
        Long l = this.LJIIL;
        int iHashCode3 = (i + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LJIILIIL;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str2 = this.LJIILJJIL;
        return ((((((iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LJIILL.hashCode()) * 31) + this.LJIILLIIL.hashCode()) * 31) + this.LJIIZILJ.hashCode();
    }

    public final String toString() {
        return "XRStickerOperation(_roomId=" + this.LJ + ", _businessId=" + this.LJFF + ", _sequenceId=" + this.LJI + ", _businessMethod=" + this.LJII + ", _toUids=" + this.LJIIIIZZ + ", actionFrom=" + this.LJIIIZ + ", fromImUid=" + this.LJIIJ + ", actionType=" + this.LJIIJJI + ", fromSequenceId=" + this.LJIIL + ", originSequenceId=" + this.LJIILIIL + ", resourceId=" + this.LJIILJJIL + ", effectId=" + this.LJIILL + ", panel=" + this.LJIILLIIL + ", extraData=" + this.LJIIZILJ + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1822970xQi(int i, int i2, int i3, long j, int i4, Long l, Long l2, String str, String str2, String str3, C1823010xQm c1823010xQm, int i5) {
        long jCurrentTimeMillis;
        List<Long> _toUids;
        long j2 = j;
        int i6 = i3;
        String effectId = str2;
        int i7 = i2;
        String str4 = str;
        Long l3 = l2;
        Long l4 = l;
        C1823010xQm extraData = c1823010xQm;
        int i8 = (i5 & 2) != 0 ? 0 : i;
        if ((i5 & 4) != 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        i7 = (i5 & 8) != 0 ? 0 : i7;
        if ((i5 & 16) != 0) {
            _toUids = CollectionsKt__CollectionsKt.emptyList();
        } else {
            _toUids = null;
        }
        i6 = (i5 & 32) != 0 ? 0 : i6;
        j2 = (i5 & 64) != 0 ? 0L : j2;
        int i9 = (i5 & 128) == 0 ? i4 : 0;
        l4 = (i5 & 256) != 0 ? null : l4;
        l3 = (i5 & 512) != 0 ? null : l3;
        str4 = (i5 & 1024) != 0 ? null : str4;
        effectId = (i5 & 2048) != 0 ? "" : effectId;
        String panel = (i5 & 4096) == 0 ? str3 : "";
        extraData = (i5 & 8192) != 0 ? new C1823010xQm(0L, 7) : extraData;
        Intrinsics.checkNotNullParameter(_toUids, "_toUids");
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        super(i8, i7, jCurrentTimeMillis, _toUids);
        this.LJ = null;
        this.LJFF = i8;
        this.LJI = jCurrentTimeMillis;
        this.LJII = i7;
        this.LJIIIIZZ = _toUids;
        this.LJIIIZ = i6;
        this.LJIIJ = j2;
        this.LJIIJJI = i9;
        this.LJIIL = l4;
        this.LJIILIIL = l3;
        this.LJIILJJIL = str4;
        this.LJIILL = effectId;
        this.LJIILLIIL = panel;
        this.LJIIZILJ = extraData;
    }
}
