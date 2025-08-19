package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.aweme.poi.toolkit.btm.btm_checker.interfaces.CheckReason;
import com.bytedance.ies.ugc.aweme.poi.toolkit.btm.btm_checker.interfaces.CheckType;
import com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.ETkitException;
import com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.service.IETKitService;
import com.bytedance.ies.ugc.aweme.poi.toolkit.tracer.simple.SimpleTrace;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0c5B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1002380c5B {
    public static List<? extends InterfaceC1002360c59> LIZ;

    static {
        List<InterfaceC1002360c59> listEmptyList;
        LIZ = CollectionsKt__CollectionsKt.emptyList();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new InterfaceC1002360c59() { // from class: X.0c5D
            @Override // X.InterfaceC1002360c59
            public final void LIZ(Context context, C1002320c55 trackModel) {
                Intrinsics.checkNotNullParameter(trackModel, "trackModel");
                trackModel.LIZIZ.LIZ("local_life", "life_biz_code");
            }
        });
        C1014920cPP c1014920cPPLIZIZ = C1014910cPO.LIZIZ();
        if (c1014920cPPLIZIZ == null || c1014920cPPLIZIZ.LJIIIIZZ()) {
            arrayList.add(new InterfaceC1002360c59() { // from class: X.0c5C
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r6v0, types: [android.content.Context] */
                /* JADX WARN: Type inference failed for: r6v1 */
                /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object] */
                /* JADX WARN: Type inference failed for: r6v6, types: [android.app.Activity] */
                @Override // X.InterfaceC1002360c59
                public final void LIZ(Context context, C1002320c55 trackModel) {
                    List<String> listLIZ;
                    String str;
                    Intrinsics.checkNotNullParameter(trackModel, "trackModel");
                    try {
                        String str2 = trackModel.LIZ;
                        C1014920cPP c1014920cPPLIZIZ2 = C1014910cPO.LIZIZ();
                        if (c1014920cPPLIZIZ2 == null || (listLIZ = c1014920cPPLIZIZ2.LIZ()) == null || !listLIZ.contains(str2)) {
                            return;
                        }
                        Object obj = trackModel.LIZIZ.get("btm");
                        if (!(obj instanceof String) || (str = (String) obj) == null || str.length() == 0) {
                            if (context == 0 && (context = BtmSDK.INSTANCE.getCurrentResumedPage()) == 0 && (context = ActivityStack.getTopActivity()) == 0) {
                                return;
                            }
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            if (!(context instanceof Activity)) {
                                if (context instanceof Fragment) {
                                    Fragment fragment = (Fragment) context;
                                    Intrinsics.checkNotNullParameter(fragment, "<this>");
                                    linkedHashMap.putAll(C1008860cFd.LJIIIIZZ(fragment, "c0.d0"));
                                } else if (context instanceof View) {
                                    View view = (View) context;
                                    Intrinsics.checkNotNullParameter(view, "<this>");
                                    linkedHashMap.putAll(C1008860cFd.LJIIIIZZ(view, "c0.d0"));
                                }
                            } else {
                                Activity activity = (Activity) context;
                                Intrinsics.checkNotNullParameter(activity, "<this>");
                                linkedHashMap.putAll(C1008860cFd.LJIIIIZZ(activity, "c0.d0"));
                            }
                            for (Map.Entry entry : linkedHashMap.entrySet()) {
                                if (entry.getValue() != null) {
                                    trackModel.LIZIZ.LIZ(String.valueOf(entry.getValue()), (String) entry.getKey());
                                }
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.p.too3.mob.ev.int2.BtmAppenderInterceptor", "pr", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        C390001Wt c390001Wt = (C390001Wt) SettingsManager.getInstance().getValueSafely("poi_biz_enter_id_config", C390001Wt.class, null);
        if (c390001Wt == null || c390001Wt.LIZIZ()) {
            arrayList.add(new InterfaceC1002360c59() { // from class: X.0brA
                {
                    Map<String, C970380bFZ> map = C993650br6.LIZ;
                    C993650br6.LIZIZ();
                }

                @Override // X.InterfaceC1002360c59
                public final void LIZ(Context context, C1002320c55 trackModel) {
                    Intrinsics.checkNotNullParameter(trackModel, "trackModel");
                    C993650br6.LIZJ(context, null, null, trackModel, null, 22);
                }
            });
        }
        C1014920cPP c1014920cPPLIZIZ2 = C1014910cPO.LIZIZ();
        if (c1014920cPPLIZIZ2 != null && c1014920cPPLIZIZ2.LJIIJJI()) {
            arrayList.add(new InterfaceC1002360c59() { // from class: X.0c5E
                @Override // X.InterfaceC1002360c59
                public final void LIZ(Context context, C1002320c55 trackModel) {
                    List<String> listLJ;
                    String str;
                    List<BcmRawChain.Item> listEmptyList2;
                    Object objOpt;
                    BcmParams page;
                    BcmParams unit;
                    Intrinsics.checkNotNullParameter(trackModel, "trackModel");
                    Map mapLIZ = SimpleTrace.LIZ();
                    if (mapLIZ != null) {
                        for (Map.Entry entry : mapLIZ.entrySet()) {
                            trackModel.LIZIZ.LIZ(entry.getValue(), (String) entry.getKey());
                        }
                    }
                    C1014920cPP c1014920cPPLIZIZ3 = C1014910cPO.LIZIZ();
                    if (c1014920cPPLIZIZ3 != null) {
                        listLJ = c1014920cPPLIZIZ3.LJ();
                    } else {
                        listLJ = null;
                    }
                    String str2 = trackModel.LIZ;
                    int iLJFF = 0;
                    if (listLJ != null && !listLJ.isEmpty() && listLJ.contains(str2)) {
                        C1014920cPP c1014920cPPLIZIZ4 = C1014910cPO.LIZIZ();
                        if (c1014920cPPLIZIZ4 != null) {
                            iLJFF = c1014920cPPLIZIZ4.LJFF();
                        }
                        Object obj = trackModel.LIZIZ.get("life_req_id");
                        if (obj instanceof String) {
                            str = (String) obj;
                        } else {
                            str = null;
                        }
                        boolean zIsNotNullOrEmpty = StringExtKt.isNotNullOrEmpty(str);
                        if (iLJFF == 0 && zIsNotNullOrEmpty) {
                            return;
                        }
                        BcmRawChain bcmRawChainLJII = C1008860cFd.LJII(20, 4, null);
                        if (bcmRawChainLJII == null || (listEmptyList2 = bcmRawChainLJII.getList()) == null) {
                            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                        }
                        for (BcmRawChain.Item item : listEmptyList2) {
                            BcmRawChain.Item.Content content = item.getContent();
                            if (content == null || (unit = content.getUnit()) == null || (objOpt = unit.opt("life_req_id")) == null) {
                                BcmRawChain.Item.Content content2 = item.getContent();
                                if (content2 != null && (page = content2.getPage()) != null) {
                                    objOpt = page.opt("life_req_id");
                                } else {
                                    objOpt = null;
                                }
                            }
                            if ((objOpt instanceof String) && objOpt != null) {
                                trackModel.LIZIZ.put("is_life_req_id_fallback", Boolean.TRUE);
                                trackModel.LIZIZ.put("life_req_id", objOpt);
                                return;
                            }
                        }
                    }
                }
            });
        }
        ServiceManager.get();
        Set<IETKitService> setCom_bytedance_ies_ugc_aweme_poi_toolkit_mob_event_service_IETKitService = MonsterSingleTon.com_bytedance_ies_ugc_aweme_poi_toolkit_mob_event_service_IETKitService(false);
        Intrinsics.checkNotNullExpressionValue(setCom_bytedance_ies_ugc_aweme_poi_toolkit_mob_event_service_IETKitService, "getServices(...)");
        ArrayList arrayList2 = new ArrayList();
        for (IETKitService iETKitService : setCom_bytedance_ies_ugc_aweme_poi_toolkit_mob_event_service_IETKitService) {
            if (iETKitService == null || (listEmptyList = iETKitService.LIZ()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList2, listEmptyList);
        }
        arrayList.addAll(arrayList2);
        C1014920cPP c1014920cPPLIZIZ3 = C1014910cPO.LIZIZ();
        if (c1014920cPPLIZIZ3 != null && c1014920cPPLIZIZ3.LJIIIZ()) {
            arrayList.add(new AbstractC1015180cPp() { // from class: X.0cPs
                public final List<? extends InterfaceC1015250cPw> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1015250cPw[]{new InterfaceC1015250cPw() { // from class: X.0cPr
                    @Override // X.InterfaceC1015250cPw
                    public final C1015190cPq LIZ(C1015170cPo req) {
                        boolean zLIZ;
                        String str;
                        Intrinsics.checkNotNullParameter(req, "req");
                        Object objLIZIZ = req.LIZ.LIZIZ.LIZIZ();
                        CheckReason checkReason = CheckReason.SUCCESS;
                        if (objLIZIZ instanceof JSONObject) {
                            String strOptString = ((JSONObject) objLIZIZ).optString("btm");
                            Intrinsics.checkNotNull(strOptString);
                            zLIZ = C01XM.LIZ(strOptString);
                        } else {
                            if (objLIZIZ instanceof Map) {
                                Object obj = ((Map) objLIZIZ).get("btm");
                                if ((obj instanceof String) && (str = (String) obj) != null) {
                                    zLIZ = C01XM.LIZ(str);
                                }
                            }
                            zLIZ = false;
                            checkReason = CheckReason.COVER_BTM_NULL;
                            return new C1015190cPq(zLIZ, checkReason, req);
                        }
                        if (!zLIZ) {
                            checkReason = CheckReason.COVER_BTM_NULL;
                        }
                        return new C1015190cPq(zLIZ, checkReason, req);
                    }
                }, new InterfaceC1015250cPw() { // from class: X.0cPn
                    @Override // X.InterfaceC1015250cPw
                    public final C1015190cPq LIZ(C1015170cPo req) {
                        String str;
                        Intrinsics.checkNotNullParameter(req, "req");
                        Object objLIZIZ = req.LIZ.LIZIZ.LIZIZ();
                        CheckReason checkReason = CheckReason.SUCCESS;
                        boolean z = false;
                        if (objLIZIZ instanceof JSONObject) {
                            String strOptString = ((JSONObject) objLIZIZ).optString("btm_pre");
                            if (strOptString != null && strOptString.length() != 0) {
                                z = !StringsKt__StringsKt.contains$default((CharSequence) strOptString, (CharSequence) "c0.d0", false, 2, (Object) null);
                                if (!z) {
                                }
                            }
                            checkReason = CheckReason.COVER_BTM_PRE_CD_NULL;
                        } else {
                            if (objLIZIZ instanceof Map) {
                                Object obj = ((Map) objLIZIZ).get("btm_pre");
                                if ((obj instanceof String) && (str = (String) obj) != null && str.length() != 0) {
                                    z = !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "c0.d0", false, 2, (Object) null);
                                    if (!z) {
                                    }
                                }
                            }
                            checkReason = CheckReason.COVER_BTM_PRE_CD_NULL;
                        }
                        return new C1015190cPq(z, checkReason, req);
                    }
                }});
                public final List<? extends InterfaceC1015260cPx> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1015260cPx[]{new InterfaceC1015260cPx() { // from class: X.0cPi
                    public final List<String> LIZ;

                    {
                        List<String> listLJI;
                        C1014920cPP c1014920cPPLIZIZ4 = C1014910cPO.LIZIZ();
                        this.LIZ = (c1014920cPPLIZIZ4 == null || (listLJI = c1014920cPPLIZIZ4.LJI()) == null) ? new ArrayList<>() : listLJI;
                    }

                    @Override // X.InterfaceC1015260cPx
                    public final boolean LIZ(C1002320c55 model) {
                        Intrinsics.checkNotNullParameter(model, "model");
                        return this.LIZ.contains(model.LIZ);
                    }
                }, new InterfaceC1015260cPx() { // from class: X.0cPj
                    public final double LIZ;

                    {
                        double dLIZIZ;
                        C1014920cPP c1014920cPPLIZIZ4 = C1014910cPO.LIZIZ();
                        double d = 0.0d;
                        if (c1014920cPPLIZIZ4 != null) {
                            dLIZIZ = c1014920cPPLIZIZ4.LIZIZ();
                            if (dLIZIZ >= 0.0d && dLIZIZ <= 1.0d) {
                            }
                            this.LIZ = d;
                        }
                        dLIZIZ = 0.0d;
                        d = dLIZIZ;
                        this.LIZ = d;
                    }

                    @Override // X.InterfaceC1015260cPx
                    public final boolean LIZ(C1002320c55 model) {
                        Intrinsics.checkNotNullParameter(model, "model");
                        if (Random.Default.nextDouble() > this.LIZ) {
                            return true;
                        }
                        return false;
                    }
                }});

                @Override // X.AbstractC1015180cPp
                public final CheckType LIZIZ() {
                    return CheckType.COVER;
                }

                @Override // X.AbstractC1015180cPp
                public final List<InterfaceC1015250cPw> LIZJ() {
                    return this.LIZ;
                }

                @Override // X.AbstractC1015180cPp
                public final List<InterfaceC1015260cPx> LIZLLL() {
                    return this.LIZIZ;
                }
            });
        }
        C1014920cPP c1014920cPPLIZIZ4 = C1014910cPO.LIZIZ();
        if (c1014920cPPLIZIZ4 != null && c1014920cPPLIZIZ4.LJIIJ()) {
            arrayList.add(new AbstractC1015180cPp() { // from class: X.0cPt
                public final List<? extends InterfaceC1015260cPx> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1015260cPx[]{new InterfaceC1015260cPx() { // from class: X.0cPl
                    public final Map<String, C0CYY> LIZ;

                    {
                        Map<String, C0CYY> mapLJIIL;
                        C1014920cPP c1014920cPPLIZIZ5 = C1014910cPO.LIZIZ();
                        this.LIZ = (c1014920cPPLIZIZ5 == null || (mapLJIIL = c1014920cPPLIZIZ5.LJIIL()) == null) ? new LinkedHashMap<>() : mapLJIIL;
                    }

                    @Override // X.InterfaceC1015260cPx
                    public final boolean LIZ(C1002320c55 model) {
                        C0CYY c0cyy;
                        String strLIZ;
                        List<String> listLIZIZ;
                        Map<String, Object> map;
                        Intrinsics.checkNotNullParameter(model, "model");
                        if (!this.LIZ.containsKey(model.LIZ) || (c0cyy = this.LIZ.get(model.LIZ)) == null || (((strLIZ = c0cyy.LIZ()) == null || strLIZ.length() == 0) && (c0cyy == null || (listLIZIZ = c0cyy.LIZIZ()) == null || listLIZIZ.isEmpty()))) {
                            return true;
                        }
                        Object objLIZIZ = model.LIZIZ.LIZIZ();
                        if (c0cyy != null && (map = c0cyy.LIZJ) != null) {
                            if (objLIZIZ instanceof JSONObject) {
                                for (Map.Entry<String, Object> entry : map.entrySet()) {
                                    if (!Intrinsics.areEqual(((JSONObject) objLIZIZ).opt(entry.getKey()), entry.getValue())) {
                                    }
                                }
                                return true;
                            }
                            if (!(objLIZIZ instanceof Map)) {
                                return true;
                            }
                            for (Map.Entry<String, Object> entry2 : map.entrySet()) {
                                if (!Intrinsics.areEqual(((Map) objLIZIZ).get(entry2.getKey()), entry2.getValue())) {
                                }
                            }
                            return true;
                        }
                        return false;
                    }
                }, new InterfaceC1015260cPx() { // from class: X.0cPk
                    public final double LIZ;

                    {
                        double dLJIILIIL;
                        C1014920cPP c1014920cPPLIZIZ5 = C1014910cPO.LIZIZ();
                        double d = 0.0d;
                        if (c1014920cPPLIZIZ5 != null) {
                            dLJIILIIL = c1014920cPPLIZIZ5.LJIILIIL();
                            if (dLJIILIIL >= 0.0d && dLJIILIIL <= 1.0d) {
                            }
                            this.LIZ = d;
                        }
                        dLJIILIIL = 0.0d;
                        d = dLJIILIIL;
                        this.LIZ = d;
                    }

                    @Override // X.InterfaceC1015260cPx
                    public final boolean LIZ(C1002320c55 model) {
                        Intrinsics.checkNotNullParameter(model, "model");
                        if (Random.Default.nextDouble() > this.LIZ) {
                            return true;
                        }
                        return false;
                    }
                }});
                public final List<C1015150cPm> LIZIZ = CollectionsKt__CollectionsJVMKt.listOf(new InterfaceC1015250cPw() { // from class: X.0cPm
                    public final Map<String, C0CYY> LIZ;

                    {
                        Map<String, C0CYY> mapLJIIL;
                        C1014920cPP c1014920cPPLIZIZ5 = C1014910cPO.LIZIZ();
                        this.LIZ = (c1014920cPPLIZIZ5 == null || (mapLJIIL = c1014920cPPLIZIZ5.LJIIL()) == null) ? new LinkedHashMap<>() : mapLJIIL;
                    }

                    @Override // X.InterfaceC1015250cPw
                    public final C1015190cPq LIZ(C1015170cPo req) {
                        String strLIZ;
                        String strLIZ2;
                        Intrinsics.checkNotNullParameter(req, "req");
                        Object objLIZIZ = req.LIZ.LIZIZ.LIZIZ();
                        CheckReason checkReason = CheckReason.SUCCESS;
                        C0CYY c0cyy = this.LIZ.get(req.LIZ.LIZ);
                        List<String> listLIZIZ = null;
                        boolean zLIZIZ = false;
                        if (objLIZIZ instanceof JSONObject) {
                            String strOptString = ((JSONObject) objLIZIZ).optString("btm");
                            Intrinsics.checkNotNull(strOptString);
                            if (strOptString.length() == 0) {
                                return new C1015190cPq(false, CheckReason.COVER_BTM_NULL, req);
                            }
                            if (c0cyy != null) {
                                strLIZ2 = c0cyy.LIZ();
                                listLIZIZ = c0cyy.LIZIZ();
                            } else {
                                strLIZ2 = null;
                            }
                            zLIZIZ = LIZIZ(strLIZ2, strOptString, listLIZIZ);
                        } else {
                            if (objLIZIZ instanceof Map) {
                                Object obj = ((Map) objLIZIZ).get("btm");
                                if (obj == null) {
                                    return new C1015190cPq(false, CheckReason.COVER_BTM_NULL, req);
                                }
                                if (c0cyy != null) {
                                    strLIZ = c0cyy.LIZ();
                                    listLIZIZ = c0cyy.LIZIZ();
                                } else {
                                    strLIZ = null;
                                }
                                zLIZIZ = LIZIZ(strLIZ, (String) obj, listLIZIZ);
                            }
                            checkReason = CheckReason.BTM_INVALID;
                            return new C1015190cPq(zLIZIZ, checkReason, req);
                        }
                        if (!zLIZIZ) {
                            checkReason = CheckReason.BTM_INVALID;
                        }
                        return new C1015190cPq(zLIZIZ, checkReason, req);
                    }

                    public static boolean LIZIZ(String str, String str2, List list) {
                        if (StringExtKt.isNotNullOrEmpty(str)) {
                            Intrinsics.checkNotNull(str);
                            return StringsKt__StringsJVMKt.startsWith$default(str2, str, false, 2, null);
                        }
                        if (list == null || !(!list.isEmpty())) {
                            return false;
                        }
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (StringsKt__StringsJVMKt.startsWith$default(str2, (String) it.next(), false, 2, null)) {
                                return true;
                            }
                        }
                        return false;
                    }
                });

                @Override // X.AbstractC1015180cPp
                public final CheckType LIZIZ() {
                    return CheckType.VALID;
                }

                @Override // X.AbstractC1015180cPp
                public final List<InterfaceC1015250cPw> LIZJ() {
                    return this.LIZIZ;
                }

                @Override // X.AbstractC1015180cPp
                public final List<InterfaceC1015260cPx> LIZLLL() {
                    return this.LIZ;
                }
            });
        }
        arrayList.add(new InterfaceC1002360c59() { // from class: X.0c58
            @Override // X.InterfaceC1002360c59
            public final void LIZ(Context context, C1002320c55 trackModel) {
                Intrinsics.checkNotNullParameter(trackModel, "trackModel");
                Object objLIZIZ = trackModel.LIZIZ.LIZIZ();
                if (objLIZIZ instanceof JSONObject) {
                    TrackerAttributionWrapper.mobClickHelperOnEventV3(trackModel.LIZ, (JSONObject) objLIZIZ, "com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.interceptor.ReportEventTrackInterceptor", "com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.interceptor.ReportEventTrackInterceptor", "process", "(Landroid/content/Context;Lcom/bytedance/ies/ugc/aweme/poi/toolkit/mob/event/TrackModel;)V", "0");
                } else if (objLIZIZ instanceof Map) {
                    TrackerAttributionWrapper.mobClickHelperOnEventV3(trackModel.LIZ, (Map<String, String>) objLIZIZ, "com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.interceptor.ReportEventTrackInterceptor", "com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.interceptor.ReportEventTrackInterceptor", "process", "(Landroid/content/Context;Lcom/bytedance/ies/ugc/aweme/poi/toolkit/mob/event/TrackModel;)V", "0");
                } else {
                    CrashlyticsWrapper.logException(new ETkitException(null));
                }
            }
        });
        LIZ = arrayList;
    }
}
