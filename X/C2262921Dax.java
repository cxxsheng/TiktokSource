package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dax, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2262921Dax {
    public final Aweme LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;

    public C2262921Dax(String eventType, Aweme aweme, int i) {
        String strLJIIJJI;
        String str;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZ = aweme;
        this.LIZIZ = i;
        this.LIZJ = C16EP.LIZ(eventType);
        if (TextUtils.isEmpty(C1006140cBF.LJIIJJI())) {
            strLJIIJJI = C1006140cBF.LIZJ();
            str = "getCurrentCityCode(...)";
        } else {
            strLJIIJJI = C1006140cBF.LJIIJJI();
            str = "getSelectCityCode(...)";
        }
        Intrinsics.checkNotNullExpressionValue(strLJIIJJI, str);
        this.LIZLLL = strLJIIJJI;
    }
}
