package X;

import com.adobe.xmp.XMPException;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;

/* renamed from: X.1GLp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2335021GLp {
    @JvmStatic
    public static final Pair<C1A32, C2363121HVr> LIZ(List<C2363081HVn> list) throws XMPException, NumberFormatException {
        if (list == null) {
            return null;
        }
        Iterator<C2363081HVn> it = list.iterator();
        while (it.hasNext()) {
            Pair<C1A32, C2363121HVr> pairLIZIZ = C2363131HVs.LIZIZ(it.next());
            if (pairLIZIZ != null) {
                return pairLIZIZ;
            }
        }
        return null;
    }
}
