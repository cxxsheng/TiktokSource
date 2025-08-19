package X;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.ss.android.ugc.aweme.im.picker.params.SearchType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xxx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1843580xxx {
    public final SearchType LIZ;
    public final Drawable LIZIZ;
    public final Drawable LIZJ;
    public final String LIZLLL;
    public final Drawable LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final C1841710xuw LJII;
    public final C1841530xue LJIIIIZZ;
    public final List<? extends C0LUN<?>> LJIIIZ;
    public final boolean LJIIJ;

    public C1843580xxx(SearchType searchType, Drawable drawable, String str, boolean z, C1841710xuw c1841710xuw, C1841530xue c1841530xue, List list, boolean z2, int i) {
        boolean z3;
        Rect padding;
        searchType = (i & 1) != 0 ? SearchType.NORMAL : searchType;
        drawable = (i & 4) != 0 ? null : drawable;
        str = (i & 8) != 0 ? null : str;
        if ((i & 32) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        z = (i & 64) != 0 ? false : z;
        c1841710xuw = (i & 128) != 0 ? new C1841710xuw(false, 7) : c1841710xuw;
        c1841530xue = (i & 256) != 0 ? null : c1841530xue;
        list = (i & 512) != 0 ? null : list;
        if ((i & 1024) != 0) {
            padding = new Rect();
        } else {
            padding = null;
        }
        z2 = (i & 2048) != 0 ? false : z2;
        Intrinsics.checkNotNullParameter(searchType, "searchType");
        Intrinsics.checkNotNullParameter(padding, "padding");
        this.LIZ = searchType;
        this.LIZIZ = null;
        this.LIZJ = drawable;
        this.LIZLLL = str;
        this.LJ = null;
        this.LJFF = z3;
        this.LJI = z;
        this.LJII = c1841710xuw;
        this.LJIIIIZZ = c1841530xue;
        this.LJIIIZ = list;
        this.LJIIJ = z2;
    }
}
