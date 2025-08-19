package X;

import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ddG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1061950ddG {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C1061960ddH param) {
        Intrinsics.checkNotNullParameter(param, "param");
        Event event = new Event(param.LIZ, System.currentTimeMillis(), null);
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("eventName", param.LIZIZ);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = param.LIZLLL;
        if (str != null) {
            linkedHashMap.put("state", str);
        }
        String str2 = param.LIZJ;
        if (str2 != null) {
            linkedHashMap.put("groupID", str2);
        }
        String str3 = param.LJFF;
        if (str3 != null) {
            linkedHashMap.put("close_method", str3);
        }
        String str4 = param.LJ;
        if (str4 != null) {
            linkedHashMap.put("cid", str4);
        }
        String str5 = param.LJI;
        if (str5 != null) {
            linkedHashMap.put("containerID", str5);
        }
        String str6 = param.LJII;
        if (str6 != null) {
            linkedHashMap.put("common_id", str6);
        }
        Integer num = param.LJIIIIZZ;
        if (num != null) {
            linkedHashMap.put("height", num);
        }
        Integer num2 = param.LJIIIZ;
        if (num2 != null) {
            linkedHashMap.put("showInDialog", num2);
        }
        pairArr[1] = TuplesKt.to("extraParams", linkedHashMap);
        event.setMapParams(MapsKt__MapsKt.mutableMapOf(pairArr));
        EventCenter.enqueueEvent(event);
    }
}
