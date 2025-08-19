package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12sS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19934912sS {
    public static final List LIZ(int i, boolean z) {
        Aweme awemeLIZIZ;
        Intrinsics.checkNotNullParameter(AbstractC19939512tC.LJIIL, "<this>");
        if (i > 0) {
            MLCommonService.Companion.getClass();
            InterfaceC19890612lJ awemeAdapter = C03W1.LIZ.getAwemeAdapter();
            if (awemeAdapter != null) {
                C19895012m1 c19895012m1 = (C19895012m1) awemeAdapter;
                int iLIZJ = c19895012m1.LIZJ();
                ArrayList arrayList = new ArrayList();
                int iLJ = c19895012m1.LJ();
                if (z) {
                    iLIZJ++;
                }
                int i2 = i + iLIZJ;
                while (iLIZJ < i2) {
                    if (iLIZJ < iLJ && (awemeLIZIZ = c19895012m1.LIZIZ(iLIZJ)) != null) {
                        arrayList.add(awemeLIZIZ);
                    }
                    iLIZJ++;
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String aid = ((Aweme) it.next()).getAid();
                    if (aid != null) {
                        arrayList2.add(aid);
                    }
                }
                return arrayList2;
            }
        }
        return null;
    }
}
