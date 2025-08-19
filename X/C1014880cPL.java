package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.btm.btm_checker.interfaces.CheckReason;
import com.bytedance.locallife.biz.btm.btm_checker.interfaces.CheckType;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.biz.mob.ETkitException;
import com.bytedance.locallife.biz.mob.interceptor.BizLifecycleEnterIdInterceptor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0cPL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1014880cPL {
    public static List<? extends InterfaceC1015310cQ2> LIZ;

    static {
        LIZ = CollectionsKt__CollectionsKt.emptyList();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new InterfaceC1015310cQ2() { // from class: X.0cPC
            @Override // X.InterfaceC1015310cQ2
            public final void LIZ(Context context, C1014730cP6 trackModel) {
                Intrinsics.checkNotNullParameter(trackModel, "trackModel");
                trackModel.LIZIZ.LIZ("local_life", "life_biz_code");
            }
        });
        if (HostServiceUtilsKt.LJJJLZIJ().LIZIZ()) {
            arrayList.add(new InterfaceC1015310cQ2() { // from class: X.0cPK
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r6v0, types: [android.content.Context] */
                /* JADX WARN: Type inference failed for: r6v1 */
                /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object] */
                @Override // X.InterfaceC1015310cQ2
                public final void LIZ(Context context, C1014730cP6 trackModel) {
                    List<String> listLIZ;
                    String str;
                    Intrinsics.checkNotNullParameter(trackModel, "trackModel");
                    try {
                        String str2 = trackModel.LIZ;
                        C1014930cPQ c1014930cPQ = C1014900cPN.LIZ;
                        if (c1014930cPQ == null || (listLIZ = c1014930cPQ.LIZ()) == null || !listLIZ.contains(str2)) {
                            return;
                        }
                        Object obj = trackModel.LIZIZ.get("btm");
                        if (!(obj instanceof String) || (str = (String) obj) == null || str.length() == 0) {
                            if (context == 0 && (context = HostServiceUtilsKt.LJIIL().LJIIJ()) == 0) {
                                return;
                            }
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            if (!(context instanceof Activity)) {
                                if (context instanceof Fragment) {
                                    Fragment fragment = (Fragment) context;
                                    Intrinsics.checkNotNullParameter(fragment, "<this>");
                                    linkedHashMap.putAll(C1015650cQa.LJFF(fragment, "c0.d0"));
                                } else if (context instanceof View) {
                                    View view = (View) context;
                                    Intrinsics.checkNotNullParameter(view, "<this>");
                                    linkedHashMap.putAll(C1015650cQa.LJFF(view, "c0.d0"));
                                }
                            } else {
                                Activity activity = (Activity) context;
                                Intrinsics.checkNotNullParameter(activity, "<this>");
                                linkedHashMap.putAll(C1015650cQa.LJFF(activity, "c0.d0"));
                            }
                            for (Map.Entry entry : linkedHashMap.entrySet()) {
                                if (entry.getValue() != null) {
                                    trackModel.LIZIZ.LIZ(String.valueOf(entry.getValue()), (String) entry.getKey());
                                }
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.lo.biz.mob.int2.BtmAppenderInterceptor", "pr", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        if (HostServiceUtilsKt.LJJJLZIJ().LJ()) {
            arrayList.add(new BizLifecycleEnterIdInterceptor());
        }
        if (HostServiceUtilsKt.LJJJLZIJ().LIZLLL()) {
            arrayList.add(new InterfaceC1015310cQ2() { // from class: X.0cPI
                @Override // X.InterfaceC1015310cQ2
                public final void LIZ(Context context, C1014730cP6 trackModel) {
                    String str;
                    String strLJIIL;
                    Intrinsics.checkNotNullParameter(trackModel, "trackModel");
                    Map<String, Object> mapLJIILJJIL = HostServiceUtilsKt.LJIIL().LJIILJJIL();
                    if (mapLJIILJJIL != null) {
                        for (Map.Entry<String, Object> entry : mapLJIILJJIL.entrySet()) {
                            trackModel.LIZIZ.LIZ(entry.getValue(), entry.getKey());
                        }
                    }
                    List<String> listLJFF = HostServiceUtilsKt.LJJJLZIJ().LJFF();
                    String str2 = trackModel.LIZ;
                    if (listLJFF != null && !listLJFF.isEmpty() && listLJFF.contains(str2)) {
                        int iLJI = HostServiceUtilsKt.LJJJLZIJ().LJI();
                        Object obj = trackModel.LIZIZ.get("life_req_id");
                        if (obj instanceof String) {
                            str = (String) obj;
                        } else {
                            str = null;
                        }
                        boolean zLIZ = C028N.LIZ(str);
                        if ((iLJI == 0 && zLIZ) || (strLJIIL = HostServiceUtilsKt.LJIIL().LJIIL()) == null) {
                            return;
                        }
                        trackModel.LIZIZ.put("life_req_id", strLJIIL);
                        trackModel.LIZIZ.put("is_life_req_id_fallback", Boolean.TRUE);
                    }
                }
            });
        }
        arrayList.addAll(HostServiceUtilsKt.LJJJLZIJ().LIZJ());
        C1014930cPQ c1014930cPQ = C1014900cPN.LIZ;
        if (c1014930cPQ != null) {
            if (c1014930cPQ.LIZLLL()) {
                arrayList.add(new AbstractC1015050cPc() { // from class: X.0cPZ
                    public final List<? extends InterfaceC1015030cPa> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1015030cPa[]{new InterfaceC1015030cPa() { // from class: X.0cPX
                        @Override // X.InterfaceC1015030cPa
                        public final C1015070cPe LIZ(C1015060cPd req) {
                            boolean zLIZ;
                            String str;
                            Intrinsics.checkNotNullParameter(req, "req");
                            Object objLIZIZ = req.LIZ.LIZIZ.LIZIZ();
                            CheckReason checkReason = CheckReason.SUCCESS;
                            if (objLIZIZ instanceof JSONObject) {
                                String btm = ((JSONObject) objLIZIZ).optString("btm");
                                Intrinsics.checkNotNullExpressionValue(btm, "btm");
                                zLIZ = C01XJ.LIZ(btm);
                            } else {
                                if (objLIZIZ instanceof Map) {
                                    Object obj = ((Map) objLIZIZ).get("btm");
                                    if ((obj instanceof String) && (str = (String) obj) != null) {
                                        zLIZ = C01XJ.LIZ(str);
                                    }
                                }
                                zLIZ = false;
                                checkReason = CheckReason.COVER_BTM_NULL;
                                return new C1015070cPe(zLIZ, checkReason, req);
                            }
                            if (!zLIZ) {
                                checkReason = CheckReason.COVER_BTM_NULL;
                            }
                            return new C1015070cPe(zLIZ, checkReason, req);
                        }
                    }, new InterfaceC1015030cPa() { // from class: X.0cPY
                        @Override // X.InterfaceC1015030cPa
                        public final C1015070cPe LIZ(C1015060cPd req) {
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
                            return new C1015070cPe(z, checkReason, req);
                        }
                    }});
                    public final List<? extends InterfaceC1015040cPb> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1015040cPb[]{new InterfaceC1015040cPb() { // from class: X.0cPR
                        public final List<String> LIZ;

                        {
                            List<String> listLIZJ;
                            C1014930cPQ c1014930cPQ2 = C1014900cPN.LIZ;
                            C1014930cPQ c1014930cPQ3 = C1014900cPN.LIZ;
                            this.LIZ = (c1014930cPQ3 == null || (listLIZJ = c1014930cPQ3.LIZJ()) == null) ? new ArrayList<>() : listLIZJ;
                        }

                        @Override // X.InterfaceC1015040cPb
                        public final boolean LIZ(C1014730cP6 model) {
                            Intrinsics.checkNotNullParameter(model, "model");
                            return this.LIZ.contains(model.LIZ);
                        }
                    }, new InterfaceC1015040cPb() { // from class: X.0cPS
                        public final double LIZ;

                        {
                            double dLIZIZ;
                            C1014930cPQ c1014930cPQ2 = C1014900cPN.LIZ;
                            double d = 0.0d;
                            if (c1014930cPQ2 != null) {
                                dLIZIZ = c1014930cPQ2.LIZIZ();
                                if (dLIZIZ >= 0.0d && dLIZIZ <= 1.0d) {
                                }
                                this.LIZ = d;
                            }
                            dLIZIZ = 0.0d;
                            d = dLIZIZ;
                            this.LIZ = d;
                        }

                        @Override // X.InterfaceC1015040cPb
                        public final boolean LIZ(C1014730cP6 model) {
                            Intrinsics.checkNotNullParameter(model, "model");
                            if (Random.Default.nextDouble() > this.LIZ) {
                                return true;
                            }
                            return false;
                        }
                    }});

                    @Override // X.AbstractC1015050cPc
                    public final CheckType LIZIZ() {
                        return CheckType.COVER;
                    }

                    @Override // X.AbstractC1015050cPc
                    public final List<InterfaceC1015030cPa> LIZJ() {
                        return this.LIZ;
                    }

                    @Override // X.AbstractC1015050cPc
                    public final List<InterfaceC1015040cPb> LIZLLL() {
                        return this.LIZIZ;
                    }
                });
            }
            if (c1014930cPQ != null && c1014930cPQ.LJ()) {
                arrayList.add(new AbstractC1015050cPc() { // from class: X.0cPV
                    public final List<? extends InterfaceC1015040cPb> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1015040cPb[]{new InterfaceC1015040cPb() { // from class: X.0cPU
                        public final Map<String, C0CYX> LIZ;

                        {
                            Map<String, C0CYX> mapLJFF;
                            C1014930cPQ c1014930cPQ2 = C1014900cPN.LIZ;
                            this.LIZ = (c1014930cPQ2 == null || (mapLJFF = c1014930cPQ2.LJFF()) == null) ? new LinkedHashMap<>() : mapLJFF;
                        }

                        @Override // X.InterfaceC1015040cPb
                        public final boolean LIZ(C1014730cP6 model) {
                            C0CYX c0cyx;
                            String strLIZ;
                            List<String> listLIZIZ;
                            Map<String, Object> map;
                            Intrinsics.checkNotNullParameter(model, "model");
                            if (!this.LIZ.containsKey(model.LIZ) || (c0cyx = this.LIZ.get(model.LIZ)) == null || (((strLIZ = c0cyx.LIZ()) == null || strLIZ.length() == 0) && (c0cyx == null || (listLIZIZ = c0cyx.LIZIZ()) == null || listLIZIZ.isEmpty()))) {
                                return true;
                            }
                            Object objLIZIZ = model.LIZIZ.LIZIZ();
                            if (c0cyx != null && (map = c0cyx.LIZJ) != null) {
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
                    }, new InterfaceC1015040cPb() { // from class: X.0cPT
                        public final double LIZ;

                        {
                            double dLJI;
                            C1014930cPQ c1014930cPQ2 = C1014900cPN.LIZ;
                            double d = 0.0d;
                            if (c1014930cPQ2 != null) {
                                dLJI = c1014930cPQ2.LJI();
                                if (dLJI >= 0.0d && dLJI <= 1.0d) {
                                }
                                this.LIZ = d;
                            }
                            dLJI = 0.0d;
                            d = dLJI;
                            this.LIZ = d;
                        }

                        @Override // X.InterfaceC1015040cPb
                        public final boolean LIZ(C1014730cP6 model) {
                            Intrinsics.checkNotNullParameter(model, "model");
                            if (Random.Default.nextDouble() > this.LIZ) {
                                return true;
                            }
                            return false;
                        }
                    }});
                    public final List<C1014990cPW> LIZIZ = CollectionsKt__CollectionsJVMKt.listOf(new InterfaceC1015030cPa() { // from class: X.0cPW
                        public final Map<String, C0CYX> LIZ;

                        {
                            Map<String, C0CYX> mapLJFF;
                            C1014930cPQ c1014930cPQ2 = C1014900cPN.LIZ;
                            this.LIZ = (c1014930cPQ2 == null || (mapLJFF = c1014930cPQ2.LJFF()) == null) ? new LinkedHashMap<>() : mapLJFF;
                        }

                        @Override // X.InterfaceC1015030cPa
                        public final C1015070cPe LIZ(C1015060cPd req) {
                            String strLIZ;
                            String strLIZ2;
                            Intrinsics.checkNotNullParameter(req, "req");
                            Object objLIZIZ = req.LIZ.LIZIZ.LIZIZ();
                            CheckReason checkReason = CheckReason.SUCCESS;
                            C0CYX c0cyx = this.LIZ.get(req.LIZ.LIZ);
                            List<String> listLIZIZ = null;
                            boolean zLIZIZ = false;
                            if (objLIZIZ instanceof JSONObject) {
                                String realBtm = ((JSONObject) objLIZIZ).optString("btm");
                                Intrinsics.checkNotNullExpressionValue(realBtm, "realBtm");
                                if (realBtm.length() == 0) {
                                    return new C1015070cPe(false, CheckReason.COVER_BTM_NULL, req);
                                }
                                if (c0cyx != null) {
                                    strLIZ2 = c0cyx.LIZ();
                                    listLIZIZ = c0cyx.LIZIZ();
                                } else {
                                    strLIZ2 = null;
                                }
                                zLIZIZ = LIZIZ(strLIZ2, realBtm, listLIZIZ);
                            } else {
                                if (objLIZIZ instanceof Map) {
                                    Object obj = ((Map) objLIZIZ).get("btm");
                                    if (obj == null) {
                                        return new C1015070cPe(false, CheckReason.COVER_BTM_NULL, req);
                                    }
                                    if (c0cyx != null) {
                                        strLIZ = c0cyx.LIZ();
                                        listLIZIZ = c0cyx.LIZIZ();
                                    } else {
                                        strLIZ = null;
                                    }
                                    zLIZIZ = LIZIZ(strLIZ, (String) obj, listLIZIZ);
                                }
                                checkReason = CheckReason.BTM_INVALID;
                                return new C1015070cPe(zLIZIZ, checkReason, req);
                            }
                            if (!zLIZIZ) {
                                checkReason = CheckReason.BTM_INVALID;
                            }
                            return new C1015070cPe(zLIZIZ, checkReason, req);
                        }

                        public static boolean LIZIZ(String str, String str2, List list) {
                            if (C028N.LIZ(str)) {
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

                    @Override // X.AbstractC1015050cPc
                    public final CheckType LIZIZ() {
                        return CheckType.VALID;
                    }

                    @Override // X.AbstractC1015050cPc
                    public final List<InterfaceC1015030cPa> LIZJ() {
                        return this.LIZIZ;
                    }

                    @Override // X.AbstractC1015050cPc
                    public final List<InterfaceC1015040cPb> LIZLLL() {
                        return this.LIZ;
                    }
                });
            }
        }
        arrayList.add(new InterfaceC1015310cQ2() { // from class: X.0cPy
            @Override // X.InterfaceC1015310cQ2
            public final void LIZ(Context context, C1014730cP6 trackModel) {
                Intrinsics.checkNotNullParameter(trackModel, "trackModel");
                Object objLIZIZ = trackModel.LIZIZ.LIZIZ();
                if (objLIZIZ instanceof JSONObject) {
                    HostServiceUtilsKt.LJJJLZIJ().sendEvent(trackModel.LIZ, (JSONObject) objLIZIZ);
                } else {
                    if (objLIZIZ instanceof Map) {
                        HostServiceUtilsKt.LJJJLZIJ().sendEvent(trackModel.LIZ, (Map<String, String>) objLIZIZ);
                        return;
                    }
                    ETkitException eTkitException = new ETkitException(null);
                    HostServiceUtilsKt.LJIIZILJ().LJIIIZ();
                    HostServiceUtilsKt.LIZ().LIZIZ(eTkitException);
                }
            }
        });
        LIZ = arrayList;
    }
}
