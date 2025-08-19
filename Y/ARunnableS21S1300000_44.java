package Y;

import X.C21502818yl;
import X.C21505818zF;
import X.C21506318zK;
import X.InterfaceC21506818zP;
import X.InterfaceC21510018zv;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class ARunnableS21S1300000_44 implements Runnable {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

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
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS21S1300000_44 aRunnableS21S1300000_44) throws JSONException {
        C21506318zK moveComponentsMethod = (C21506318zK) aRunnableS21S1300000_44.l1;
        String type = aRunnableS21S1300000_44.s0;
        C21505818zF mannorContextHolder = (C21505818zF) aRunnableS21S1300000_44.l2;
        InterfaceC21510018zv component = (InterfaceC21510018zv) aRunnableS21S1300000_44.l3;
        Intrinsics.checkNotNullParameter(moveComponentsMethod, "$moveComponentsMethod");
        Intrinsics.checkNotNullParameter(type, "$type");
        Intrinsics.checkNotNullParameter(mannorContextHolder, "$mannorContextHolder");
        Intrinsics.checkNotNullParameter(component, "$component");
        JSONObject jSONObjectPut = new JSONObject().put("target_views", new JSONArray(new String[]{C21502818yl.LIZLLL(mannorContextHolder, type)})).put("animation", "right_in");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject().put(TARGET_….put(ANIMATION, RIGHT_IN)");
        moveComponentsMethod.LIZJ(jSONObjectPut);
        InterfaceC21506818zP interfaceC21506818zPLJFF = C21502818yl.LJFF(component, mannorContextHolder);
        if (interfaceC21506818zPLJFF != null) {
            interfaceC21506818zPLJFF.setShow(true);
        }
    }

    public static final void run$1(ARunnableS21S1300000_44 aRunnableS21S1300000_44) throws JSONException {
        C21506318zK moveComponentsMethod = (C21506318zK) aRunnableS21S1300000_44.l1;
        String type = aRunnableS21S1300000_44.s0;
        C21505818zF mannorContextHolder = (C21505818zF) aRunnableS21S1300000_44.l2;
        InterfaceC21510018zv component = (InterfaceC21510018zv) aRunnableS21S1300000_44.l3;
        Intrinsics.checkNotNullParameter(moveComponentsMethod, "$moveComponentsMethod");
        Intrinsics.checkNotNullParameter(type, "$type");
        Intrinsics.checkNotNullParameter(mannorContextHolder, "$mannorContextHolder");
        Intrinsics.checkNotNullParameter(component, "$component");
        JSONObject jSONObjectPut = new JSONObject().put("target_views", new JSONArray(new String[]{C21502818yl.LIZLLL(mannorContextHolder, type)})).put("animation", "up_in");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject().put(TARGET_…   .put(ANIMATION, UP_IN)");
        moveComponentsMethod.LIZJ(jSONObjectPut);
        InterfaceC21506818zP interfaceC21506818zPLJFF = C21502818yl.LJFF(component, mannorContextHolder);
        if (interfaceC21506818zPLJFF != null) {
            interfaceC21506818zPLJFF.setShow(true);
        }
    }

    public static final void run$2(ARunnableS21S1300000_44 aRunnableS21S1300000_44) throws JSONException {
        C21506318zK moveComponentsMethod = (C21506318zK) aRunnableS21S1300000_44.l1;
        String type = aRunnableS21S1300000_44.s0;
        C21505818zF mannorContextHolder = (C21505818zF) aRunnableS21S1300000_44.l2;
        InterfaceC21510018zv component = (InterfaceC21510018zv) aRunnableS21S1300000_44.l3;
        Intrinsics.checkNotNullParameter(moveComponentsMethod, "$moveComponentsMethod");
        Intrinsics.checkNotNullParameter(type, "$type");
        Intrinsics.checkNotNullParameter(mannorContextHolder, "$mannorContextHolder");
        Intrinsics.checkNotNullParameter(component, "$component");
        JSONObject jSONObjectPut = new JSONObject().put("target_views", new JSONArray(new String[]{C21502818yl.LIZLLL(mannorContextHolder, type)})).put("animation", "down_in");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject().put(TARGET_… .put(ANIMATION, DOWN_IN)");
        moveComponentsMethod.LIZJ(jSONObjectPut);
        InterfaceC21506818zP interfaceC21506818zPLJFF = C21502818yl.LJFF(component, mannorContextHolder);
        if (interfaceC21506818zPLJFF != null) {
            interfaceC21506818zPLJFF.setShow(true);
        }
    }

    public ARunnableS21S1300000_44(C21506318zK c21506318zK, String str, C21505818zF c21505818zF, InterfaceC21510018zv interfaceC21510018zv, int i) {
        this.$t = i;
        this.l1 = c21506318zK;
        this.s0 = str;
        this.l2 = c21505818zF;
        this.l3 = interfaceC21510018zv;
    }
}
