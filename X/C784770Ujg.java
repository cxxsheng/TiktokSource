package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.UUID;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ujg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C784770Ujg implements InterfaceC19328310co {
    public static final C784770Ujg LIZ = new C784770Ujg();
    public static final HashMap<String, C784740Ujd> LIZIZ = new HashMap<>();
    public static final HashMap<String, C784750Uje> LIZJ = new HashMap<>();
    public static final HashMap<String, C784760Ujf> LIZLLL = new HashMap<>();
    public static final HashMap<String, C784730Ujc> LJ = new HashMap<>();
    public static final HashMap<String, String> LJFF = MapsKt__MapsKt.hashMapOf(TuplesKt.to("onCreateView", "fragment_onCreateView_duration"), TuplesKt.to("onViewCreated", "fragment_onViewCreated_duration"), TuplesKt.to("handleData", "handle_data_duration"), TuplesKt.to("initView", "view_initView_duration"), TuplesKt.to("activityOnCreate", "activity_onCreate_duration"), TuplesKt.to("fragmentOnCreate", "fragment_onCreate_duration"), TuplesKt.to("onCreateBasicViewHolder", "onCreateViewHolder_duration"));

    @Override // X.InterfaceC19328310co
    public final String getUniqueKey() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // X.InterfaceC19328310co
    public final void LJIIZILJ(C784790Uji c784790Uji) {
        LJIJJ(c784790Uji);
    }

    @Override // X.InterfaceC19328310co
    public final void LJIILL(C784780Ujh c784780Ujh) {
        LJIJJLI(c784780Ujh);
        LJIJI(c784780Ujh);
    }

    @Override // X.InterfaceC19328310co
    public final void LJ(C784780Ujh c784780Ujh) {
        LIZIZ(c784780Ujh);
        LJIJJLI(c784780Ujh);
        C784760Ujf c784760Ujf = LIZLLL.get(c784780Ujh.LIZ);
        if (c784760Ujf != null) {
            c784760Ujf.LJII = true;
        }
    }

    @Override // X.InterfaceC19328310co
    public final void LJFF(String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        HashMap<String, C784730Ujc> map = LJ;
        C784730Ujc c784730Ujc = map.get(uniqueKey);
        if (c784730Ujc != null) {
            c784730Ujc.LIZJ("duration");
            LJIL(uniqueKey, map, true);
        }
    }

    @Override // X.InterfaceC19328310co
    public final void LJIIIIZZ(String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        HashMap<String, C784730Ujc> map = LJ;
        C784730Ujc c784730Ujc = map.get(uniqueKey);
        if (c784730Ujc != null) {
            c784730Ujc.LIZJ("duration");
            LJIL(uniqueKey, map, true);
        }
    }

    @Override // X.InterfaceC19328310co
    public final void LJIIJ(C784790Uji params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LIZ(params);
        C784760Ujf c784760Ujf = LIZLLL.get(params.LIZ);
        if (c784760Ujf != null) {
            c784760Ujf.LJI = true;
        }
    }

    @Override // X.InterfaceC19328310co
    public final void LJIILIIL(String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        C784730Ujc c784730Ujc = LJ.get(uniqueKey);
        if (c784730Ujc != null && c784730Ujc.LIZLLL) {
            c784730Ujc.LIZJ("loading_bubble_duration");
        }
    }

    @Override // X.InterfaceC19328310co
    public final void LJIILLIIL(String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        C784760Ujf c784760Ujf = LIZLLL.get(uniqueKey);
        if (c784760Ujf != null) {
            c784760Ujf.LJFF = true;
        }
    }

    @Override // X.InterfaceC19328310co
    public final void LJIJ(C784820Ujl c784820Ujl) {
        C784750Uje c784750Uje = LIZJ.get(c784820Ujl.LIZ);
        if (c784750Uje != null) {
            c784750Uje.LIZJ("draw_duration");
        }
    }

    public static void LIZ(C784790Uji c784790Uji) {
        HashMap<String, C784750Uje> map = LIZJ;
        C784750Uje c784750Uje = map.get(c784790Uji.LIZ);
        if (c784750Uje != null) {
            c784750Uje.LIZJ("request_duration");
            if (c784790Uji.LIZIZ == 1) {
                c784750Uje.LIZ.put("request_success", 1);
                return;
            }
            c784750Uje.LIZ.put("request_success", 0);
            c784750Uje.LIZJ("duration");
            LJIL(c784790Uji.LIZ, map, true);
        }
    }

    public static void LIZIZ(C784780Ujh c784780Ujh) {
        C784750Uje c784750Uje;
        if (c784780Ujh.LJ != 1 && (c784750Uje = LIZJ.get(c784780Ujh.LIZ)) != null) {
            c784750Uje.LIZ.put("idl_minimize", Integer.valueOf(c784780Ujh.LJFF));
            c784750Uje.LIZ.put("count", Integer.valueOf(c784780Ujh.LIZIZ));
            c784750Uje.LIZJ("request_duration");
        }
    }

    public static void LJIJI(C784780Ujh c784780Ujh) {
        if (c784780Ujh.LJ == 0) {
            return;
        }
        HashMap<String, C784730Ujc> map = LJ;
        if (map.get(c784780Ujh.LIZ) != null) {
            C3061010m.LIZ();
            return;
        }
        String str = c784780Ujh.LIZ;
        C784730Ujc c784730Ujc = new C784730Ujc();
        HashMap<String, Object> map2 = c784730Ujc.LIZ;
        String str2 = c784780Ujh.LIZJ;
        if (str2 == null) {
            str2 = "";
        }
        map2.put("enter_from", str2);
        c784730Ujc.LIZLLL = true;
        c784730Ujc.LIZJ("duration");
        c784730Ujc.LIZJ("request_duration");
        map.put(str, c784730Ujc);
    }

    public static void LJIJJ(C784790Uji c784790Uji) {
        HashMap<String, C784740Ujd> map = LIZIZ;
        if (map.get(c784790Uji.LIZ) == null) {
            C3061010m.LIZ();
            return;
        }
        C784740Ujd c784740Ujd = map.get(c784790Uji.LIZ);
        if (c784740Ujd == null) {
            return;
        }
        c784740Ujd.LIZ.put("success", Integer.valueOf(c784790Uji.LIZIZ));
        c784740Ujd.LIZ.put("empty", Integer.valueOf(c784790Uji.LIZJ));
        c784740Ujd.LIZJ("duration");
        LJIL(c784790Uji.LIZ, map, true);
    }

    @Override // X.InterfaceC19328310co
    public final void LIZJ(String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        HashMap<String, C784760Ujf> map = LIZLLL;
        C784760Ujf c784760Ujf = map.get(uniqueKey);
        if (c784760Ujf != null) {
            if ((c784760Ujf.LJFF && !c784760Ujf.LJI) || ((c784760Ujf.LIZLLL && !c784760Ujf.LJ) || (c784760Ujf.LJII && !c784760Ujf.LJIIIIZZ))) {
                c784760Ujf.LIZJ("duration");
                LJIL(uniqueKey, map, true);
            } else {
                map.remove(uniqueKey);
            }
        }
    }

    @Override // X.InterfaceC19328310co
    public final void LIZLLL(C784790Uji c784790Uji) {
        LJIJJ(c784790Uji);
        LIZ(c784790Uji);
        C784760Ujf c784760Ujf = LIZLLL.get(c784790Uji.LIZ);
        if (c784760Ujf != null) {
            c784760Ujf.LJ = true;
        }
        C784730Ujc c784730Ujc = LJ.get(c784790Uji.LIZ);
        if (c784730Ujc != null) {
            c784730Ujc.LIZJ("request_duration");
        }
    }

    @Override // X.InterfaceC19328310co
    public final void LJI(String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        C784730Ujc c784730Ujc = LJ.get(uniqueKey);
        if (c784730Ujc != null) {
            if (c784730Ujc.LIZIZ.get("loading_bubble_duration") == null && c784730Ujc.LIZ.get("loading_bubble_duration") == null) {
                c784730Ujc.LIZ.put("loading_bubble_duration", 0);
            } else {
                c784730Ujc.LIZJ("loading_bubble_duration");
            }
        }
    }

    @Override // X.InterfaceC19328310co
    public final void LJII(C784780Ujh c784780Ujh) {
        if (TextUtils.isEmpty(c784780Ujh.LIZJ)) {
            return;
        }
        LJIJJLI(c784780Ujh);
        LIZIZ(c784780Ujh);
        C784760Ujf c784760Ujf = LIZLLL.get(c784780Ujh.LIZ);
        if (c784760Ujf != null && c784780Ujh.LJ == 0) {
            c784760Ujf.LIZLLL = true;
        }
        LJIJI(c784780Ujh);
    }

    @Override // X.InterfaceC19328310co
    public final void LJIIJJI(C784790Uji c784790Uji) {
        LIZ(c784790Uji);
        LJIJJ(c784790Uji);
        C784730Ujc c784730Ujc = LJ.get(c784790Uji.LIZ);
        if (c784730Ujc != null) {
            c784730Ujc.LIZJ("request_duration");
        }
        C784760Ujf c784760Ujf = LIZLLL.get(c784790Uji.LIZ);
        if (c784760Ujf != null) {
            c784760Ujf.LJIIIIZZ = true;
        }
    }

    @Override // X.InterfaceC19328310co
    public final void LJIILJJIL(C784810Ujk c784810Ujk) {
        HashMap<String, C784750Uje> map = LIZJ;
        C784750Uje c784750Uje = map.get(c784810Ujk.LIZ);
        if (c784750Uje != null) {
            c784750Uje.LIZJ("draw_duration");
            c784750Uje.LIZJ("duration");
            LJIL(c784810Ujk.LIZ, map, c784810Ujk.LIZIZ);
        }
        LIZLLL.remove(c784810Ujk.LIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIJJLI(C784780Ujh c784780Ujh) {
        HashMap<String, C784740Ujd> map = LIZIZ;
        String str = c784780Ujh.LIZ;
        AbstractC784720Ujb abstractC784720Ujb = new AbstractC784720Ujb() { // from class: X.0Ujd
            public final String LIZJ = "relation_list_request_response";

            @Override // X.AbstractC784700UjZ
            public final String LIZ() {
                return this.LIZJ;
            }
        };
        HashMap<String, Object> map2 = abstractC784720Ujb.LIZ;
        String str2 = c784780Ujh.LIZJ;
        if (str2 == null) {
            str2 = "";
        }
        map2.put("enter_from", str2);
        abstractC784720Ujb.LIZ.put("type", Integer.valueOf(c784780Ujh.LIZLLL));
        abstractC784720Ujb.LIZ.put("is_loadmore", Integer.valueOf(c784780Ujh.LJ));
        abstractC784720Ujb.LIZ.put("idl_minimize", Integer.valueOf(c784780Ujh.LJFF));
        abstractC784720Ujb.LIZ.put("count", Integer.valueOf(c784780Ujh.LIZIZ));
        abstractC784720Ujb.LIZJ("duration");
        map.put(str, abstractC784720Ujb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC19328310co
    public final void LJIIIZ(C784800Ujj c784800Ujj) {
        if (TextUtils.isEmpty(c784800Ujj.LIZIZ)) {
            return;
        }
        HashMap<String, C784750Uje> map = LIZJ;
        String str = "";
        if (map.get(c784800Ujj.LIZ) != null) {
            C3061010m.LIZ();
        } else {
            String str2 = c784800Ujj.LIZ;
            AbstractC784720Ujb abstractC784720Ujb = new AbstractC784720Ujb() { // from class: X.0Uje
                public final String LIZJ = "relation_list_first_frame";

                @Override // X.AbstractC784700UjZ
                public final String LIZ() {
                    return this.LIZJ;
                }
            };
            HashMap<String, Object> map2 = abstractC784720Ujb.LIZ;
            String str3 = c784800Ujj.LIZIZ;
            if (str3 == null) {
                str3 = "";
            }
            map2.put("enter_from", str3);
            abstractC784720Ujb.LIZJ("duration");
            map.put(str2, abstractC784720Ujb);
        }
        HashMap<String, C784760Ujf> map3 = LIZLLL;
        if (map3.get(c784800Ujj.LIZ) != null) {
            C3061010m.LIZ();
        } else {
            String str4 = c784800Ujj.LIZ;
            C784760Ujf c784760Ujf = new C784760Ujf();
            HashMap<String, Object> map4 = c784760Ujf.LIZ;
            String str5 = c784800Ujj.LIZIZ;
            if (str5 != null) {
                str = str5;
            }
            map4.put("enter_from", str);
            c784760Ujf.LIZJ("duration");
            map3.put(str4, c784760Ujf);
        }
        String str6 = c784800Ujj.LIZIZ;
        if (!TextUtils.isEmpty(str6)) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", str6);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_relation_list_page", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.common.utils.RelationListPerformanceMonitor", "com.ss.android.ugc.aweme.common.utils.RelationListPerformanceMonitor", "mobEnterRelationListPage", "(Ljava/lang/String;)V", "0");
        }
    }

    public static void LJIL(String str, HashMap map, boolean z) {
        InterfaceC784710Uja interfaceC784710Uja = (InterfaceC784710Uja) map.remove(str);
        if (interfaceC784710Uja != null && z) {
            interfaceC784710Uja.LIZIZ();
        }
    }

    @Override // X.InterfaceC19328310co
    public final <R> R LJIIL(String uniqueKey, String methodName, Function0<? extends R> task) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(task, "task");
        long jCurrentTimeMillis = System.currentTimeMillis();
        R rInvoke = task.invoke();
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (LJFF.get(methodName) == null) {
            C3061010m.LIZ();
        } else {
            ArrayList arrayList = new ArrayList();
            C20224513y4.LIZIZ(arrayList, LIZJ.get(uniqueKey));
            C20224513y4.LIZIZ(arrayList, LJ.get(uniqueKey));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                AbstractC784700UjZ abstractC784700UjZ = (AbstractC784700UjZ) it.next();
                String str = LJFF.get(methodName);
                if (str != null) {
                    abstractC784700UjZ.LIZ.put(str, Long.valueOf(jCurrentTimeMillis2));
                }
            }
        }
        return rInvoke;
    }
}
