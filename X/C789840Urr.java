package X;

import com.ss.android.ugc.aweme.degrade.experiment.BizDegradeComponentExp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Urr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C789840Urr {
    public static final void LIZ(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (((String[]) BizDegradeComponentExp.LIZIZ.getValue()).length == 0 && ((String[]) BizDegradeComponentExp.LIZJ.getValue()).length == 0) {
            return;
        }
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            AbstractC977503lC abstractC977503lC = (AbstractC977503lC) it.next();
            if (ArraysKt___ArraysKt.contains((String[]) BizDegradeComponentExp.LIZIZ.getValue(), abstractC977503lC.getClass().getSimpleName())) {
                it.remove();
            } else {
                Iterator it2 = ((ArrayList) abstractC977503lC.a).iterator();
                while (it2.hasNext()) {
                    if (ArraysKt___ArraysKt.contains((String[]) BizDegradeComponentExp.LIZJ.getValue(), it2.next().getClass().getSimpleName())) {
                        it2.remove();
                    }
                }
            }
        }
    }
}
