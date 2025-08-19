package com.bytedance.android.annie.websocket;

import X.InterfaceC1422200n0J;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class SocketManager {
    public static final HashMap<String, HashMap<String, ? super InterfaceC1422200n0J>> LIZ = new HashMap<>();
    public static final Lazy<SocketManager> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(8));

    public static String LIZ(String containerID, String str) {
        Intrinsics.checkNotNullParameter(containerID, "containerID");
        List listLIZIZ = LIZIZ(containerID, str);
        if (listLIZIZ != null) {
            Iterator it = ((ArrayList) listLIZIZ).iterator();
            while (it.hasNext()) {
                ((InterfaceC1422200n0J) it.next()).LIZ();
            }
            if (Unit.INSTANCE != null) {
                return null;
            }
        }
        if (str != null) {
            return "The socketTaskID doesn't exist";
        }
        return "The containerID doesn't exist";
    }

    public static void LIZJ(String str, String str2) {
        HashMap<String, HashMap<String, ? super InterfaceC1422200n0J>> map = LIZ;
        synchronized (map) {
            HashMap<String, ? super InterfaceC1422200n0J> map2 = map.get(str);
            if (map2 != null) {
                map2.remove(str2);
            }
            HashMap<String, ? super InterfaceC1422200n0J> map3 = map.get(str);
            if (map3 != null && map3.isEmpty()) {
                map.remove(str);
            }
        }
    }

    public static List LIZIZ(String str, String str2) {
        Unit unit;
        HashMap<String, HashMap<String, ? super InterfaceC1422200n0J>> map = LIZ;
        synchronized (map) {
            ArrayList arrayList = new ArrayList();
            if (str2 != null) {
                HashMap<String, ? super InterfaceC1422200n0J> map2 = map.get(str);
                if (map2 == null) {
                    return null;
                }
                InterfaceC1422200n0J interfaceC1422200n0J = map2.get(str2);
                Intrinsics.checkNotNull(interfaceC1422200n0J, "null cannot be cast to non-null type com.bytedance.android.annie.websocket.IWebSocketTask");
                arrayList.add(interfaceC1422200n0J);
            } else {
                HashMap<String, ? super InterfaceC1422200n0J> map3 = map.get(str);
                if (map3 != null) {
                    for (InterfaceC1422200n0J interfaceC1422200n0J2 : map3.values()) {
                        Intrinsics.checkNotNull(interfaceC1422200n0J2, "null cannot be cast to non-null type com.bytedance.android.annie.websocket.IWebSocketTask");
                        arrayList.add(interfaceC1422200n0J2);
                    }
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    return null;
                }
            }
            return arrayList;
        }
    }
}
