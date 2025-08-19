package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gpf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1184960gpf {
    public final SearchResultParam LIZ;
    public long LIZIZ;
    public long LIZJ;
    public int LIZLLL;
    public String LJ;
    public boolean LJFF;
    public boolean LJI;
    public String LJII;
    public int LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public String LJIIJJI;

    public final void LIZLLL() {
        if (Intrinsics.areEqual(this, C1185000gpj.LIZ)) {
            return;
        }
        long j = this.LIZJ;
        if (j == 0) {
            j = this.LIZIZ;
        }
        this.LIZLLL = (int) (System.currentTimeMillis() - j);
    }

    public final void LJ() {
        if (Intrinsics.areEqual(this, C1185000gpj.LIZ)) {
            return;
        }
        long j = this.LIZJ;
        if (j == 0) {
            j = this.LIZIZ;
        }
        this.LIZLLL = (int) (System.currentTimeMillis() - j);
    }

    public final void LIZ() {
        SearchResultParam searchResultParam;
        String str;
        int i;
        int i2;
        if (!Intrinsics.areEqual(this, C1185000gpj.LIZ) && (searchResultParam = this.LIZ) != null) {
            Map<String, C1184960gpf> map = C1184950gpe.LIZ;
            C1184960gpf c1184960gpf = (C1184960gpf) ((LinkedHashMap) map).get(C1185000gpj.LIZ(searchResultParam));
            if (c1184960gpf != null) {
                try {
                    if (c1184960gpf.LIZIZ != 0) {
                        try {
                            C1184980gph c1184980gph = new C1184980gph();
                            c1184980gph.LJ.LJII(c1184960gpf.LJIIJJI);
                            C1184970gpg c1184970gpg = c1184980gph.LJ;
                            if (c1184960gpf.LJFF) {
                                str = "0";
                            } else {
                                str = ProfileManager.VERSION;
                            }
                            c1184970gpg.LJFF(str);
                            C1184970gpg c1184970gpg2 = c1184980gph.LJ;
                            int i3 = 1;
                            if (c1184960gpf.LJIIIZ) {
                                i = 1;
                            } else {
                                i = 0;
                            }
                            c1184970gpg2.LJI(i);
                            C1184970gpg c1184970gpg3 = c1184980gph.LJ;
                            if (c1184960gpf.LJIIJ) {
                                i2 = 1;
                            } else {
                                i2 = 0;
                            }
                            c1184970gpg3.LIZJ(i2);
                            C1184970gpg c1184970gpg4 = c1184980gph.LJ;
                            if (!c1184960gpf.LJI) {
                                i3 = 0;
                            }
                            c1184970gpg4.LIZLLL(i3);
                            c1184980gph.LJ.LJIIIIZZ(String.valueOf(0));
                            c1184980gph.LJ.LIZIZ();
                            c1184980gph.LJ.LJ(c1184960gpf.LJIIIIZZ);
                            c1184980gph.LJFF.LIZIZ(c1184960gpf.LIZLLL);
                            c1184980gph.LJI.LIZLLL(c1184960gpf.LJ);
                            c1184980gph.LJI.LIZJ(c1184960gpf.LJII);
                            c1184980gph.LJI.LIZIZ(null);
                            C1185030gpm.LIZIZ(c1184980gph);
                            map.remove(C1185000gpj.LIZ(searchResultParam));
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.mon.sea446", "end", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            C1184950gpe.LIZ.remove(C1185000gpj.LIZ(searchResultParam));
                        }
                    }
                } catch (Throwable th) {
                    C1184950gpe.LIZ.remove(C1185000gpj.LIZ(searchResultParam));
                    throw th;
                }
            }
        }
    }

    public C1184960gpf(SearchResultParam searchParam) {
        Intrinsics.checkNotNullParameter(searchParam, "searchParam");
        this.LIZ = searchParam;
        this.LJFF = true;
    }

    public final void LIZIZ(String str) {
        if (Intrinsics.areEqual(this, C1185000gpj.LIZ)) {
            return;
        }
        this.LJII = str;
    }

    public final void LIZJ(int i) {
        if (Intrinsics.areEqual(this, C1185000gpj.LIZ)) {
            return;
        }
        this.LJIIIIZZ = i;
    }
}
