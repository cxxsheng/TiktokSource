package X;

import Y.ARunnableS40S0400000_44;
import android.view.View;
import com.bytedance.ies.android.loki_api.component.IComponentView;
import com.ss.android.mannor.api.bridgecontext.MannorContextProviderFactory;
import com.ss.android.mannor_data.model.ComponentRelation;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.18zL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21506418zL extends AbstractC21494718xS {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "mannor.hideAdComponent";
    }

    @Override // X.AbstractC21494718xS, X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) throws JSONException {
        C21505818zF c21505818zF;
        String strLJ;
        InterfaceC21508118zc interfaceC21508118zc;
        View viewRealView;
        View viewRealView2;
        View viewRealView3;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        super.LIZIZ(component, params, iReturn);
        MannorContextProviderFactory mannorContextProviderFactory = this.LIZ;
        Integer numValueOf = null;
        if (mannorContextProviderFactory == null || (c21505818zF = (C21505818zF) mannorContextProviderFactory.LIZIZ(C21505818zF.class)) == null || (strLJ = C21502818yl.LJ(component, c21505818zF)) == null) {
            return;
        }
        ComponentRelation componentRelation = (ComponentRelation) ((LinkedHashMap) c21505818zF.LJII).get(strLJ);
        if (componentRelation != null) {
            ComponentRelation.ContainerInfo show2hideContainers = componentRelation.getShow2hideContainers();
            if (show2hideContainers != null) {
                numValueOf = Integer.valueOf(show2hideContainers.getAnimationType());
            }
            C21506318zK c21506318zK = new C21506318zK();
            c21506318zK.LIZ(c21505818zF.LJIILL.LIZIZ);
            if (numValueOf != null) {
                if (numValueOf.intValue() == 1) {
                    JSONObject jSONObjectPut = new JSONObject().put("target_views", new JSONArray(new String[]{C21502818yl.LIZLLL(c21505818zF, strLJ)})).put("animation", "left_out");
                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject().put(MannorM…omponentsMethod.LEFT_OUT)");
                    c21506318zK.LIZJ(jSONObjectPut);
                    InterfaceC21506818zP interfaceC21506818zPLJFF = C21502818yl.LJFF(component, c21505818zF);
                    if (interfaceC21506818zPLJFF != null) {
                        interfaceC21506818zPLJFF.setShow(false);
                    }
                    IComponentView iComponentViewLJIIJ = component.LJIIJ();
                    if (iComponentViewLJIIJ != null && (viewRealView3 = iComponentViewLJIIJ.realView()) != null) {
                        TimonTransmit.android_view_View_postDelayed(viewRealView3, new ARunnableS40S0400000_44(c21506318zK, componentRelation, params, component, 3), 200L);
                    }
                } else if (numValueOf.intValue() == 2) {
                    JSONObject jSONObjectPut2 = new JSONObject().put("target_views", new JSONArray(new String[]{C21502818yl.LIZLLL(c21505818zF, strLJ)})).put("animation", "down_out");
                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "JSONObject().put(MannorM…omponentsMethod.DOWN_OUT)");
                    c21506318zK.LIZJ(jSONObjectPut2);
                    InterfaceC21506818zP interfaceC21506818zPLJFF2 = C21502818yl.LJFF(component, c21505818zF);
                    if (interfaceC21506818zPLJFF2 != null) {
                        interfaceC21506818zPLJFF2.setShow(false);
                    }
                    IComponentView iComponentViewLJIIJ2 = component.LJIIJ();
                    if (iComponentViewLJIIJ2 != null && (viewRealView2 = iComponentViewLJIIJ2.realView()) != null) {
                        TimonTransmit.android_view_View_postDelayed(viewRealView2, new ARunnableS40S0400000_44(c21506318zK, componentRelation, params, component, 1), 290L);
                    }
                } else if (numValueOf.intValue() == 4) {
                    JSONObject jSONObjectPut3 = new JSONObject().put("target_views", new JSONArray(new String[]{C21502818yl.LIZLLL(c21505818zF, strLJ)})).put("animation", "up_out");
                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut3, "JSONObject().put(MannorM…eComponentsMethod.UP_OUT)");
                    c21506318zK.LIZJ(jSONObjectPut3);
                    InterfaceC21506818zP interfaceC21506818zPLJFF3 = C21502818yl.LJFF(component, c21505818zF);
                    if (interfaceC21506818zPLJFF3 != null) {
                        interfaceC21506818zPLJFF3.setShow(false);
                    }
                    IComponentView iComponentViewLJIIJ3 = component.LJIIJ();
                    if (iComponentViewLJIIJ3 != null && (viewRealView = iComponentViewLJIIJ3.realView()) != null) {
                        TimonTransmit.android_view_View_postDelayed(viewRealView, new ARunnableS40S0400000_44(c21506318zK, componentRelation, params, component, 2), 200L);
                    }
                }
            }
        }
        MannorContextProviderFactory mannorContextProviderFactory2 = this.LIZ;
        if (mannorContextProviderFactory2 != null && (interfaceC21508118zc = (InterfaceC21508118zc) mannorContextProviderFactory2.LIZIZ(InterfaceC21508118zc.class)) != null) {
            interfaceC21508118zc.LIZIZ(C21502818yl.LJ(component, c21505818zF), params);
        }
        iReturn.onSuccess("success");
    }
}
