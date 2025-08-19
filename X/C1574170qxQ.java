package X;

import android.view.View;
import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0qxQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1574170qxQ extends AbstractC1519350pX0 {
    @Override // X.InterfaceC1519290pWu
    public final String getName() {
        return "unregisterAnchorsChanged";
    }

    @Override // X.AbstractC1519350pX0
    public final void LIZIZ(LokiComponentContextHolder contextHolder, JSONObject params, C1565520qjT iReturn) {
        View viewZ1;
        Intrinsics.checkNotNullParameter(contextHolder, "contextHolder");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        JSONArray jSONArrayOptJSONArray = params.optJSONArray("anchors");
        InterfaceC1574150qxO interfaceC1574150qxOLJII = contextHolder.LJ.LJII();
        C1574240qxX c1574240qxXLJ = contextHolder.LJ.LJ();
        if (jSONArrayOptJSONArray != null) {
            Iterator it = ((ArrayList) C403301am.LIZ(jSONArrayOptJSONArray)).iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (interfaceC1574150qxOLJII != null && (viewZ1 = interfaceC1574150qxOLJII.z1(str)) != null) {
                    c1574240qxXLJ.getClass();
                    Set set = (Set) ((LinkedHashMap) c1574240qxXLJ.LIZ).get(viewZ1);
                    if (set != null) {
                        Iterator it2 = set.iterator();
                        while (it2.hasNext()) {
                            viewZ1.removeOnLayoutChangeListener((View.OnLayoutChangeListener) it2.next());
                        }
                    }
                    c1574240qxXLJ.LIZ.remove(viewZ1);
                } else {
                    return;
                }
            }
        }
    }
}
