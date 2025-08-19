package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.playerkit.session.SessionManager;
import com.ss.android.ugc.playerkit.simapicommon.model.SimAudioBitrate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.13OE, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13OE implements InterfaceC20042713Nm {
    @Override // X.InterfaceC20042713Nm
    public final void LIZ(InterfaceC20043313Ns interfaceC20043313Ns) {
    }

    public static Map LIZJ(Map map) {
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            it.next();
        }
        HashMap map2 = new HashMap();
        C01VX.LIZ().getConfig().getCommonConfig().isUseLastNetworkSpeed();
        if (map.containsKey("enable_sr_check")) {
            map2.put("enable_sr_check", map.get("enable_sr_check"));
        }
        if (map.containsKey("internet_speed")) {
            map2.put("internet_speed", map.get("internet_speed"));
        }
        Iterator it2 = map2.entrySet().iterator();
        while (it2.hasNext()) {
            it2.next();
        }
        return map2;
    }

    public static C0IOH LIZLLL(Map map) {
        SimVideoUrlModel simVideoUrlModel;
        List list;
        C13OM c13om = null;
        if (map.isEmpty()) {
            return null;
        }
        if (map.get("sim_video_url_model") instanceof SimVideoUrlModel) {
            simVideoUrlModel = (SimVideoUrlModel) map.get("sim_video_url_model");
        } else {
            simVideoUrlModel = null;
        }
        if (map.get("sim_bitrate_list") instanceof List) {
            list = (List) map.get("sim_bitrate_list");
        } else {
            list = null;
        }
        if (map.get("dash_video_model") instanceof C13OM) {
            c13om = (C13OM) map.get("dash_video_model");
        }
        return C20050513Qm.LIZ(simVideoUrlModel, list, c13om);
    }

    public static C13OH LJ(Map map) throws NumberFormatException {
        try {
            HashMap map2 = (HashMap) map;
            String str = (String) map2.get("mpc_event_info");
            String str2 = (String) map2.get("medialist_portrait");
            double d = Double.parseDouble(String.valueOf(map2.get("vision_quality_weight")));
            double d2 = Double.parseDouble(String.valueOf(map2.get("vision_business_weight")));
            double d3 = Double.parseDouble(String.valueOf(map2.get("vision_smooth_weight")));
            double d4 = Double.parseDouble(String.valueOf(map2.get("light_score")));
            double d5 = Double.parseDouble(String.valueOf(map2.get("quality_score")));
            double d6 = Double.parseDouble(String.valueOf(map2.get("smooth_score")));
            double d7 = Double.parseDouble(String.valueOf(map2.get("vision_max_reward")));
            int i = Integer.parseInt(String.valueOf(map2.get("error_code")));
            int i2 = Integer.parseInt(String.valueOf(map2.get("vision_reason")));
            int i3 = Integer.parseInt(String.valueOf(map2.get("user_choose_quality_mode")));
            int i4 = Integer.parseInt(String.valueOf(map2.get("select_algo_type")));
            int i5 = Integer.parseInt(String.valueOf(map2.get("select_bitrate_type")));
            int i6 = Integer.parseInt(String.valueOf(map2.get("select_net_speed")));
            int i7 = Integer.parseInt(String.valueOf(map2.get("select_highest_bitrate")));
            int i8 = Integer.parseInt(String.valueOf(map2.get("idx_offset_current")));
            int i9 = Integer.parseInt(String.valueOf(map2.get("vision_playlist_len")));
            C13OH c13oh = new C13OH();
            c13oh.LIZ = str;
            c13oh.LIZIZ = str2;
            c13oh.LIZJ = d;
            c13oh.LIZLLL = d2;
            c13oh.LJ = d3;
            c13oh.LJFF = d4;
            c13oh.LJI = d5;
            c13oh.LJII = d6;
            c13oh.LJIIIIZZ = i;
            c13oh.LJIIIZ = i2;
            c13oh.LJIIL = i3;
            c13oh.LJIILJJIL = d7;
            c13oh.LJIIJ = i4;
            c13oh.LJIIJJI = i5;
            c13oh.LJIILIIL = i6;
            c13oh.LJIILL = i7;
            c13oh.LJIILLIIL = i8;
            c13oh.LJIIZILJ = i9;
            return c13oh;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sim2.im.bit.VisionBitrateSelector", "genaratedVisionSelectRecord", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // X.InterfaceC20042713Nm
    public final C13NP LIZIZ(List<? extends C13NO> list, Map<String, Object> map) {
        try {
            C0IOH c0iohLIZLLL = LIZLLL(map);
            if (c0iohLIZLLL == null) {
                return null;
            }
            Map mapLIZJ = LIZJ(map);
            C0IKW.LJIIIZ(c0iohLIZLLL, mapLIZJ, ((Integer) map.get("select_type")).intValue());
            return LJFF(list, map, mapLIZJ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sim2.im.bit.VisionBitrateSelector", "sel", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static C13O1 LJFF(List list, Map map, Map map2) throws NumberFormatException {
        SimAudioBitrate next;
        boolean z;
        List<SimAudioBitrate> audioBitrate;
        HashMap map3 = (HashMap) map2;
        Iterator it = map3.entrySet().iterator();
        while (it.hasNext()) {
            it.next();
        }
        String str = (String) map.get("source_id");
        C13OH c13oh = null;
        try {
            int i = Integer.parseInt(String.valueOf(map3.get("video_bitrate")));
            int i2 = Integer.parseInt(String.valueOf(map3.get("audio_bitrate")));
            C13NP c13np = new C13NP();
            c13np.c = 3;
            Iterator it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                C13NO c13no = (C13NO) it2.next();
                if (c13no.getBitRate() == i) {
                    c13np.a = c13no;
                    break;
                }
            }
            if (i2 != 0 && (map.get("sim_video_url_model") instanceof SimVideoUrlModel) && (audioBitrate = ((SimVideoUrlModel) map.get("sim_video_url_model")).getAudioBitrate()) != null && !audioBitrate.isEmpty()) {
                Iterator<SimAudioBitrate> it3 = audioBitrate.iterator();
                while (it3.hasNext()) {
                    next = it3.next();
                    if (next != null && next.getBitRate() == i2) {
                        break;
                    }
                }
                next = null;
            } else {
                next = null;
            }
            C13O1 c13o1LIZIZ = C13O1.LIZIZ(c13np, next);
            try {
                String str2 = (String) map3.get("sc_bitrate_set");
                String str3 = (String) map3.get("sc_bitrate_filter");
                SessionManager sessionManager = SessionManager.LJJIIZ;
                sessionManager.LJIJJ(str, str2);
                sessionManager.LJJIIJZLJL(str, str3);
                boolean z2 = true;
                if (map3.containsKey("vision_reason")) {
                    int i3 = Integer.parseInt(String.valueOf(map3.get("vision_reason")));
                    if (i3 != 1 && i3 != 5) {
                        C13OH c13ohLJ = LJ(map2);
                        sessionManager.LJJIJIIJI(str, c13ohLJ);
                        C20101313eC.LIZ("VisionBitrateSelector", "VisionSelectRecord sourceId = " + str + " record = " + c13ohLJ);
                    } else {
                        synchronized (sessionManager) {
                            if (!TextUtils.isEmpty(str)) {
                                c13oh = sessionManager.LJIILLIIL.get(str);
                            }
                        }
                        if (c13oh != null) {
                            c13oh.LJIJ = "find cache,use old record";
                        } else {
                            C13OH c13ohLJ2 = LJ(map2);
                            if (c13ohLJ2 != null) {
                                throw new NullPointerException("getClass");
                            }
                            sessionManager.LJJIJIIJI(str, c13ohLJ2);
                        }
                        C20101313eC.LIZ("VisionBitrateSelector", "VisionSelectRecord sourceId = " + str + " record = " + c13oh);
                    }
                }
                String strValueOf = String.valueOf(map3.get("sr_result"));
                if (!TextUtils.isEmpty(strValueOf)) {
                    JSONObject jSONObject = new JSONObject(strValueOf);
                    int iOptInt = jSONObject.optInt("gear_sharpen", 30);
                    int iOptInt2 = jSONObject.optInt("gear_sr", 30);
                    int iOptInt3 = jSONObject.optInt("general_sharpen", 100);
                    int iOptInt4 = jSONObject.optInt("general_sr", 100);
                    int iOptInt5 = jSONObject.optInt("srScale", -1);
                    int iOptInt6 = jSONObject.optInt("srSharpeness", -1);
                    int iOptInt7 = jSONObject.optInt("type", -1);
                    if (iOptInt7 == 1 && iOptInt2 == 100) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c13o1LIZIZ.g = z;
                    if (iOptInt7 != 2 || iOptInt != 100) {
                        z2 = false;
                    }
                    c13o1LIZIZ.j = z2;
                    if (iOptInt4 != 100) {
                        iOptInt2 = iOptInt4;
                    }
                    c13o1LIZIZ.i = iOptInt2;
                    if (iOptInt3 != 100) {
                        iOptInt = iOptInt3;
                    }
                    c13o1LIZIZ.f4087m = iOptInt;
                    c13o1LIZIZ.o = iOptInt5;
                    c13o1LIZIZ.h = iOptInt6;
                    return c13o1LIZIZ;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sim2.im.bit.VisionBitrateSelector", "paselres", "java/lang/Exception", ProfileManager.VERSION);
            }
            return c13o1LIZIZ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sim2.im.bit.VisionBitrateSelector", "paselres", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
