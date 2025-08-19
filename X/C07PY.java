package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07PY, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07PY {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final int LIZ(C2488309iI recommendUserMessage, int i) {
        Intrinsics.checkNotNullParameter(recommendUserMessage, "recommendUserMessage");
        int iLJIIIIZZ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070d39);
        int iLJIIIIZZ2 = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070d38);
        int size = recommendUserMessage.h.size();
        int i2 = i - iLJIIIIZZ;
        if (i2 > 0) {
            iLJIIIIZZ2 = i2;
        }
        if (size == 1) {
            List<C07PZ> list = recommendUserMessage.h;
            if (list == null || list.size() != 1) {
                return 0;
            }
            C07PZ c07pz = recommendUserMessage.h.get(0);
            Intrinsics.checkNotNullExpressionValue(c07pz, "get(...)");
            C07PZ c07pz2 = c07pz;
            if (!TextUtils.isEmpty(c07pz2.LIZLLL) && !TextUtils.isEmpty(c07pz2.LJ)) {
                return C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070d36);
            }
            return C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070d37);
        }
        return iLJIIIIZZ2;
    }
}
