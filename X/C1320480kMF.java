package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kMF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1320480kMF {
    public final int LIZ;
    public final C1320520kMJ LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final String LJFF;
    public final Long LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final boolean LJIIIZ;
    public final String LJIIJ;
    public final boolean LJIIJJI;
    public final int LJIIL;
    public final String LJIILIIL;
    public final Map<String, String> LJIILJJIL;
    public final List<? extends Aweme> LJIILL;
    public final int LJIILLIIL;
    public final boolean LJIIZILJ;

    public C1320480kMF(int i, C1320520kMJ spotAwemesPayLoad, String hotword, String str, boolean z, String source, Long l, String str2, String str3, boolean z2, String cityCode, boolean z3, int i2, String str4, Map<String, String> map, List<? extends Aweme> list, int i3, boolean z4) {
        Intrinsics.checkNotNullParameter(spotAwemesPayLoad, "spotAwemesPayLoad");
        Intrinsics.checkNotNullParameter(hotword, "hotword");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(cityCode, "cityCode");
        this.LIZ = i;
        this.LIZIZ = spotAwemesPayLoad;
        this.LIZJ = hotword;
        this.LIZLLL = str;
        this.LJ = z;
        this.LJFF = source;
        this.LJI = l;
        this.LJII = str2;
        this.LJIIIIZZ = str3;
        this.LJIIIZ = z2;
        this.LJIIJ = cityCode;
        this.LJIIJJI = z3;
        this.LJIIL = i2;
        this.LJIILIIL = str4;
        this.LJIILJJIL = map;
        this.LJIILL = list;
        this.LJIILLIIL = i3;
        this.LJIIZILJ = z4;
    }
}
