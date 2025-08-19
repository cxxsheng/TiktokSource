package com.bytedance.android.live.broadcast.bgbroadcast.game.link.sei;

import X.C0PM7;
import X.C0PM8;
import X.C0PM9;
import X.C641740OzZ;
import X.C671160QEd;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public final class ScreenLiveLinkSeiCreator {
    public final C0PM9 LIZ;
    public long LIZJ;
    public List<C641740OzZ> LIZLLL = new ArrayList();
    public final C0PM8 LIZIZ = new C0PM8() { // from class: X.0PM6
        @Override // X.C0PM8
        public final boolean LIZ(C641740OzZ c641740OzZ, C641740OzZ c641740OzZ2) {
            if (c641740OzZ == null || c641740OzZ2 == null) {
                return false;
            }
            String str = c641740OzZ.LIZIZ;
            String str2 = c641740OzZ2.LIZIZ;
            C0PM9 c0pm9 = this.LIZ.LIZ;
            if ((c0pm9 != null && c0pm9.getVolume(str) != this.LIZ.LIZ.getVolume(str2)) || !TextUtils.equals(str, str2) || !TextUtils.equals(c641740OzZ.LIZJ, c641740OzZ2.LIZJ) || c641740OzZ.LIZLLL != c641740OzZ2.LIZLLL || c641740OzZ.LJ != c641740OzZ2.LJ || c641740OzZ.LJFF != c641740OzZ2.LJFF || c641740OzZ.LJI != c641740OzZ2.LJI || c641740OzZ.LJII != c641740OzZ2.LJII || c641740OzZ.LJIIJ != c641740OzZ2.LJIIJ || c641740OzZ.LJIIIIZZ != c641740OzZ2.LJIIIIZZ) {
                return false;
            }
            return true;
        }
    };

    static {
        C671160QEd c671160QEd = C671160QEd.LIZ;
        c671160QEd.getClass();
        ((Number) C671160QEd.LJIILIIL.getValue(c671160QEd, C671160QEd.LIZIZ[11])).floatValue();
    }

    public ScreenLiveLinkSeiCreator(C0PM7 c0pm7) {
        this.LIZ = c0pm7;
    }
}
