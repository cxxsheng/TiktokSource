package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0dxC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1074310dxC {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public C1074310dxC(Aweme aweme, int i) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String aid = aweme.getAid();
        aid = aid == null ? "" : aid;
        String strLJIIJJI = C1006140cBF.LJIIJJI();
        strLJIIJJI = StringsKt__StringsKt.isBlank(strLJIIJJI) ? C1006140cBF.LIZJ() : strLJIIJJI;
        Intrinsics.checkNotNullExpressionValue(strLJIIJJI, "ifBlank(...)");
        this.LJ = strLJIIJJI;
        this.LIZ = aid;
        this.LIZIZ = i;
        this.LIZJ = C16EP.LIZ("long_graphic");
        this.LIZLLL = "long_graphic";
    }
}
