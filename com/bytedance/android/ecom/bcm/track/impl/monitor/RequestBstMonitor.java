package com.bytedance.android.ecom.bcm.track.impl.monitor;

import X.C14S1;
import X.C155N;
import X.C2302751Ey6;
import X.C2302761Ey7;
import X.C2303371Ez6;
import X.C638240Otv;
import X.C963270b46;
import X.C967430bAo;
import X.InterfaceC2302121Ex5;
import com.bytedance.android.ecom.bcm.track.impl.monitor.ContentParser;
import com.bytedance.android.ecom.bcm.track.impl.setting.Setting;
import com.bytedance.retrofit2.intercept.Interceptor;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes47.dex */
public final class RequestBstMonitor implements C14S1 {
    public static boolean enable;
    public static InterfaceC2302121Ex5 interruptHandler;
    public static boolean isInit;
    public static volatile boolean reportSuccess;
    public static final RequestBstMonitor INSTANCE = new RequestBstMonitor();
    public static Map<String, ? extends List<C963270b46>> monitorMethods = MapsKt__MapsKt.emptyMap();
    public static Map<String, ? extends List<C638240Otv>> collectInfoMethods = MapsKt__MapsKt.emptyMap();

    public final InterfaceC2302121Ex5 getInterruptHandler() {
        return null;
    }

    public final void setInterruptHandler(InterfaceC2302121Ex5 interfaceC2302121Ex5) {
    }

    public final boolean getReportSuccess() {
        return reportSuccess;
    }

    @Override // X.C14S1
    public Interceptor getInterceptor() {
        C2303371Ez6 c2303371Ez6 = Setting.LIZ;
        if (Setting.LIZ.LIZIZ().LIZ() == 1) {
            return new BstInterceptor(CollectionsKt__CollectionsKt.listOf((Object[]) new ContentParser[]{ContentParser.Form.LIZIZ, C155N.LIZIZ}));
        }
        return null;
    }

    public final void setReportSuccess(boolean z) {
        reportSuccess = z;
    }

    public final synchronized List<C638240Otv> getAppendInfo(String str) {
        List<C638240Otv> list;
        C2303371Ez6 c2303371Ez6 = Setting.LIZ;
        if (Setting.LIZ.LIZIZ().LIZ() == 1) {
            list = collectInfoMethods.get(str);
        } else {
            list = null;
        }
        return list;
    }

    public final synchronized List<C963270b46> getCheckPoint(String str) {
        List<C963270b46> list;
        C2303371Ez6 c2303371Ez6 = Setting.LIZ;
        if (Setting.LIZ.LIZIZ().LIZ() == 1) {
            list = monitorMethods.get(str);
        } else {
            list = null;
        }
        return list;
    }

    public final synchronized void updateSetting(C2302761Ey7 c2302761Ey7) {
        boolean z;
        isInit = true;
        boolean z2 = false;
        if (c2302761Ey7.LIZLLL() == 1) {
            z = true;
        } else {
            z = false;
        }
        enable = z;
        if (c2302761Ey7.LIZJ() == 1) {
            z2 = true;
        }
        reportSuccess = z2;
        if (!enable) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (C2302751Ey6 c2302751Ey6 : c2302761Ey7.LIZIZ()) {
            for (String str : c2302751Ey6.LIZJ()) {
                linkedHashMap.put(str, c2302751Ey6.LIZIZ());
                List<C638240Otv> listLIZ = c2302751Ey6.LIZ();
                if (!listLIZ.isEmpty()) {
                    linkedHashMap2.put(str, listLIZ);
                }
            }
        }
        monitorMethods = linkedHashMap;
        collectInfoMethods = linkedHashMap2;
        ((ConcurrentHashMap) C967430bAo.LIZ).clear();
    }
}
