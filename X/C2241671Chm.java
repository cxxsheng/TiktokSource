package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.socialnotice.quick.vm.BaseNoticeVM;

/* renamed from: X.1Chm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2241671Chm extends BaseNoticeVM<C159N> {
    public final boolean e = C205160159n.LIZIZ();

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.vm.BaseNoticeVM
    public final C0LRA dl1() {
        return new C159N();
    }

    public final boolean fl1() {
        int iIntValue;
        int i;
        int iIntValue2;
        Integer numLIZ;
        C2241441ChP c2241441ChP;
        Integer numLIZJ;
        C2241701Chp.LIZ.getClass();
        C2241691Cho c2241691Cho = C2241701Chp.LIZIZ;
        if (c2241691Cho != null && (numLIZJ = c2241691Cho.LIZJ()) != null) {
            iIntValue = numLIZJ.intValue();
        } else {
            iIntValue = 10;
        }
        if (!this.e || C2241431ChO.LIZ(this.c) != 64) {
            return false;
        }
        C2241141Cgv c2241141Cgv = this.c;
        if (c2241141Cgv != null && (c2241441ChP = c2241141Cgv.b) != null) {
            i = c2241441ChP.LJII;
        } else {
            i = -1;
        }
        if (i < iIntValue && C158Z.LIZIZ.LJJ().getFirst().intValue() < iIntValue) {
            return false;
        }
        Keva keva = C2241681Chn.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis() - C2241681Chn.LIZ.getLong(C2241681Chn.LIZ(), 0L);
        if (c2241691Cho != null && (numLIZ = c2241691Cho.LIZ()) != null) {
            iIntValue2 = numLIZ.intValue();
        } else {
            iIntValue2 = 7;
        }
        if (jCurrentTimeMillis <= iIntValue2 * 24 * 60 * 60 * 1000) {
            return false;
        }
        return true;
    }
}
