package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basic.experiment.NearbyCommonHalfTTIOpt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

@ABKey("nearby_half_screen_perf_opt")
/* renamed from: X.0c3p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1001540c3p {
    public static final C1001540c3p LIZ = new C1001540c3p();
    public static final Map<String, Object> LIZIZ;
    public static final Map<String, C1001530c3o> LIZJ;

    static {
        Map<String, Object> map = (Map) ABManager.getInstance().getValueSafely(true, "nearby_half_screen_perf_opt", 31744, Map.class, null);
        if (map == null) {
            map = null;
        }
        LIZIZ = map;
        LIZJ = new LinkedHashMap();
    }

    public static C1001530c3o LIZ(String schema) {
        Set<String> setKeySet;
        Unit unit;
        List list;
        Number number;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        Number number2;
        long jLongValue;
        Integer numValueOf;
        Long lValueOf;
        Integer numValueOf2;
        boolean z7;
        Integer numValueOf3;
        Number number3;
        Number number4;
        Number number5;
        Number number6;
        Number number7;
        Number number8;
        Number number9;
        Number number10;
        Number number11;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Map<String, C1001530c3o> map = LIZJ;
        if (map.containsKey(schema)) {
            return (C1001530c3o) ((LinkedHashMap) map).get(schema);
        }
        Map<String, Object> map2 = LIZIZ;
        if (map2 != null && (setKeySet = map2.keySet()) != null) {
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                try {
                    Object obj = LIZIZ.get(it.next());
                    if (!(obj instanceof Map)) {
                        obj = null;
                    }
                    Map map3 = (Map) obj;
                    if (map3 != null) {
                        Object obj2 = map3.get("schema");
                        if ((obj2 instanceof List) && (list = (List) obj2) != null) {
                            ArrayList arrayList = new ArrayList();
                            for (Object obj3 : list) {
                                if (!StringsKt__StringsKt.contains$default((CharSequence) schema, (CharSequence) obj3, false, 2, (Object) null)) {
                                    arrayList.add(obj3);
                                }
                            }
                            if (arrayList.isEmpty()) {
                                C1001530c3o c1001530c3o = new C1001530c3o();
                                Object obj4 = map3.get("enable_open_ahead");
                                if (obj4 instanceof Number) {
                                    number = (Number) obj4;
                                } else {
                                    number = null;
                                }
                                boolean z8 = true;
                                if (number != null && number.intValue() != 1) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                c1001530c3o.LJIIZILJ(z);
                                Object obj5 = map3.get("disable_diamond_cache");
                                if ((obj5 instanceof Number) && (number11 = (Number) obj5) != null && number11.intValue() != 1) {
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                c1001530c3o.LJIIJJI(z2);
                                Object obj6 = map3.get("disable_feed_cache");
                                if ((obj6 instanceof Number) && (number10 = (Number) obj6) != null && number10.intValue() != 1) {
                                    z3 = false;
                                } else {
                                    z3 = true;
                                }
                                c1001530c3o.LJIIL(z3);
                                Object obj7 = map3.get("disable_lynx_preload");
                                if ((obj7 instanceof Number) && (number9 = (Number) obj7) != null && number9.intValue() != 1) {
                                    z4 = false;
                                } else {
                                    z4 = true;
                                }
                                c1001530c3o.LJIILIIL(z4);
                                Object obj8 = map3.get("enable_feed_render_delay");
                                if ((obj8 instanceof Number) && (number8 = (Number) obj8) != null && number8.intValue() != 1) {
                                    z5 = false;
                                } else {
                                    z5 = true;
                                }
                                c1001530c3o.LJIILL(z5);
                                Object obj9 = map3.get("enable_feed_render_trigger_from_event");
                                if ((obj9 instanceof Number) && (number7 = (Number) obj9) != null && number7.intValue() != 1) {
                                    z6 = false;
                                } else {
                                    z6 = true;
                                }
                                c1001530c3o.LJIILLIIL(z6);
                                Object obj10 = map3.get("feed_render_delay_timeout");
                                if (obj10 instanceof Number) {
                                    number2 = (Number) obj10;
                                } else {
                                    number2 = null;
                                }
                                if (number2 == null) {
                                    jLongValue = 2000;
                                } else {
                                    jLongValue = number2.longValue();
                                }
                                c1001530c3o.LJIJI(jLongValue);
                                Object obj11 = map3.get("enable_diamond_render_delay");
                                if ((obj11 instanceof Number) && (number6 = (Number) obj11) != null) {
                                    numValueOf = Integer.valueOf(number6.intValue());
                                } else {
                                    numValueOf = null;
                                }
                                c1001530c3o.LJIILJJIL(C547560LSt.LIZIZ(0, numValueOf));
                                Object obj12 = map3.get("diamond_render_delay_timeout");
                                if ((obj12 instanceof Number) && (number5 = (Number) obj12) != null) {
                                    lValueOf = Long.valueOf(number5.longValue());
                                } else {
                                    lValueOf = null;
                                }
                                c1001530c3o.LJIIJ(C547560LSt.LIZJ(2000L, lValueOf));
                                Object obj13 = map3.get("enable_prefetch");
                                if ((obj13 instanceof Number) && (number4 = (Number) obj13) != null) {
                                    numValueOf2 = Integer.valueOf(number4.intValue());
                                } else {
                                    numValueOf2 = null;
                                }
                                if (C547560LSt.LIZIZ(0, numValueOf2) == 1) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                c1001530c3o.LJIJ(z7);
                                Object obj14 = map3.get("remove_delay");
                                if ((obj14 instanceof Number) && (number3 = (Number) obj14) != null) {
                                    numValueOf3 = Integer.valueOf(number3.intValue());
                                } else {
                                    numValueOf3 = null;
                                }
                                if (C547560LSt.LIZIZ(0, numValueOf3) != 1) {
                                    z8 = false;
                                }
                                c1001530c3o.LJIJJ(z8);
                                LIZJ.put(schema, c1001530c3o);
                                return c1001530c3o;
                            }
                        }
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    Result.m1866constructorimpl(unit);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.op.nea108", "gcon", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
        if (C547560LSt.LIZLLL(NearbyCommonHalfTTIOpt.LIZIZ().getDefaultDelay(), false)) {
            C1001530c3o c1001530c3o2 = new C1001530c3o();
            c1001530c3o2.LJIILJJIL(2);
            return c1001530c3o2;
        }
        LIZJ.put(schema, null);
        return null;
    }
}
