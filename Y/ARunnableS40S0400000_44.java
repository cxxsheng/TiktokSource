package Y;

import X.C18Z1;
import X.C18Z3;
import X.C18Z4;
import X.C21506318zK;
import X.InterfaceC21510018zv;
import com.ss.android.ad.splash.task.MiniSplashAdTask$load$success$1;
import com.ss.android.mannor_data.model.ComponentRelation;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class ARunnableS40S0400000_44 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    public static final void run$0(ARunnableS40S0400000_44 aRunnableS40S0400000_44) {
        MiniSplashAdTask$load$success$1.lambda$semisugar$invoke$lambda$1$0((C18Z1) aRunnableS40S0400000_44.l0, (List) aRunnableS40S0400000_44.l1, (C18Z3) aRunnableS40S0400000_44.l2, (C18Z4) aRunnableS40S0400000_44.l3);
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$1(ARunnableS40S0400000_44 aRunnableS40S0400000_44) throws JSONException {
        List<String> listEmptyList;
        C21506318zK moveComponentsMethod = (C21506318zK) aRunnableS40S0400000_44.l0;
        ComponentRelation relation = (ComponentRelation) aRunnableS40S0400000_44.l1;
        JSONObject params = (JSONObject) aRunnableS40S0400000_44.l2;
        InterfaceC21510018zv component = (InterfaceC21510018zv) aRunnableS40S0400000_44.l3;
        Intrinsics.checkNotNullParameter(moveComponentsMethod, "$moveComponentsMethod");
        Intrinsics.checkNotNullParameter(relation, "$relation");
        Intrinsics.checkNotNullParameter(params, "$params");
        Intrinsics.checkNotNullParameter(component, "$component");
        JSONObject jSONObject = new JSONObject();
        ComponentRelation.ContainerInfo hide2showContainers = relation.getHide2showContainers();
        if (hide2showContainers == null || (listEmptyList = hide2showContainers.getNameList()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        JSONObject jSONObjectPut = jSONObject.put("target_views", new JSONArray((Collection) listEmptyList)).put("animation", "alpha_ion");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject().put(MannorM…omponentsMethod.ALPHA_IN)");
        moveComponentsMethod.LIZJ(jSONObjectPut);
        if (params.optBoolean("release_component", true)) {
            component.destroy();
        }
    }

    public static final void run$2(ARunnableS40S0400000_44 aRunnableS40S0400000_44) throws JSONException {
        List<String> listEmptyList;
        C21506318zK moveComponentsMethod = (C21506318zK) aRunnableS40S0400000_44.l0;
        ComponentRelation relation = (ComponentRelation) aRunnableS40S0400000_44.l1;
        JSONObject params = (JSONObject) aRunnableS40S0400000_44.l2;
        InterfaceC21510018zv component = (InterfaceC21510018zv) aRunnableS40S0400000_44.l3;
        Intrinsics.checkNotNullParameter(moveComponentsMethod, "$moveComponentsMethod");
        Intrinsics.checkNotNullParameter(relation, "$relation");
        Intrinsics.checkNotNullParameter(params, "$params");
        Intrinsics.checkNotNullParameter(component, "$component");
        JSONObject jSONObject = new JSONObject();
        ComponentRelation.ContainerInfo hide2showContainers = relation.getHide2showContainers();
        if (hide2showContainers == null || (listEmptyList = hide2showContainers.getNameList()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        JSONObject jSONObjectPut = jSONObject.put("target_views", new JSONArray((Collection) listEmptyList)).put("animation", "alpha_ion");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject().put(MannorM…omponentsMethod.ALPHA_IN)");
        moveComponentsMethod.LIZJ(jSONObjectPut);
        if (params.optBoolean("release_component", true)) {
            component.destroy();
        }
    }

    public static final void run$3(ARunnableS40S0400000_44 aRunnableS40S0400000_44) throws JSONException {
        List<String> listEmptyList;
        C21506318zK moveComponentsMethod = (C21506318zK) aRunnableS40S0400000_44.l0;
        ComponentRelation relation = (ComponentRelation) aRunnableS40S0400000_44.l1;
        JSONObject params = (JSONObject) aRunnableS40S0400000_44.l2;
        InterfaceC21510018zv component = (InterfaceC21510018zv) aRunnableS40S0400000_44.l3;
        Intrinsics.checkNotNullParameter(moveComponentsMethod, "$moveComponentsMethod");
        Intrinsics.checkNotNullParameter(relation, "$relation");
        Intrinsics.checkNotNullParameter(params, "$params");
        Intrinsics.checkNotNullParameter(component, "$component");
        JSONObject jSONObject = new JSONObject();
        ComponentRelation.ContainerInfo hide2showContainers = relation.getHide2showContainers();
        if (hide2showContainers == null || (listEmptyList = hide2showContainers.getNameList()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        JSONObject jSONObjectPut = jSONObject.put("target_views", new JSONArray((Collection) listEmptyList)).put("animation", "right_in");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject().put(MannorM…omponentsMethod.RIGHT_IN)");
        moveComponentsMethod.LIZJ(jSONObjectPut);
        if (params.optBoolean("release_component", true)) {
            component.destroy();
        }
    }

    public ARunnableS40S0400000_44(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
