package X;

import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.broadcast.CommonDot;
import com.bytedance.android.livesdkapi.depend.model.broadcast.ItemDotInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nZL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1443920nZL {
    public static final Map<String, String> LIZ = new LinkedHashMap();

    public static void LIZJ(String str, ItemDotInfo itemDotInfo) {
        CommonDot dot;
        String string;
        CommonDot dot2;
        String string2;
        if (C633240Olr.LIZ()) {
            if (itemDotInfo != null && (dot2 = itemDotInfo.getDot()) != null && (string2 = Long.valueOf(dot2.getId()).toString()) != null) {
                ((IBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).getDotManager().LIZ(new C1443960nZP(0, 0, string2, 14));
            }
            if (str == null) {
                return;
            }
            ((IBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).getDotManager().LIZ(new C1443960nZP(0, 0, str, 14));
            return;
        }
        if (itemDotInfo != null && (dot = itemDotInfo.getDot()) != null && (string = Long.valueOf(dot.getId()).toString()) != null) {
            ((IBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).getBroadcastDotManager().LJ(string);
        }
        if (str == null) {
            return;
        }
        Map<String, String> map = LIZ;
        if (((LinkedHashMap) map).get(str) == null) {
            if (C14H2.LIZ("FLOW_FEEDBACK", str)) {
                map.put(str, "2");
                return;
            }
            return;
        }
        map.put(str, "2");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(java.lang.String r5, int r6, com.bytedance.android.livesdkapi.depend.model.broadcast.ItemDotInfo r7) {
        /*
            if (r7 == 0) goto L3e
            com.bytedance.android.livesdkapi.depend.model.broadcast.CommonDot r0 = r7.getDot()
        L6:
            r4 = 1
            if (r0 == 0) goto L40
            java.lang.Class<com.bytedance.android.live.broadcast.api.IBroadcastService> r0 = com.bytedance.android.live.broadcast.api.IBroadcastService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.broadcast.api.IBroadcastService r0 = (com.bytedance.android.live.broadcast.api.IBroadcastService) r0
            X.0nYT r1 = r0.getBroadcastDotManager()
            com.bytedance.android.livesdkapi.depend.model.broadcast.CommonDot r0 = r7.getDot()
            boolean r0 = r1.LIZ(r0)
            if (r0 == 0) goto L40
            java.lang.Class<com.bytedance.android.live.broadcast.api.IBroadcastService> r0 = com.bytedance.android.live.broadcast.api.IBroadcastService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.broadcast.api.IBroadcastService r0 = (com.bytedance.android.live.broadcast.api.IBroadcastService) r0
            X.0nYT r2 = r0.getBroadcastDotManager()
            com.bytedance.android.livesdkapi.depend.model.broadcast.CommonDot r0 = r7.getDot()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            long r0 = r0.getId()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r2.LJFF(r0)
            return r4
        L3e:
            r0 = 0
            goto L6
        L40:
            r0 = 0
            if (r5 != 0) goto L44
            return r0
        L44:
            if (r6 != 0) goto L47
            return r0
        L47:
            java.util.Map<java.lang.String, java.lang.String> r3 = X.C1443920nZL.LIZ
            r0 = r3
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r0 = r0.get(r5)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L77
            java.lang.Integer r0 = kotlin.text.StringsKt.toIntOrNull(r0)
            if (r0 == 0) goto L77
            int r2 = r0.intValue()
        L5e:
            r1 = 2
            if (r2 >= r1) goto L75
            if (r6 == r4) goto L72
            if (r6 != r1) goto L75
            int r0 = r2 + 1
        L67:
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r3.put(r5, r0)
            if (r2 < r1) goto L71
            r4 = 0
        L71:
            return r4
        L72:
            int r0 = r2 + 2
            goto L67
        L75:
            r0 = r2
            goto L67
        L77:
            r2 = 0
            goto L5e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1443920nZL.LIZ(java.lang.String, int, com.bytedance.android.livesdkapi.depend.model.broadcast.ItemDotInfo):boolean");
    }

    public static boolean LIZIZ(String str, int i, ItemDotInfo itemDotInfo) {
        CommonDot dot;
        if (itemDotInfo != null) {
            dot = itemDotInfo.getDot();
        } else {
            dot = null;
        }
        int i2 = 1;
        if (dot != null) {
            CommonDot dot2 = itemDotInfo.getDot();
            Intrinsics.checkNotNull(dot2);
            String strValueOf = String.valueOf(dot2.getId());
            CommonDot dot3 = itemDotInfo.getDot();
            Intrinsics.checkNotNull(dot3);
            int appearMode = dot3.getAppearMode();
            CommonDot dot4 = itemDotInfo.getDot();
            Intrinsics.checkNotNull(dot4);
            C1443960nZP c1443960nZP = new C1443960nZP(appearMode, dot4.getDisappearMode(), strValueOf, 8);
            if (((IBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).getDotManager().LIZIZ(c1443960nZP, null)) {
                List<String> list = C1443930nZM.LIZ;
                C1443950nZO.LIZ(c1443960nZP, "在shanghai 新黄点中可以展示");
                ((IBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).getDotManager().LIZJ(c1443960nZP);
                return true;
            }
            List<String> list2 = C1443930nZM.LIZ;
            C1443950nZO.LIZ(c1443960nZP, "在shanghai 新黄点中不可以展示");
            return false;
        }
        if (str == null || i == 0) {
            return false;
        }
        if (i != 1) {
            if (i != 2) {
                i2 = 0;
            }
        } else {
            i2 = 999;
        }
        C1443960nZP c1443960nZP2 = new C1443960nZP(0, i2, str, 10);
        boolean zLIZIZ = ((IBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).getDotManager().LIZIZ(c1443960nZP2, null);
        List<String> list3 = C1443930nZM.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("在zechen 新黄点中的展示结果是");
        sb.append(zLIZIZ);
        C1443950nZO.LIZ(c1443960nZP2, StringBuilderCache.release(sb));
        ((IBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).getDotManager().LIZJ(c1443960nZP2);
        return zLIZIZ;
    }
}
