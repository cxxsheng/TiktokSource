package X;

import Y.AObjectS17S0000000_8;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.ServiceAccount;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* renamed from: X.0F9X, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F9X {
    public static final C0F9X LIZ = new C0F9X();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new AObjectS17S0000000_8(15));

    public static C389660F9l LIZIZ(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ServiceAccount serviceAccount = (ServiceAccount) it.next();
            LIZ.getClass();
            C389660F9l c389660F9lLIZ = LIZ(serviceAccount);
            if (c389660F9lLIZ != null) {
                return c389660F9lLIZ;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x009d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x002b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C389660F9l LIZ(com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.ServiceAccount r7) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0F9X.LIZ(com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.ServiceAccount):X.0F9l");
    }

    public static C389660F9l LIZJ(int i, String str) {
        return new C389660F9l(5, i, str);
    }

    public static C389660F9l LIZLLL(int i, String str) {
        return new C389660F9l(6, i, str);
    }
}
