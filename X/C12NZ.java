package X;

import com.ss.android.ugc.aweme.common.circle.CircleManager;
import com.ss.android.ugc.aweme.common.circle.label.ICircleLabel;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12NZ, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12NZ {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(C19786812Nb info) {
        Intrinsics.checkNotNullParameter(info, "info");
        Lazy lazy = CircleManager.LIZ;
        Set set = (Set) CircleManager.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(set, "<get-allUserLabels>(...)");
        Iterator it = set.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (((ICircleLabel) it.next()).LIZJ(info)) {
                z = true;
            }
        }
        return z;
    }
}
