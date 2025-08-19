package X;

import Y.AComparatorS73S0000000_20;
import android.app.Application;
import android.content.IntentFilter;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.bdauditsdkbase.core.problemscan.InfoReason;
import com.bytedance.bdauditsdkbase.core.problemscan.ServiceReason;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timonbase.TMEnv;
import com.bytedance.timonbase.report.TMDataCollector;
import com.bytedance.timonbase.utils.TMThreadUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0Weg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C832630Weg {
    public long LIZ = 120000;

    public static void LIZJ(C832640Weh c832640Weh) {
        int iIntValue;
        if (c832640Weh == null) {
            return;
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) c832640Weh.LIZJ, new String[]{"#"}, false, 0, 6, (Object) null);
        if (listSplit$default.size() < 2) {
            return;
        }
        String str = (String) listSplit$default.get(0);
        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull((String) listSplit$default.get(1));
        if (intOrNull != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 0;
        }
        if (!CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{113, 114}).contains(Integer.valueOf(iIntValue))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("first component type not interest: ");
            sb.append(iIntValue);
            C832730Weq.LIZ(StringBuilderCache.release(sb));
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("component_name", str);
        jSONObject.put("component_type", iIntValue);
        jSONObject.put("interval", c832640Weh.LIZIZ);
        jSONObject.put("no_exist_record", c832640Weh.LJI);
        jSONObject.put("process", c832640Weh.LIZ);
        jSONObject.put("enter_time", c832640Weh.LIZLLL);
        jSONObject.put("exist_time", c832640Weh.LJ);
        jSONObject.put("exist_source", c832640Weh.LJFF);
        if (iIntValue == 113) {
            if (listSplit$default.size() >= 3) {
                jSONObject.put("extra_info", listSplit$default.get(2));
            }
        } else {
            ServiceReason.h.getClass();
            int i = ServiceReason.LIZJ().getInt(str, 0);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Reason getStartReason:");
            sb2.append(str);
            sb2.append(" value:");
            sb2.append(i);
            C832730Weq.LIZ(StringBuilderCache.release(sb2));
            jSONObject.put("service_start_reason", i);
        }
        C832730Weq.LIZ("report applog: " + jSONObject);
        TMDataCollector.INSTANCE.reportAppLog("timon_process_report", jSONObject, false, null);
    }

    public final C832640Weh LIZ(Map<String, ? extends List<C832620Wef>> map) {
        long jLongValue;
        Object next;
        long jLongValue2;
        long jLongValue3;
        Object next2;
        long jLongValue4;
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        List listFlatten = CollectionsKt__IterablesKt.flatten(linkedHashMap.values());
        ArrayList arrayList = new ArrayList();
        Iterator it = listFlatten.iterator();
        while (true) {
            jLongValue = Long.MAX_VALUE;
            if (!it.hasNext()) {
                break;
            }
            Object next3 = it.next();
            C832620Wef c832620Wef = (C832620Wef) next3;
            if (Intrinsics.areEqual(c832620Wef.LJ, InfoReason.ExitFromTaskRemove.name()) || Intrinsics.areEqual(c832620Wef.LJ, InfoReason.ExitFromApi.name())) {
                Long l = c832620Wef.LIZJ;
                if (l != null) {
                    jLongValue = l.longValue();
                }
                if (jLongValue < jCurrentTimeMillis) {
                    arrayList.add(next3);
                }
            }
        }
        Iterator it2 = arrayList.iterator();
        C832640Weh c832640Weh = null;
        if (!it2.hasNext()) {
            next = null;
        } else {
            next = it2.next();
            if (it2.hasNext()) {
                Long l2 = ((C832620Wef) next).LIZJ;
                if (l2 != null) {
                    jLongValue2 = l2.longValue();
                } else {
                    jLongValue2 = Long.MAX_VALUE;
                }
                do {
                    Object next4 = it2.next();
                    Long l3 = ((C832620Wef) next4).LIZJ;
                    if (l3 != null) {
                        jLongValue3 = l3.longValue();
                    } else {
                        jLongValue3 = Long.MAX_VALUE;
                    }
                    if (jLongValue2 > jLongValue3) {
                        next = next4;
                        jLongValue2 = jLongValue3;
                    }
                } while (it2.hasNext());
            }
        }
        C832620Wef c832620Wef2 = (C832620Wef) next;
        if (c832620Wef2 == null) {
            return null;
        }
        String str = c832620Wef2.LJ;
        Long l4 = c832620Wef2.LIZJ;
        if (l4 != null) {
            jLongValue = l4.longValue();
        }
        C832730Weq.LIZ("find exit record: " + jLongValue);
        Iterator it3 = CollectionsKt___CollectionsKt.sortedWith(CollectionsKt__IterablesKt.flatten(linkedHashMap.values()), new AComparatorS73S0000000_20(1)).iterator();
        while (true) {
            if (it3.hasNext()) {
                next2 = it3.next();
                C832620Wef c832620Wef3 = (C832620Wef) next2;
                if (Intrinsics.areEqual(c832620Wef3.LJ, InfoReason.Enter.name())) {
                    Long l5 = c832620Wef3.LIZLLL;
                    if (l5 != null) {
                        jLongValue4 = l5.longValue();
                    } else {
                        jLongValue4 = 0;
                    }
                    if (jLongValue4 > jLongValue) {
                        break;
                    }
                }
            } else {
                next2 = null;
                break;
            }
        }
        C832620Wef c832620Wef4 = (C832620Wef) next2;
        if (c832620Wef4 == null) {
            return null;
        }
        C832730Weq.LIZ("find enter record: " + c832620Wef4.LJFF);
        Long l6 = c832620Wef4.LIZLLL;
        if (l6 == null) {
            Intrinsics.throwNpe();
        }
        long jLongValue5 = l6.longValue() - jLongValue;
        if (jLongValue5 <= this.LIZ) {
            String str2 = c832620Wef4.LIZ;
            if (str2 == null) {
                Intrinsics.throwNpe();
            }
            c832640Weh = new C832640Weh(str2, c832620Wef4.LJFF, str, jLongValue5, c832620Wef4.LIZLLL.longValue(), jLongValue);
        }
        return c832640Weh;
    }

    public final void LIZIZ(long j, Application application) throws Exception {
        ServiceReason serviceReason = ServiceReason.h;
        serviceReason.getClass();
        Application application2 = TMEnv.LJ;
        if (application2 != null) {
            GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(application2, serviceReason, new IntentFilter(ServiceReason.d));
        }
        ServiceReason.f.set(true);
        ServiceReason.LIZ(null);
        if (!C1246500iQv.LIZJ(application)) {
            return;
        }
        this.LIZ = j;
        Lazy lazy = TMThreadUtils.LIZ;
        ((Handler) TMThreadUtils.LIZJ.getValue()).postDelayed(new RunnableC832650Wei(new ALambdaS851S0100000_20(this, 52)), 20000L);
    }
}
