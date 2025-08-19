package X;

import com.ss.android.mannor_data.model.ComponentData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18zO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21506718zO {
    public C21505818zF LIZ;
    public final List<InterfaceC21506818zP> LIZIZ = new ArrayList();
    public final C21508418zf LIZJ = new Object() { // from class: X.18zf
    };
    public Map<String, Integer> LIZLLL = new LinkedHashMap();
    public final C21507618zX LJ = new InterfaceC1574970qyi<JSONObject>() { // from class: X.18zX
        @Override // X.InterfaceC1574970qyi
        public void onEvent(AbstractC1574710qyI<JSONObject> event) {
            Intrinsics.checkNotNullParameter(event, "event");
            if (event instanceof C21507818zZ) {
                C21507818zZ c21507818zZ = (C21507818zZ) event;
                String str = c21507818zZ.LIZJ;
                if (str != null && str.length() != 0) {
                    List<InterfaceC21506818zP> list = this.LIZ.LIZIZ;
                    ArrayList arrayList = new ArrayList();
                    for (InterfaceC21506818zP interfaceC21506818zP : list) {
                        if (interfaceC21506818zP.LIZLLL(c21507818zZ.LIZJ)) {
                            arrayList.add(interfaceC21506818zP);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        InterfaceC877700YOn interfaceC877700YOnLJIIJ = ((InterfaceC21506818zP) it.next()).LJIIJ();
                        if (interfaceC877700YOnLJIIJ != null) {
                            interfaceC877700YOnLJIIJ.sendEvent(c21507818zZ.LIZ, event.LIZ());
                        }
                    }
                    return;
                }
                List<InterfaceC21506818zP> list2 = this.LIZ.LIZIZ;
                ArrayList arrayList2 = new ArrayList();
                for (InterfaceC21506818zP interfaceC21506818zP2 : list2) {
                    if (!interfaceC21506818zP2.LJI(c21507818zZ.LIZLLL)) {
                        arrayList2.add(interfaceC21506818zP2);
                    }
                }
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    InterfaceC877700YOn interfaceC877700YOnLJIIJ2 = ((InterfaceC21506818zP) it2.next()).LJIIJ();
                    if (interfaceC877700YOnLJIIJ2 != null) {
                        interfaceC877700YOnLJIIJ2.sendEvent(c21507818zZ.LIZ, event.LIZ());
                    }
                }
            }
        }
    };

    public final void LIZ(String str, String str2) throws JSONException {
        String uri;
        Map<String, ComponentData> map;
        ComponentData componentData;
        C21505818zF c21505818zF = this.LIZ;
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("render_status", str);
        pairArr[1] = TuplesKt.to("type", str2);
        C21505818zF c21505818zF2 = this.LIZ;
        if (c21505818zF2 == null || (map = c21505818zF2.LJI) == null || (componentData = (ComponentData) ((LinkedHashMap) map).get(str2)) == null || (uri = componentData.getUri()) == null) {
            uri = "";
        }
        pairArr[2] = TuplesKt.to("uri", uri);
        C21503618yt.LIZIZ(c21505818zF, "mannor_component_render", new JSONObject(MapsKt__MapsKt.mapOf(pairArr)));
    }
}
