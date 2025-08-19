package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.14Vl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20318214Vl {
    public final List<C2178021A5t> LIZ;
    public final List<C20318314Vm> LIZIZ;

    public final JSONObject LIZ() throws JSONException {
        if (((CopyOnWriteArrayList) this.LIZIZ).isEmpty()) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            Iterator it = ((CopyOnWriteArrayList) this.LIZIZ).iterator();
            while (it.hasNext()) {
                C20318314Vm c20318314Vm = (C20318314Vm) it.next();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("callback_duration", c20318314Vm.LIZLLL);
                jSONObject2.put("request_duration", c20318314Vm.LJ);
                jSONObject2.put("code", c20318314Vm.LIZJ);
                new StringBuilder();
                jSONObject.put(O.C(c20318314Vm.LIZ, c20318314Vm.LIZIZ), jSONObject2);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.RotationHostRetryHandler", "constructJsonLog", "org/json/JSONException", ProfileManager.VERSION);
        }
        return jSONObject;
    }

    public C20318214Vl(List<C2178021A5t> list) {
        ArrayList arrayList = new ArrayList();
        this.LIZ = arrayList;
        this.LIZIZ = new CopyOnWriteArrayList();
        if (!list.isEmpty()) {
            arrayList.addAll(list);
        }
    }
}
