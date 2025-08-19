package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.simreporterdt.merge.SimMergeAntiLostManager;
import com.ss.android.ugc.aweme.simreporterdt.service.ISimAntiLostService;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.session.SessionManager;
import com.ss.android.ugc.playerkit.simapicommon.reporter.IEvent;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13a1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20075413a1 {
    public static volatile C20075413a1 LIZ;
    public static volatile SimMergeAntiLostManager LIZIZ;
    public static boolean LIZJ;

    public C20075413a1() {
        LIZIZ = new SimMergeAntiLostManager();
        C20059413Tx.LIZ.registerActivityLifecycleCallbacks(new C20080013al(this));
    }

    public static C20075413a1 LIZIZ() {
        if (LIZ == null) {
            synchronized (C20075413a1.class) {
                if (LIZ == null) {
                    LIZ = new C20075413a1();
                }
            }
        }
        return LIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIIZZ() {
        /*
            com.ss.android.ugc.aweme.simreporterdt.merge.SimMergeAntiLostManager r2 = X.C20075413a1.LIZIZ
            java.util.concurrent.ConcurrentLinkedDeque<java.lang.String> r0 = r2.LJFF
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L35
            com.ss.android.ugc.playerkit.exp.PlayerSettingCenter r0 = com.ss.android.ugc.playerkit.exp.PlayerSettingCenter.INSTANCE
            int r0 = r0.getMinReportPlaySession()
            if (r0 <= 0) goto L33
            r1 = 0
        L13:
            java.util.concurrent.ConcurrentLinkedDeque<java.lang.String> r0 = r2.LJFF
            int r0 = r0.size()
            if (r0 < r1) goto L35
            java.util.concurrent.ConcurrentLinkedDeque<java.lang.String> r0 = r2.LJFF
            java.lang.Object r1 = r0.removeFirst()
            java.lang.String r1 = (java.lang.String) r1
            com.ss.android.ugc.aweme.simreporterdt.service.ISimAntiLostService r0 = r2.LIZJ(r1)
            if (r0 == 0) goto L2c
            r0.free()
        L2c:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 == 0) goto L37
            return
        L33:
            r1 = 4
            goto L13
        L35:
            r1 = 0
            goto L2c
        L37:
            com.ss.android.ugc.aweme.simreporterdt.merge.SimMergeAntiLostManager r0 = X.C20075413a1.LIZIZ
            org.json.JSONObject r2 = r0.LIZ(r1)
            com.ss.android.ugc.aweme.simreporterdt.merge.SimMergeAntiLostManager r0 = X.C20075413a1.LIZIZ
            org.json.JSONObject r0 = r0.LIZIZ(r1)
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            LIZ(r1, r2, r0)
            int r0 = r1.length()
            if (r0 != 0) goto L52
            return
        L52:
            LJI(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20075413a1.LJIIIIZZ():void");
    }

    public static void LJIIIZ() {
        String strRemoveFirst;
        SimMergeAntiLostManager simMergeAntiLostManager = LIZIZ;
        if (simMergeAntiLostManager.LJ.isEmpty()) {
            strRemoveFirst = null;
        } else {
            strRemoveFirst = simMergeAntiLostManager.LJ.removeFirst();
            ISimAntiLostService iSimAntiLostServiceLIZJ = simMergeAntiLostManager.LIZJ(strRemoveFirst);
            if (iSimAntiLostServiceLIZJ != null) {
                iSimAntiLostServiceLIZJ.free();
            }
        }
        if (TextUtils.isEmpty(strRemoveFirst)) {
            return;
        }
        JSONObject jSONObjectLIZ = LIZIZ.LIZ(strRemoveFirst);
        JSONObject jSONObjectLIZIZ = LIZIZ.LIZIZ(strRemoveFirst);
        JSONObject jSONObject = new JSONObject();
        LIZ(jSONObject, jSONObjectLIZ, jSONObjectLIZIZ);
        if (jSONObject.length() == 0) {
            return;
        }
        LJI(jSONObject);
    }

    public static void LJII() {
        SimMergeAntiLostManager simMergeAntiLostManager = LIZIZ;
        simMergeAntiLostManager.getClass();
        LinkedList linkedList = new LinkedList();
        int size = simMergeAntiLostManager.LIZLLL.size();
        if (size > 0) {
            Iterator<String> it = simMergeAntiLostManager.LIZLLL.iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (!linkedList.contains(next)) {
                    linkedList.addLast(next);
                }
                simMergeAntiLostManager.LIZLLL.remove(next);
                size--;
                if (size <= 0) {
                    break;
                }
            }
        }
        int size2 = simMergeAntiLostManager.LJFF.size();
        if (size2 > 0) {
            Iterator<String> it2 = simMergeAntiLostManager.LJFF.iterator();
            while (it2.hasNext()) {
                String next2 = it2.next();
                if (!linkedList.contains(next2)) {
                    linkedList.addLast(next2);
                }
                simMergeAntiLostManager.LJFF.remove(next2);
                size2--;
                if (size2 <= 0) {
                    break;
                }
            }
        }
        Iterator it3 = linkedList.iterator();
        while (it3.hasNext()) {
            String str = (String) it3.next();
            JSONObject jSONObjectLIZ = LIZIZ.LIZ(str);
            JSONObject jSONObjectLIZIZ = LIZIZ.LIZIZ(str);
            JSONObject jSONObject = new JSONObject();
            LIZ(jSONObject, jSONObjectLIZ, jSONObjectLIZIZ);
            if (jSONObject.length() == 0) {
                return;
            } else {
                LJI(jSONObject);
            }
        }
    }

    public static void LJI(JSONObject jSONObject) {
        IEvent iEventLIZJ = C20059413Tx.LIZJ();
        if (iEventLIZJ != null && jSONObject != null && jSONObject.length() > 2) {
            iEventLIZJ.onEvent("play_session_events", jSONObject);
        }
    }

    public static void LJ(JSONObject jSONObject) throws JSONException {
        try {
            jSONObject.put("has_playsessionevents", 1);
            jSONObject.put("has_oneplay", 0);
            if (PlayerSettingCenter.INSTANCE.getAddReportRepeatSessionEventFlag()) {
                jSONObject.put("repeat_session_event", 1);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sim3.me.sim9", "oplseseve1rdir3", "org/json/JSONException", ProfileManager.VERSION);
        }
        LJFF(jSONObject);
        LJI(jSONObject);
    }

    public static void LJFF(JSONObject jSONObject) throws JSONException {
        jSONObject.remove("play_url");
        if (PlayerSettingCenter.INSTANCE.getEnableOnePlayPlaySessionEventsReportOptimize()) {
            jSONObject.remove("cdn_records");
            jSONObject.remove("video_meta");
            jSONObject.remove("req_phase_t");
        }
        Object objRemove = jSONObject.remove("engine_state");
        Object objRemove2 = jSONObject.remove("play_type");
        Object objRemove3 = jSONObject.remove("audio_bitrate");
        if (objRemove != null) {
            try {
                jSONObject.put("engine_state_quality", objRemove);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sim3.me.sim9", "prplseseve1", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        if (objRemove2 != null) {
            jSONObject.put("player_media_type", objRemove2);
        }
        if (objRemove3 != null) {
            jSONObject.put("audio_bitrate_server", objRemove3);
        }
    }

    public static void LIZJ(String str, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectLIZ;
        Set<String> setKeySet;
        if (jSONObject != null) {
            try {
                jSONObject.put("has_oneplay", 1);
                jSONObject.put("has_playsessionevents", 0);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sim3.me.sim9", "oengoneplr", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (!LIZJ) {
            if (PlayerSettingCenter.INSTANCE.getMinReportPlaySession() <= 0) {
                SimMergeAntiLostManager simMergeAntiLostManager = LIZIZ;
                simMergeAntiLostManager.getClass();
                String path = C1785190wRm.LIZJ(C20059413Tx.LIZ).getPath();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(path);
                sb.append("/video_one_play_merge/tracking/");
                String strRelease = StringBuilderCache.release(sb);
                File file = new File(strRelease);
                if (!file.exists() && !file.mkdirs()) {
                    strRelease = null;
                }
                if (!TextUtils.isEmpty(strRelease)) {
                    int i = 0;
                    do {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(strRelease);
                        sb2.append("event_data_");
                        sb2.append(i);
                        C1289880jYt c1289880jYt = new C1289880jYt(StringBuilderCache.release(sb2), PlayerSettingCenter.INSTANCE.getOnePlayMergeFileMapBufferSize() * 1024);
                        HashMap<String, HashMap<String, JSONObject>> mapLIZJ = c1289880jYt.LIZJ();
                        if (mapLIZJ == null) {
                            setKeySet = new HashSet<>();
                        } else {
                            setKeySet = mapLIZJ.keySet();
                            if (!mapLIZJ.isEmpty()) {
                                for (Map.Entry<String, HashMap<String, JSONObject>> entry : mapLIZJ.entrySet()) {
                                    String key = entry.getKey();
                                    HashMap<String, JSONObject> value = entry.getValue();
                                    if (!TextUtils.isEmpty(key) && value != null && !value.isEmpty()) {
                                        for (Map.Entry<String, JSONObject> entry2 : value.entrySet()) {
                                            String key2 = entry2.getKey();
                                            JSONObject value2 = entry2.getValue();
                                            if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(key2) && value2 != null && value2.length() != 0) {
                                                if (key2.equals(SimMergeAntiLostManager.EventName.PlaySessionEvents.name())) {
                                                    simMergeAntiLostManager.LIZIZ.put(key, value2);
                                                    simMergeAntiLostManager.LIZLLL.add(key);
                                                } else if (key2.equals(SimMergeAntiLostManager.EventName.OnePlay.name())) {
                                                    simMergeAntiLostManager.LIZJ.put(key, value2);
                                                    simMergeAntiLostManager.LIZLLL.add(key);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        simMergeAntiLostManager.LJI.addLast(c1289880jYt);
                        simMergeAntiLostManager.LJ.addAll(setKeySet);
                        for (String str2 : setKeySet) {
                            if (!TextUtils.isEmpty(str2) && i >= 0) {
                                simMergeAntiLostManager.LJII.put(str2, Integer.valueOf(i));
                            }
                        }
                        i++;
                    } while (i < 4);
                }
            }
            LIZJ = true;
        }
        if (TextUtils.isEmpty(str)) {
            if (jSONObject != null && jSONObject.length() > 0) {
                LJI(jSONObject);
                return;
            }
            return;
        }
        LJIIIZ();
        LJIIIIZZ();
        SimMergeAntiLostManager simMergeAntiLostManager2 = LIZIZ;
        simMergeAntiLostManager2.getClass();
        if (!TextUtils.isEmpty(str) && simMergeAntiLostManager2.LIZIZ.containsKey(str)) {
            LIZIZ.LIZLLL(str);
            JSONObject jSONObject2 = new JSONObject();
            LIZ(jSONObject2, jSONObject, LIZIZ.LIZIZ(str));
            LJI(jSONObject2);
            return;
        }
        if (jSONObject != null && jSONObject.length() > 0) {
            long jOptLong = jSONObject.optLong("ps_t");
            long jOptLong2 = jSONObject.optLong("pt_new");
            if (jOptLong > 0 && jOptLong2 <= 0) {
                LJI(jSONObject);
                return;
            }
        }
        PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
        if (playerSettingCenter.getReportLastOneplay()) {
            SimMergeAntiLostManager simMergeAntiLostManager3 = LIZIZ;
            simMergeAntiLostManager3.getClass();
            if (!TextUtils.isEmpty(str) && simMergeAntiLostManager3.LIZJ.containsKey(str) && (jSONObjectLIZ = LIZIZ.LIZ(str)) != null) {
                LJI(jSONObjectLIZ);
            }
        }
        if (!playerSettingCenter.getEnableEventsConverge()) {
            LJI(jSONObject);
            return;
        }
        SimMergeAntiLostManager simMergeAntiLostManager4 = LIZIZ;
        simMergeAntiLostManager4.getClass();
        if (!TextUtils.isEmpty(str) && jSONObject != null && jSONObject.length() != 0) {
            simMergeAntiLostManager4.LIZJ.put(str, jSONObject);
            simMergeAntiLostManager4.LIZLLL.add(str);
            simMergeAntiLostManager4.LJ();
        }
    }

    public static void LIZ(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
        int i;
        if (jSONObject3 != null) {
            try {
                if (jSONObject3.length() > 0) {
                    Iterator<String> itKeys = jSONObject3.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject.put(next, jSONObject3.get(next));
                    }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sim3.me.sim9", "gfin3mer1eve1", "org/json/JSONException", ProfileManager.VERSION);
                return;
            }
        }
        if (jSONObject2 != null && jSONObject2.length() > 0) {
            Iterator<String> itKeys2 = jSONObject2.keys();
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                jSONObject.put(next2, jSONObject2.get(next2));
            }
        }
        int i2 = 1;
        if (jSONObject2 != null && jSONObject2.length() > 0) {
            i = 1;
        } else {
            i = 0;
        }
        jSONObject.put("has_oneplay", i);
        if (jSONObject3 == null || jSONObject3.length() <= 0) {
            i2 = 0;
        }
        jSONObject.put("has_playsessionevents", i2);
    }

    public static void LIZLLL(String str, JSONObject jSONObject, boolean z) {
        boolean zBooleanValue;
        JSONObject jSONObjectLIZIZ;
        boolean z2;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        boolean z3;
        try {
            jSONObject.put("has_playsessionevents", 1);
            jSONObject.put("has_oneplay", 0);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sim3.me.sim9", "oplseseve1r", "org/json/JSONException", ProfileManager.VERSION);
        }
        if (TextUtils.isEmpty(str)) {
            if (PlayerSettingCenter.INSTANCE.getNeedSendPlaySessionEventsWhenSessionEmpty()) {
                LJFF(jSONObject);
                LJI(jSONObject);
                return;
            }
            return;
        }
        LJIIIZ();
        LJIIIIZZ();
        if (PlayerSettingCenter.INSTANCE.getEnableMergeSamePlaySessionEvents()) {
            SimMergeAntiLostManager simMergeAntiLostManager = LIZIZ;
            simMergeAntiLostManager.getClass();
            if (!TextUtils.isEmpty(str) && simMergeAntiLostManager.LIZIZ.containsKey(str) && (jSONObjectLIZIZ = LIZIZ.LIZIZ(str)) != null) {
                try {
                    Iterator<String> itKeys = jSONObjectLIZIZ.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        Object obj = jSONObjectLIZIZ.get(next);
                        if (jSONObject.has(next)) {
                            if (next != null) {
                                if (!next.equals("video_play_end") && !next.equals("video_request") && !next.equals("video_play_quality") && !next.equals("video_request_response")) {
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                boolValueOf = Boolean.valueOf(z2);
                            } else {
                                boolValueOf = Boolean.FALSE;
                            }
                            if (boolValueOf.booleanValue()) {
                                Object obj2 = jSONObject.get(next);
                                if ((obj2 instanceof Integer) && (obj instanceof Integer)) {
                                    if (((Integer) obj2).intValue() != 1 && ((Integer) obj).intValue() != 1) {
                                        z3 = false;
                                    } else {
                                        z3 = true;
                                    }
                                    boolValueOf2 = Boolean.valueOf(z3);
                                } else {
                                    boolValueOf2 = Boolean.FALSE;
                                }
                                if (boolValueOf2.booleanValue()) {
                                    jSONObject.put(next, 1);
                                }
                            }
                        }
                        jSONObject.put(next, obj);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sim3.me.sim9", "mersamplseseve1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        LJFF(jSONObject);
        SessionManager sessionManager = SessionManager.LJJIIZ;
        synchronized (sessionManager) {
            if (!TextUtils.isEmpty(str)) {
                Boolean bool = sessionManager.LJJI.get(str);
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                if (zBooleanValue) {
                    SimMergeAntiLostManager simMergeAntiLostManager2 = LIZIZ;
                    simMergeAntiLostManager2.getClass();
                    if (!TextUtils.isEmpty(str) && simMergeAntiLostManager2.LIZJ.containsKey(str)) {
                        LIZIZ.LIZLLL(str);
                        JSONObject jSONObject2 = new JSONObject();
                        LIZ(jSONObject2, LIZIZ.LIZ(str), jSONObject);
                        LJI(jSONObject2);
                        return;
                    }
                    if (z && jSONObject.length() > 0) {
                        LJI(jSONObject);
                        return;
                    }
                    SimMergeAntiLostManager simMergeAntiLostManager3 = LIZIZ;
                    simMergeAntiLostManager3.getClass();
                    if (!TextUtils.isEmpty(str) && simMergeAntiLostManager3.LIZIZ.containsKey(str)) {
                        LJI(jSONObject);
                        return;
                    }
                    SimMergeAntiLostManager simMergeAntiLostManager4 = LIZIZ;
                    simMergeAntiLostManager4.getClass();
                    if (!TextUtils.isEmpty(str) && jSONObject.length() != 0) {
                        simMergeAntiLostManager4.LIZIZ.put(str, jSONObject);
                        simMergeAntiLostManager4.LIZLLL.add(str);
                        simMergeAntiLostManager4.LJ();
                        return;
                    }
                    return;
                }
            }
        }
        LJI(jSONObject);
    }
}
