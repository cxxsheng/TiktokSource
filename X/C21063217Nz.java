package X;

import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Nz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21063217Nz {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String eventName, Map params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        if (((Boolean) C21146617iP.LJJII.getValue(null, C21146617iP.LIZ[24])).booleanValue()) {
            Map mutableMap = MapsKt__MapsKt.toMutableMap(params);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : mutableMap.entrySet()) {
                if (C1419620mw9.LIZ((String) entry.getValue())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            C21152917jQ.LIZ.LIZJ(eventName, CollectionsKt__CollectionsKt.emptyList(), linkedHashMap);
            return;
        }
        C1148780ftJ.LIZLLL(eventName, params, IRoom.class, C274780Aj3.class);
    }

    public static void LIZIZ(String eventName, Map params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        int i = 0;
        Class[] clsArr = {IRoom.class, C274780Aj3.class};
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        do {
            C1148780ftJ.LIZ(linkedHashMap, linkedHashSet, clsArr[i]);
            i++;
        } while (i < 2);
        linkedHashMap.putAll(params);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            c20936016pX.LIZIZ((LogCommon) it.next());
        }
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).dp(eventName, c1148580fsz.LIZIZ, c1148580fsz.LIZ);
    }
}
