package X;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qXJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1557980qXJ {
    public Context LIZ;
    public final List<AbstractC1557970qXI> LIZIZ;
    public C1558000qXL LIZJ;

    public final boolean LIZ() {
        for (AbstractC1557970qXI abstractC1557970qXI : this.LIZIZ) {
            Context context = this.LIZ;
            abstractC1557970qXI.getClass();
            Intrinsics.checkNotNullParameter(context, "<set-?>");
            abstractC1557970qXI.LIZ = context;
            C1558000qXL c1558000qXL = this.LIZJ;
            Intrinsics.checkNotNullParameter(c1558000qXL, "<set-?>");
            abstractC1557970qXI.LIZIZ = c1558000qXL;
            if (abstractC1557970qXI.canHandle()) {
                boolean zLIZ = abstractC1557970qXI.LIZ();
                abstractC1557970qXI.LIZLLL(zLIZ, this.LIZJ);
                if (zLIZ) {
                    return true;
                }
            }
        }
        return false;
    }

    public C1557980qXJ(Context context) {
        ArrayList arrayList = new ArrayList();
        C1558000qXL c1558000qXL = new C1558070qXS().LIZ;
        this.LIZ = context;
        this.LIZIZ = arrayList;
        this.LIZJ = c1558000qXL;
    }
}
