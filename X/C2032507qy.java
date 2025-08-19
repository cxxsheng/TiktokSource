package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07qy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2032507qy {
    public final Aweme LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Map<String, String> LJ;
    public final boolean LJFF;
    public final int LJI;
    public final int LJII;
    public final int LJIIIIZZ;

    public /* synthetic */ C2032507qy(Aweme aweme, String str, String str2, Map map, int i) {
        this(aweme, str, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? new LinkedHashMap() : map, false, 0, 0, 0);
    }

    public C2032507qy(Aweme aweme, String str, String str2, Map extraParams, boolean z, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        this.LIZ = aweme;
        this.LIZIZ = "long_press";
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = extraParams;
        this.LJFF = z;
        this.LJI = i;
        this.LJII = i2;
        this.LJIIIIZZ = i3;
    }
}
