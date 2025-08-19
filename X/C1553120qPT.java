package X;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qPT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1553120qPT {
    public static final ArrayList<AbstractC1553140qPV> LIZ = new ArrayList<>();
    public static final C1553130qPU LIZIZ = new AbstractC1553140qPV() { // from class: X.0qPU
        @Override // X.AbstractC1553140qPV
        public final void LIZ(C1552100qNp event) throws JSONException {
            Intrinsics.checkNotNullParameter(event, "event");
            Object obj = event.LJ;
            if (obj instanceof InterfaceC537170KvI) {
                ((InterfaceC537170KvI) obj).onFailed(0, "no_recommend_data");
            } else if (obj instanceof JSONObject) {
                ((JSONObject) obj).put("code", 0);
            } else {
                if (!(obj instanceof InterfaceC1565110qio)) {
                    return;
                }
                ((InterfaceC1565110qio) obj).onFailed(0, "fail");
            }
        }
    };

    @JvmStatic
    public static final boolean LIZ(C1552100qNp c1552100qNp) {
        if (c1552100qNp == null) {
            return false;
        }
        Iterator<AbstractC1553140qPV> it = LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(c1552100qNp);
        }
        C1553130qPU c1553130qPU = LIZIZ;
        if (c1553130qPU != null) {
            c1553130qPU.LIZ(c1552100qNp);
        }
        return false;
    }
}
