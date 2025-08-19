package X;

import com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.BaseDispatchAction;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.0ysu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractC1878890ysu extends BaseDispatchAction {
    public boolean LJIILJJIL;

    public abstract BaseDispatchAction.DispatchResultEnum LJI(C1894720zIR c1894720zIR, String str, List<String> list);

    public abstract int LJII();

    public int LJIIIIZZ() {
        return -555;
    }

    public abstract boolean LJIIIZ(JSONObject jSONObject, List list);

    @Override // com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.BaseDispatchAction
    public final boolean LIZIZ(long j, String str, JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(0, Boolean.FALSE);
        boolean zLJIIIZ = LJIIIZ(jSONObject, arrayList);
        this.LJIILJJIL = ((Boolean) arrayList.get(0)).booleanValue();
        return zLJIIIZ;
    }
}
