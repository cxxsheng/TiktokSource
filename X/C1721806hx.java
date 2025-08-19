package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostLog;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.ReplayEpisodeLog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.06hx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1721806hx {
    public static final C1721806hx LIZIZ = new C1721806hx();
    public static final Class[] LIZJ = {ReplayEpisodeLog.class, C18354070r.class};
    public final Map<Class, ILiveLogFilter> LIZ;

    public C1721806hx() {
        HashMap map = new HashMap();
        this.LIZ = map;
        map.put(ReplayEpisodeLog.class, new C1721606hv());
        map.put(C18354070r.class, new AbstractC1815806x7<C18354070r>() { // from class: X.06hw
            @Override // X.AbstractC1815806x7, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
            public final void filter(Map<String, String> map2) {
                super.filter(map2);
            }

            @Override // X.AbstractC1815806x7, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
            public final void filter(Map map2, Object obj) {
                C18354070r c18354070r = (C18354070r) obj;
                super.filter(map2, c18354070r);
                map2.putAll(c18354070r.LIZ());
            }
        });
    }

    public static HashMap LIZIZ() {
        String str;
        String str2;
        String str3;
        if (C1711606gJ.LIZ(C1721906hy.class) == null) {
            return null;
        }
        AbstractC1711206gF abstractC1711206gFLIZ = C1711606gJ.LIZ(C1721906hy.class);
        abstractC1711206gFLIZ.getClass();
        HashMap map = new HashMap();
        if (abstractC1711206gFLIZ.LJII()) {
            if (abstractC1711206gFLIZ.LJIIJJI()) {
                str = "portrait_half";
            } else if (abstractC1711206gFLIZ.LJIIJ()) {
                str = "portrait_full";
            } else if (abstractC1711206gFLIZ.LJ() && abstractC1711206gFLIZ.LIZLLL()) {
                str = "landscape_half";
            } else if (abstractC1711206gFLIZ.LJFF()) {
                str = "landscape_full";
            } else {
                str = "";
            }
            map.put("is_full_screen_mode", str);
            if (!abstractC1711206gFLIZ.LIZLLL() && !abstractC1711206gFLIZ.LJIIJ()) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            map.put("is_hor", str2);
            if (!abstractC1711206gFLIZ.LIZLLL() && !abstractC1711206gFLIZ.LJIIJ()) {
                str3 = "landscape";
            } else {
                str3 = "portrait";
            }
            map.put("replay_screen_type", str3);
        }
        return map;
    }

    public final ILiveLogFilter LIZJ(Class cls) {
        return (ILiveLogFilter) ((HashMap) this.LIZ).get(cls);
    }

    public static C1721806hx LIZ(DataCenter dataCenter) {
        if (dataCenter == null) {
            return LIZIZ;
        }
        if (!dataCenter.has("data_center_data_replay_logger_key_map")) {
            dataCenter.lambda$put$1("data_center_data_replay_logger_key_map", new C1721806hx());
        }
        return (C1721806hx) dataCenter.get("data_center_data_replay_logger_key_map", (String) new C1721806hx());
    }

    public final void LIZLLL(String str, Map<String, String> map, Object... objArr) {
        HashMap map2 = new HashMap();
        if (map != null) {
            map2.putAll(map);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("livesdk_");
        sb.append("replay_video_");
        if (!str.startsWith(StringBuilderCache.release(sb))) {
            if (str.startsWith("replay_video_")) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("livesdk_");
                sb2.append(str);
                str = StringBuilderCache.release(sb2);
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("livesdk_");
                sb3.append("replay_video_");
                sb3.append(str);
                str = StringBuilderCache.release(sb3);
            }
        }
        if (LIZIZ() != null) {
            for (Map.Entry entry : LIZIZ().entrySet()) {
                map2.put(entry.getKey(), entry.getValue());
            }
        }
        LJ(str, map2, objArr);
    }

    public final void LJ(String str, Map<String, String> map, Object... objArr) {
        HashMap map2 = new HashMap();
        for (Class cls : LIZJ) {
            ((ILiveLogFilter) ((HashMap) this.LIZ).get(cls)).filter(map2);
        }
        for (Object obj : objArr) {
            if (obj != null) {
                if (obj instanceof Class) {
                    if (((HashMap) this.LIZ).containsKey(obj)) {
                        ((ILiveLogFilter) ((HashMap) this.LIZ).get(obj)).filter(map2);
                    }
                } else {
                    if (((HashMap) this.LIZ).containsKey(obj.getClass())) {
                        ((ILiveLogFilter) ((HashMap) this.LIZ).get(obj.getClass())).filter(map2, obj);
                    }
                }
            }
        }
        if (map != null && map.size() > 0) {
            map2.putAll(map);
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
            C1706706fW.LIZ().LIZLLL("ttlive_eventlog", map3);
        }
    }
}
