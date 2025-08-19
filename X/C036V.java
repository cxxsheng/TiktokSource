package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import org.json.JSONObject;

/* renamed from: X.036V, reason: invalid class name */
/* loaded from: classes12.dex */
public abstract class C036V extends AbstractC8318036r {
    public final List<C036W> b = new ArrayList();
    public final List<String> c = CollectionsKt__CollectionsJVMKt.listOf("homepage_mediumvideo");

    @Override // X.InterfaceC886503Rs
    public abstract String LJII();

    public abstract C03QH LJIIJJI();

    @Override // X.AbstractC8318036r
    public final void LJIIJ(long j, JSONObject jSONObject) {
        String strOptString;
        if (jSONObject == null || (strOptString = jSONObject.optString("enter_from")) == null || !this.c.contains(strOptString)) {
            return;
        }
        LJIIJJI().LIZIZ = strOptString;
        C03QH c03qhLJIIJJI = LJIIJJI();
        String strOptString2 = jSONObject.optString("group_id");
        if (strOptString2 == null) {
            return;
        }
        c03qhLJIIJJI.LIZJ = strOptString2;
        if (LJII().length() > 0) {
            this.a.LIZ(Long.valueOf(j));
        }
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            ((C036W) it.next()).onEvent(jSONObject, j);
        }
    }
}
