package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostLog;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.SendGiftResultLog;
import com.bytedance.android.livesdk.vs.model.VSRoomLog;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.075x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18490075x {
    public static final C18490075x LIZJ = new C18490075x();
    public static final Class[] LIZLLL = {C271630Ady.class, VSRoomLog.class};
    public final Map<Class, ILiveLogFilter> LIZ;
    public DataCenter LIZIZ;

    public C18490075x() {
        HashMap map = new HashMap();
        this.LIZ = map;
        this.LIZIZ = null;
        map.put(VSRoomLog.class, new C18489075w());
        map.put(C271630Ady.class, new AbstractC1816306xC<C271630Ady>() { // from class: X.075y
            @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
            public final void filter(Map<String, String> map2) {
                super.filter(map2);
            }

            @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
            public final void filter(Map map2, Object obj) {
                C271630Ady c271630Ady = (C271630Ady) obj;
                super.filter(map2, c271630Ady);
                map2.putAll(c271630Ady.LIZJ());
            }
        });
        map.put(SendGiftResultLog.class, new C1645670sok());
    }

    public final ILiveLogFilter LIZIZ(Class cls) {
        return (ILiveLogFilter) ((HashMap) this.LIZ).get(cls);
    }

    public static C18490075x LIZ(DataCenter dataCenter) {
        if (dataCenter == null) {
            return LIZJ;
        }
        if (!dataCenter.has("data_center_data_vs_logger_key_map")) {
            C18490075x c18490075x = new C18490075x();
            c18490075x.LIZIZ = dataCenter;
            dataCenter.lambda$put$1("data_center_data_vs_logger_key_map", c18490075x);
        }
        return (C18490075x) dataCenter.get("data_center_data_vs_logger_key_map", (String) new C18490075x());
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002c A[PHI: r5
      0x002c: PHI (r5v1 com.bytedance.android.livesdk.vs.model.VSRoomLog) = (r5v0 com.bytedance.android.livesdk.vs.model.VSRoomLog), (r5v2 com.bytedance.android.livesdk.vs.model.VSRoomLog) binds: [B:6:0x0018, B:13:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.lang.String r7, java.util.Map<java.lang.String, java.lang.String> r8, java.lang.Object... r9) {
        /*
            r6 = this;
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            if (r8 == 0) goto La
            r3.putAll(r8)
        La:
            java.util.Map<java.lang.Class, com.bytedance.android.livesdk.log.filter.ILiveLogFilter> r1 = r6.LIZ
            java.lang.Class<com.bytedance.android.livesdk.vs.model.VSRoomLog> r0 = com.bytedance.android.livesdk.vs.model.VSRoomLog.class
            java.util.HashMap r1 = (java.util.HashMap) r1
            java.lang.Object r0 = r1.get(r0)
            X.075w r0 = (X.C18489075w) r0
            com.bytedance.android.livesdk.vs.model.VSRoomLog r5 = r0.LIZIZ
            if (r5 != 0) goto L2c
            int r4 = r9.length
            r2 = 0
        L1c:
            if (r2 >= r4) goto L2a
            r1 = r9[r2]
            boolean r0 = r1 instanceof com.bytedance.android.livesdk.vs.model.VSRoomLog
            if (r0 == 0) goto L27
            com.bytedance.android.livesdk.vs.model.VSRoomLog r1 = (com.bytedance.android.livesdk.vs.model.VSRoomLog) r1
            r5 = r1
        L27:
            int r2 = r2 + 1
            goto L1c
        L2a:
            if (r5 == 0) goto L7c
        L2c:
            int r1 = r5.LJJIIZ
            r0 = 1
            if (r1 == r0) goto L79
            r0 = 2
            if (r1 == r0) goto L79
            r0 = 3
            if (r1 != r0) goto L7c
            java.lang.String r2 = "video_"
        L39:
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r1 = "vs_"
            r0.append(r1)
            r0.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            boolean r0 = r7.startsWith(r0)
            if (r0 != 0) goto L63
            boolean r0 = r7.startsWith(r2)
            if (r0 == 0) goto L67
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r1)
            r0.append(r7)
            java.lang.String r7 = com.bytedance.memoryx.StringBuilderCache.release(r0)
        L63:
            r6.LIZLLL(r7, r3, r9)
            return
        L67:
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r1)
            r0.append(r2)
            r0.append(r7)
            java.lang.String r7 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            goto L63
        L79:
            java.lang.String r2 = "livesdk_"
            goto L39
        L7c:
            java.lang.String r2 = ""
            goto L39
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C18490075x.LIZJ(java.lang.String, java.util.Map, java.lang.Object[]):void");
    }

    public final void LIZLLL(String str, Map<String, String> map, Object... objArr) {
        InterfaceC18492075z interfaceC18492075z;
        HashMap map2 = new HashMap();
        if (objArr != null) {
            for (Class cls : LIZLLL) {
                ((ILiveLogFilter) ((HashMap) this.LIZ).get(cls)).filter(map2);
            }
            for (Object obj : objArr) {
                if (obj != null) {
                    if (obj instanceof Class) {
                        if (((HashMap) this.LIZ).containsKey(obj)) {
                            ((ILiveLogFilter) ((HashMap) this.LIZ).get(obj)).filter(map2);
                        }
                    } else if (((HashMap) this.LIZ).containsKey(obj.getClass())) {
                        ((ILiveLogFilter) ((HashMap) this.LIZ).get(obj.getClass())).filter(map2, obj);
                    }
                }
            }
        }
        if (((HashMap) map).size() > 0) {
            map2.putAll(map);
        }
        DataCenter dataCenter = this.LIZIZ;
        if (dataCenter != null && (interfaceC18492075z = (InterfaceC18492075z) dataCenter.get("video_watch_record_logger_key", (String) null)) != null) {
            map2.put("vs_trigger_watch_record", String.valueOf(interfaceC18492075z.z()));
        }
        if (!StringUtils.isEmpty(str)) {
            IHostLog iHostLog = (IHostLog) ServiceManager.getService(IHostLog.class);
            if (iHostLog != null) {
                iHostLog.logV3(str, map2);
            }
            HashMap map3 = new HashMap();
            for (Map.Entry entry : map2.entrySet()) {
                map3.put(entry.getKey(), entry.getValue());
            }
            LiveTraceLogger.inst().LJIIJJI("ttlive_eventlog", map3);
        }
    }
}
