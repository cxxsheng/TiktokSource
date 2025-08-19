package X;

import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.basics.CertContext;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iCB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1237360iCB {
    public static final List<Integer> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{130001, 130002, 130003, 130004, 130005, 130006, 130007, 130008, 130009, 130010});

    public static Cert LIZ() {
        Iterator<Integer> it = LIZ.iterator();
        while (it.hasNext()) {
            Cert certLIZIZ = LIZIZ(it.next().intValue(), null);
            if (certLIZIZ != null) {
                return certLIZIZ;
            }
        }
        return LIZIZ(-1, "customize_start_activity");
    }

    public static Cert LIZIZ(int i, String str) {
        CertContext certContext;
        C1237550iCU c1237550iCULIZJ = LIZJ(i, str);
        if (c1237550iCULIZJ != null && (certContext = c1237550iCULIZJ.LIZIZ) != null) {
            return certContext.getCert();
        }
        return null;
    }

    public static C1237550iCU LIZJ(int i, String str) {
        HashMap<Integer, C1237550iCU> map;
        C1237550iCU c1237550iCU;
        String entryToken;
        C963360b4F c963360b4F = C1237540iCT.LIZ.get();
        if (c963360b4F == null || (map = c963360b4F.LIZ) == null || (c1237550iCU = map.get(Integer.valueOf(i))) == null) {
            return null;
        }
        if (str != null) {
            CertContext certContext = c1237550iCU.LIZIZ;
            if (certContext != null) {
                entryToken = certContext.getEntryToken();
            } else {
                entryToken = null;
            }
            if (!Intrinsics.areEqual(entryToken, str)) {
                return null;
            }
        }
        return c1237550iCU;
    }
}
