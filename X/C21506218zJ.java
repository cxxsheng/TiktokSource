package X;

import Y.ARunnableS21S1300000_44;
import android.view.View;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.android.loki_api.component.IComponentView;
import com.ss.android.mannor.api.bridgecontext.MannorContextProviderFactory;
import com.ss.android.mannor_data.model.ComponentRelation;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.18zJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21506218zJ extends AbstractC21494718xS {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "mannor.showAdComponent";
    }

    public static void LIZJ(List list) throws JSONException {
        if (list != null) {
            for (Object obj : list) {
                IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
                if (iAppLogDepend != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("name", obj);
                    iAppLogDepend.onEventV3Json("mannor_component_hidden", jSONObject);
                }
            }
        }
    }

    @Override // X.AbstractC21494718xS, X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) throws JSONException {
        C21505818zF c21505818zF;
        String strLJ;
        InterfaceC21508218zd interfaceC21508218zd;
        Integer numValueOf;
        List<String> listEmptyList;
        List<String> nameList;
        View viewRealView;
        List<String> listEmptyList2;
        List<String> nameList2;
        View viewRealView2;
        List<String> listEmptyList3;
        List<String> nameList3;
        View viewRealView3;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        super.LIZIZ(component, params, iReturn);
        MannorContextProviderFactory mannorContextProviderFactory = this.LIZ;
        if (mannorContextProviderFactory == null || (c21505818zF = (C21505818zF) mannorContextProviderFactory.LIZIZ(C21505818zF.class)) == null || (strLJ = C21502818yl.LJ(component, c21505818zF)) == null) {
            return;
        }
        ComponentRelation componentRelation = (ComponentRelation) ((LinkedHashMap) c21505818zF.LJII).get(strLJ);
        if (componentRelation != null) {
            ComponentRelation.ContainerInfo show2hideContainers = componentRelation.getShow2hideContainers();
            if (show2hideContainers == null) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(show2hideContainers.getAnimationType());
            }
            C21506318zK c21506318zK = new C21506318zK();
            c21506318zK.LIZ(c21505818zF.LJIILL.LIZIZ);
            if (numValueOf != null && numValueOf.intValue() == 1) {
                JSONObject jSONObject = new JSONObject();
                ComponentRelation.ContainerInfo show2hideContainers2 = componentRelation.getShow2hideContainers();
                if (show2hideContainers2 == null || (listEmptyList3 = show2hideContainers2.getNameList()) == null) {
                    listEmptyList3 = CollectionsKt__CollectionsKt.emptyList();
                }
                JSONObject jSONObjectPut = jSONObject.put("target_views", new JSONArray((Collection) listEmptyList3)).put("animation", "left_out");
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject().put(TARGET_….put(ANIMATION, LEFT_OUT)");
                c21506318zK.LIZJ(jSONObjectPut);
                ComponentRelation.ContainerInfo show2hideContainers3 = componentRelation.getShow2hideContainers();
                if (show2hideContainers3 == null) {
                    nameList3 = null;
                } else {
                    nameList3 = show2hideContainers3.getNameList();
                }
                LIZJ(nameList3);
                IComponentView iComponentViewLJIIJ = component.LJIIJ();
                if (iComponentViewLJIIJ != null && (viewRealView3 = iComponentViewLJIIJ.realView()) != null) {
                    TimonTransmit.android_view_View_postDelayed(viewRealView3, new ARunnableS21S1300000_44(c21506318zK, strLJ, c21505818zF, component, 0), 200L);
                }
            } else if (numValueOf != null) {
                if (numValueOf.intValue() == 2) {
                    JSONObject jSONObject2 = new JSONObject();
                    ComponentRelation.ContainerInfo show2hideContainers4 = componentRelation.getShow2hideContainers();
                    if (show2hideContainers4 == null || (listEmptyList2 = show2hideContainers4.getNameList()) == null) {
                        listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    JSONObject jSONObjectPut2 = jSONObject2.put("target_views", new JSONArray((Collection) listEmptyList2)).put("animation", "alpha_out");
                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "JSONObject().put(TARGET_…put(ANIMATION, ALPHA_OUT)");
                    c21506318zK.LIZJ(jSONObjectPut2);
                    ComponentRelation.ContainerInfo show2hideContainers5 = componentRelation.getShow2hideContainers();
                    if (show2hideContainers5 == null) {
                        nameList2 = null;
                    } else {
                        nameList2 = show2hideContainers5.getNameList();
                    }
                    LIZJ(nameList2);
                    IComponentView iComponentViewLJIIJ2 = component.LJIIJ();
                    if (iComponentViewLJIIJ2 != null && (viewRealView2 = iComponentViewLJIIJ2.realView()) != null) {
                        TimonTransmit.android_view_View_postDelayed(viewRealView2, new ARunnableS21S1300000_44(c21506318zK, strLJ, c21505818zF, component, 1), 290L);
                    }
                } else if (numValueOf.intValue() == 4) {
                    JSONObject jSONObject3 = new JSONObject();
                    ComponentRelation.ContainerInfo show2hideContainers6 = componentRelation.getShow2hideContainers();
                    if (show2hideContainers6 == null || (listEmptyList = show2hideContainers6.getNameList()) == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    JSONObject jSONObjectPut3 = jSONObject3.put("target_views", new JSONArray((Collection) listEmptyList)).put("animation", "alpha_out");
                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut3, "JSONObject().put(TARGET_…put(ANIMATION, ALPHA_OUT)");
                    c21506318zK.LIZJ(jSONObjectPut3);
                    ComponentRelation.ContainerInfo show2hideContainers7 = componentRelation.getShow2hideContainers();
                    if (show2hideContainers7 == null) {
                        nameList = null;
                    } else {
                        nameList = show2hideContainers7.getNameList();
                    }
                    LIZJ(nameList);
                    IComponentView iComponentViewLJIIJ3 = component.LJIIJ();
                    if (iComponentViewLJIIJ3 != null && (viewRealView = iComponentViewLJIIJ3.realView()) != null) {
                        TimonTransmit.android_view_View_postDelayed(viewRealView, new ARunnableS21S1300000_44(c21506318zK, strLJ, c21505818zF, component, 2), 290L);
                    }
                }
            }
        }
        MannorContextProviderFactory mannorContextProviderFactory2 = this.LIZ;
        if (mannorContextProviderFactory2 != null && (interfaceC21508218zd = (InterfaceC21508218zd) mannorContextProviderFactory2.LIZIZ(InterfaceC21508218zd.class)) != null) {
            interfaceC21508218zd.LIZ(C21502818yl.LJ(component, c21505818zF), params);
        }
        iReturn.onSuccess("success");
    }
}
