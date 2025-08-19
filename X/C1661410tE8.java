package X;

import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tE8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1661410tE8 {
    public Context LIZ;
    public Aweme LJIIJ;
    public Map<String, ? extends Object> LJIILJJIL;
    public String LIZIZ = "";
    public String LIZJ = "";
    public int LIZLLL = -1;
    public int LJ = -1;
    public String LJFF = "";
    public int LJI = -1;
    public String LJII = "";
    public String LJIIIIZZ = "";
    public int LJIIIZ = -1;
    public long LJIIJJI = -1;
    public long LJIIL = -1;
    public String LJIILIIL = "";

    public final C1661430tEA LIZ() {
        C1661430tEA c1661430tEA = new C1661430tEA();
        c1661430tEA.LIZ = this.LIZ;
        String str = this.LIZIZ;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c1661430tEA.LIZIZ = str;
        String str2 = this.LIZJ;
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        c1661430tEA.LIZJ = str2;
        c1661430tEA.LIZLLL = this.LIZLLL;
        c1661430tEA.LJ = this.LJ;
        String str3 = this.LJFF;
        Intrinsics.checkNotNullParameter(str3, "<set-?>");
        c1661430tEA.LJFF = str3;
        c1661430tEA.LJI = this.LJI;
        String str4 = this.LJII;
        Intrinsics.checkNotNullParameter(str4, "<set-?>");
        c1661430tEA.LJII = str4;
        String str5 = this.LJIIIIZZ;
        Intrinsics.checkNotNullParameter(str5, "<set-?>");
        c1661430tEA.LJIIIIZZ = str5;
        c1661430tEA.LJIIIZ = this.LJIIIZ;
        c1661430tEA.LJIIJ = this.LJIIJ;
        c1661430tEA.LJIIJJI = this.LJIIJJI;
        c1661430tEA.LJIIL = this.LJIIL;
        String str6 = this.LJIILIIL;
        Intrinsics.checkNotNullParameter(str6, "<set-?>");
        c1661430tEA.LJIILIIL = str6;
        c1661430tEA.LJIILJJIL = this.LJIILJJIL;
        return c1661430tEA;
    }

    public final void LIZIZ(Integer num) {
        if (num != null) {
            this.LIZLLL = num.intValue();
        }
    }

    public final void LIZJ(Integer num) {
        if (num != null) {
            this.LJ = num.intValue();
        }
    }
}
