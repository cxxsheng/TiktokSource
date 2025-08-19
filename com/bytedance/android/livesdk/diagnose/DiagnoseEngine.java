package com.bytedance.android.livesdk.diagnose;

import X.C935320aL1;
import X.C935770aLk;
import X.InterfaceC935840aLr;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class DiagnoseEngine {
    public static volatile DiagnoseEngine LJII;
    public boolean LJFF;
    public final LinkedList<JSONObject> LIZ = new LinkedList<>();
    public final LinkedList<JSONObject> LIZIZ = new LinkedList<>();
    public final LinkedList<JSONObject> LIZJ = new LinkedList<>();
    public final LinkedList<JSONObject> LIZLLL = new LinkedList<>();
    public final Map<Integer, InterfaceC935840aLr> LJ = new ConcurrentHashMap();
    public C935770aLk LJI = null;

    public static DiagnoseEngine LIZLLL() {
        if (LJII == null) {
            synchronized (DiagnoseEngine.class) {
                if (LJII == null) {
                    LJII = new DiagnoseEngine();
                }
            }
        }
        return LJII;
    }

    public final boolean LIZIZ(int i) {
        if (!this.LIZ.isEmpty()) {
            this.LIZ.clear();
        }
        this.LIZ.addAll(C935320aL1.LIZIZ().d);
        LJ(this.LIZ);
        if (this.LIZ.size() < i) {
            return false;
        }
        if (!this.LIZIZ.isEmpty()) {
            this.LIZIZ.clear();
        }
        this.LIZIZ.addAll(C935320aL1.LIZIZ().f);
        LJ(this.LIZIZ);
        if (!this.LIZJ.isEmpty()) {
            this.LIZJ.clear();
        }
        this.LIZJ.addAll(C935320aL1.LIZIZ().g);
        LJ(this.LIZJ);
        if (!this.LIZLLL.isEmpty()) {
            this.LIZLLL.clear();
        }
        this.LIZLLL.addAll(C935320aL1.LIZIZ().h);
        LJ(this.LIZLLL);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0038 A[Catch: Exception -> 0x0049, TryCatch #0 {Exception -> 0x0049, blocks: (B:2:0x0000, B:4:0x000d, B:6:0x0021, B:7:0x0026, B:9:0x002e, B:14:0x003d, B:13:0x0038), top: B:19:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.bytedance.android.livesdk.diagnose.DiagnoseResult r6) throws org.json.JSONException {
        /*
            r5 = this;
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L49
            r4.<init>()     // Catch: java.lang.Exception -> L49
            java.util.LinkedList<org.json.JSONObject> r0 = r5.LIZ     // Catch: java.lang.Exception -> L49
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Exception -> L49
            if (r0 != 0) goto L38
            java.util.HashMap r3 = new java.util.HashMap     // Catch: java.lang.Exception -> L49
            r3.<init>()     // Catch: java.lang.Exception -> L49
            java.lang.String r1 = "performanceData"
            java.util.LinkedList<org.json.JSONObject> r0 = r5.LIZ     // Catch: java.lang.Exception -> L49
            r3.put(r1, r0)     // Catch: java.lang.Exception -> L49
            com.bytedance.android.livesdk.diagnose.DiagnoseEngine r0 = com.bytedance.android.livesdk.diagnose.DiagnoseEngine.LJII     // Catch: java.lang.Exception -> L49
            boolean r2 = X.C935760aLj.LIZ(r0, r6)     // Catch: java.lang.Exception -> L49
            if (r2 == 0) goto L26
            java.lang.String r0 = "网络异常#"
            r4.append(r0)     // Catch: java.lang.Exception -> L49
        L26:
            com.bytedance.android.livesdk.diagnose.DiagnoseEngine r0 = com.bytedance.android.livesdk.diagnose.DiagnoseEngine.LJII     // Catch: java.lang.Exception -> L49
            boolean r1 = X.C935740aLh.LIZ(r0, r3, r6)     // Catch: java.lang.Exception -> L49
            if (r1 == 0) goto L33
            java.lang.String r0 = "功耗异常"
            r4.append(r0)     // Catch: java.lang.Exception -> L49
        L33:
            if (r2 != 0) goto L3d
            if (r1 == 0) goto L38
            goto L3d
        L38:
            java.lang.String r0 = "其他"
            r4.append(r0)     // Catch: java.lang.Exception -> L49
        L3d:
            org.json.JSONObject r2 = r6.monitorInfo     // Catch: java.lang.Exception -> L49
            java.lang.String r1 = "diagnose_reason"
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Exception -> L49
            r2.put(r1, r0)     // Catch: java.lang.Exception -> L49
            return
        L49:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.li.dia1.dia12"
            java.lang.String r2 = "diaatt5"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r0 = "DiagnoseDiagnoseEngine"
            com.bytedance.android.live.core.log.ALogger.e(r0, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.diagnose.DiagnoseEngine.LIZJ(com.bytedance.android.livesdk.diagnose.DiagnoseResult):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(java.util.LinkedList<org.json.JSONObject> r11) {
        /*
            r10 = this;
            long r8 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L39
            X.0aLk r0 = r10.LJI     // Catch: java.lang.Exception -> L39
            if (r0 == 0) goto L11
            long r5 = r0.LIZIZ     // Catch: java.lang.Exception -> L39
            r1 = 0
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 <= 0) goto L11
            goto L13
        L11:
            r5 = 300(0x12c, double:1.48E-321)
        L13:
            r7 = 0
        L14:
            boolean r0 = r11.isEmpty()     // Catch: java.lang.Exception -> L39
            if (r0 != 0) goto L4a
            if (r7 != 0) goto L4a
            java.lang.Object r1 = r11.peek()     // Catch: java.lang.Exception -> L39
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Exception -> L39
            if (r1 == 0) goto L37
            java.lang.String r0 = "addTime"
            long r0 = r1.optLong(r0)     // Catch: java.lang.Exception -> L39
            long r3 = r8 - r0
            r1 = 1000(0x3e8, double:4.94E-321)
            long r1 = r1 * r5
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L37
            r11.poll()     // Catch: java.lang.Exception -> L39
            goto L14
        L37:
            r7 = 1
            goto L14
        L39:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.li.dia1.dia12"
            java.lang.String r0 = "ud"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r0 = "DiagnoseDiagnoseDiagnoseEngine"
            com.bytedance.android.live.core.log.ALogger.e(r0, r4)
        L4a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.diagnose.DiagnoseEngine.LJ(java.util.LinkedList):void");
    }

    public final Map<String, String> LIZ(DiagnoseResult diagnoseResult) throws JSONException {
        StringBuilder sb;
        StringBuilder sb2;
        StringBuilder sb3;
        StringBuilder sb4;
        String str;
        HashMap map = new HashMap();
        try {
            diagnoseResult.monitorInfo.put("diagnose_duration", this.LJI.LIZJ);
            sb = new StringBuilder();
            sb2 = new StringBuilder();
            sb3 = new StringBuilder();
            sb4 = new StringBuilder();
        } catch (Exception e) {
            e = e;
        }
        try {
            if (this.LIZ.size() > 0) {
                Iterator<JSONObject> it = this.LIZ.iterator();
                while (it.hasNext()) {
                    JSONObject next = it.next();
                    if (next.opt("diagnoseDataBasicPerformance") instanceof Map) {
                        Map map2 = (Map) next.opt("diagnoseDataBasicPerformance");
                        if (!map2.isEmpty()) {
                            if (!TextUtils.isEmpty((CharSequence) map2.get("anchor_id"))) {
                                sb.append((String) map2.get("anchor_id"));
                                sb.append("#");
                            }
                            if (!TextUtils.isEmpty((CharSequence) map2.get("room_id"))) {
                                sb2.append((String) map2.get("room_id"));
                                sb2.append("#");
                            }
                            if (!TextUtils.isEmpty((CharSequence) map2.get("room_type"))) {
                                sb3.append((String) map2.get("room_type"));
                                sb3.append("#");
                            }
                            if (!TextUtils.isEmpty((CharSequence) map2.get(Scene.SCENE_SERVICE))) {
                                sb4.append((String) map2.get(Scene.SCENE_SERVICE));
                                sb4.append("#");
                            }
                        }
                    }
                }
            }
            map.put("cb_anchor_id_list", sb.toString());
            map.put("cb_room_id_list", sb2.toString());
            map.put("cb_is_degraded", GeckoXAdapter.INVALID_BUCKET_ID);
            map.put("cb_degraded_list", "");
            map.put("cb_room_type_list", sb3.toString());
            if (C935320aL1.LIZIZ().b) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            map.put("cb_is_anchor", str);
            map.put("cb_scene_list", sb4.toString());
            map.put("cp_battery_state_duration", GeckoXAdapter.INVALID_BUCKET_ID);
            map.put("cp_cpu_total_rate_avg", GeckoXAdapter.INVALID_BUCKET_ID);
            map.put("cp_low_power_mode_duration", GeckoXAdapter.INVALID_BUCKET_ID);
            map.put("cp_pss_total_count", GeckoXAdapter.INVALID_BUCKET_ID);
            map.put("cp_pss_total_avg", GeckoXAdapter.INVALID_BUCKET_ID);
            map.put("cp_gc_count", GeckoXAdapter.INVALID_BUCKET_ID);
            map.put("cp_java_pss_count", GeckoXAdapter.INVALID_BUCKET_ID);
            long j = 0;
            if (this.LIZLLL.size() > 0) {
                Iterator<JSONObject> it2 = this.LIZLLL.iterator();
                loop1: while (true) {
                    boolean z = false;
                    while (it2.hasNext()) {
                        if (it2.next().optBoolean("isPK")) {
                            if (z) {
                                j += 15;
                            }
                            z = true;
                        }
                    }
                }
            }
            map.put("ab_pk_duration", String.valueOf(j));
            map.put("ab_sing_duration", "");
            map.put("ab_guest_count", "");
            map.put("ab_audience_count", "");
            map.put("ab_small_to_big_gift_count", "");
            map.put("ab_video_gift_avg", "");
            map.put("ab_effect_gift_avg", "");
            map.put("ab_comment_num", "");
            map.put("ab_digg_avg", "");
            map.put("ab_sticker_list", "");
            map.put("ab_video_gift_duration", "");
            map.put("ab_effect_gift_duration", "");
            map.put("ab_diagnose_comment", "");
            Iterator<String> itKeys = diagnoseResult.monitorInfo.keys();
            while (itKeys.hasNext()) {
                String next2 = itKeys.next();
                map.put(next2, String.valueOf(diagnoseResult.monitorInfo.get(next2)));
            }
            JSONObject jSONObjectOptJSONObject = diagnoseResult.monitorInfo.optJSONObject("assistant_performance_info");
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() > 0) {
                map.put("assistant_performance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject));
                return map;
            }
        } catch (Exception e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.b.a.li.dia1.dia12", "apass5i", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("DiagnoseDiagnoseEngine", e);
            return map;
        }
        return map;
    }
}
