package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.search.component.ui.event.Type;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h9f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1197360h9f {
    public String LIZ;
    public final Type LIZIZ;
    public String LIZJ;
    public final Map<String, Object> LIZLLL;
    public C1200360hEV LJ;
    public final C1197370h9g LJFF;
    public Long LJI;
    public final boolean LJII;
    public String LJIIIIZZ;
    public final boolean LJIIIZ;
    public final String LJIIJ;
    public String LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public String LJIILJJIL;
    public String LJIILL;

    public C1197360h9f() {
        throw null;
    }

    public final String LIZIZ() {
        int i = C1197300h9Z.LIZ[this.LIZIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return UGCMonitor.TYPE_VIDEO;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return "voice";
            }
            return "text";
        }
        return "vision";
    }

    public final void LIZ() {
        int i = C1197300h9Z.LIZ[this.LIZIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        C1197370h9g c1197370h9g = this.LJFF;
                        if (c1197370h9g != null && StringExtKt.isNotNullOrEmpty(c1197370h9g.LIZ) && c1197370h9g.LIZIZ != null) {
                            return;
                        }
                        AssertionError assertionError = new AssertionError("imageInfo is null or aid.isNullOrEmpty");
                        SearchTool.LJIILL("imageInfo is null or aid.isNullOrEmpty");
                        SearchTool.LJIIL("SearchCommonCustomCrash", assertionError);
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                String str = this.LJIILJJIL;
                if (str != null && str.length() != 0) {
                    return;
                }
                AssertionError assertionError2 = new AssertionError("query is empty");
                SearchTool.LJIILL("query is empty");
                SearchTool.LJIIL("SearchCommonCustomCrash", assertionError2);
                return;
            }
            String str2 = this.LJIILJJIL;
            if (str2 != null && str2.length() != 0) {
                return;
            }
            AssertionError assertionError3 = new AssertionError("query is empty");
            SearchTool.LJIILL("query is empty");
            SearchTool.LJIIL("SearchCommonCustomCrash", assertionError3);
            return;
        }
        if (this.LJ != null) {
            return;
        }
        AssertionError assertionError4 = new AssertionError("imageInfo is null");
        SearchTool.LJIILL("imageInfo is null");
        SearchTool.LJIIL("SearchCommonCustomCrash", assertionError4);
    }

    public C1197360h9f(String str, String source, Type type, String str2, Map map, C1200360hEV c1200360hEV, C1197370h9g c1197370h9g, Long l, boolean z, String str3, boolean z2, String str4, int i) {
        type = (i & 4) != 0 ? Type.Text : type;
        str2 = (i & 8) != 0 ? null : str2;
        map = (i & 16) != 0 ? null : map;
        c1200360hEV = (i & 32) != 0 ? null : c1200360hEV;
        c1197370h9g = (i & 64) != 0 ? null : c1197370h9g;
        l = (i & 128) != 0 ? null : l;
        z = (i & 256) != 0 ? false : z;
        str3 = (i & 512) != 0 ? null : str3;
        boolean z3 = (i & 1024) == 0 ? z2 : false;
        String str5 = (i & 2048) == 0 ? str4 : null;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = source;
        this.LIZIZ = type;
        this.LIZJ = str2;
        this.LIZLLL = map;
        this.LJ = c1200360hEV;
        this.LJFF = c1197370h9g;
        this.LJI = l;
        this.LJII = z;
        this.LJIIIIZZ = str3;
        this.LJIIIZ = z3;
        this.LJIIJ = str5;
        this.LJIILJJIL = str;
    }
}
