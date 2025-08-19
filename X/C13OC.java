package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.session.SessionManager;
import com.ss.android.ugc.playerkit.simapicommon.model.SimAudioBitrate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.13OC, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13OC {
    public final List<String> LIZ = new ArrayList();

    public static C0IOH LIZIZ(Map map) {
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

    /* JADX WARN: Removed duplicated region for block: B:50:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0208  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.Object> LIZ(java.util.Map<java.lang.String, java.lang.Object> r12) {
        /*
            Method dump skipped, instructions count: 651
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C13OC.LIZ(java.util.Map):java.util.Map");
    }

    public static C13O1 LIZJ(List list, Map map, Map map2) {
        float f;
        int i;
        SimAudioBitrate next;
        boolean z;
        List<SimAudioBitrate> audioBitrate;
        String[] strArrSplit;
        float fFloatValue;
        HashMap map3 = (HashMap) map2;
        Iterator it = map3.entrySet().iterator();
        while (it.hasNext()) {
            it.next();
        }
        StringBuilder sb = new StringBuilder("[ doSelectBitrateNative ");
        StringBuilder sb2 = new StringBuilder();
        String str = (String) map.get("source_id");
        try {
            int i2 = Integer.parseInt(String.valueOf(map3.get("video_bitrate")));
            int i3 = Integer.parseInt(String.valueOf(map3.get("audio_bitrate")));
            int i4 = Integer.parseInt(String.valueOf(map3.get("video_bitrate_before")));
            int i5 = Integer.parseInt(String.valueOf(map3.get("video_bitrate_before_downgrade")));
            String strValueOf = String.valueOf(map3.get("speed"));
            if (!TextUtils.isEmpty(strValueOf)) {
                f = Float.parseFloat(strValueOf);
            } else {
                f = -1.0f;
            }
            PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
            if (playerSettingCenter.getNativeProcessCompare() && (!map3.containsKey("temp_list_cache_enable") || !map3.containsKey("temp_find_curve_enable"))) {
                map3.containsKey("temp_find_curve_enable");
                if (playerSettingCenter.getNativeSelectUseListCache() && !map3.containsKey("temp_list_cache_enable")) {
                    double dDoubleValue = Double.valueOf(String.valueOf(map3.get("bandwidth_factor"))).doubleValue();
                    double dDoubleValue2 = Double.valueOf(String.valueOf(map3.get("bandwidth_factor_before"))).doubleValue();
                    SessionManager sessionManager = SessionManager.LJJIIZ;
                    synchronized (sessionManager) {
                        if (!TextUtils.isEmpty(str)) {
                            fFloatValue = sessionManager.LJIIJ.get(str).floatValue();
                        } else {
                            fFloatValue = -1.0f;
                        }
                    }
                    if (Math.abs(dDoubleValue - fFloatValue) < playerSettingCenter.getNativeFactorComparePrecision()) {
                        i = 1;
                    } else {
                        sb2.append("[factor_");
                        sb2.append(dDoubleValue2);
                        sb2.append("_");
                        sb2.append(dDoubleValue);
                        sb2.append("_");
                        sb2.append(fFloatValue);
                        sb2.append("]");
                        i = 0;
                    }
                    double dDoubleValue3 = Double.valueOf(String.valueOf(map3.get("internet_speed"))).doubleValue();
                    int iIntValue = Integer.valueOf(String.valueOf(map3.get("origin_speed"))).intValue();
                    if (Math.abs(dDoubleValue3 - f) < playerSettingCenter.getNativeSpeedComparePrecision()) {
                        i |= 2;
                    } else {
                        sb2.append("[speed_");
                        sb2.append(iIntValue);
                        sb2.append("_");
                        sb2.append(f);
                        sb2.append("_");
                        sb2.append(dDoubleValue3);
                        sb2.append("]");
                    }
                } else {
                    i = 0;
                }
                if (playerSettingCenter.getNativeSelectUseFindCurve() && !map3.containsKey("temp_find_curve_enable")) {
                    String strValueOf2 = String.valueOf(map3.get("bitrate_curve"));
                    if (!TextUtils.isEmpty(strValueOf2) && (strArrSplit = strValueOf2.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) != null && strArrSplit.length >= 8) {
                        C13OK c13ok = new C13OK();
                        c13ok.LJI(Double.valueOf(strArrSplit[3]).doubleValue());
                        c13ok.LJIIIZ(Double.valueOf(strArrSplit[4]).doubleValue());
                        c13ok.LJIIJ(Double.valueOf(strArrSplit[5]).doubleValue());
                        c13ok.LJII(Double.valueOf(strArrSplit[6]).doubleValue());
                        c13ok.LJIIIIZZ(Double.valueOf(strArrSplit[7]).doubleValue());
                        if (map.get("bitrate_curve") instanceof InterfaceC20043313Ns) {
                            InterfaceC20043313Ns interfaceC20043313Ns = (InterfaceC20043313Ns) map.get("bitrate_curve");
                            if (c13ok.equals(interfaceC20043313Ns)) {
                                i |= 4;
                            } else {
                                sb2.append("[curve_");
                                sb2.append(c13ok);
                                sb2.append("_");
                                sb2.append(interfaceC20043313Ns);
                                sb2.append("]");
                            }
                        }
                    }
                }
            } else {
                i = -1;
            }
            C13NP c13np = new C13NP();
            c13np.c = 3;
            Iterator it2 = list.iterator();
            C13NO c13no = null;
            C13NO c13no2 = null;
            C13NO c13no3 = null;
            while (it2.hasNext()) {
                C13NO c13no4 = (C13NO) it2.next();
                if (c13no4.getBitRate() == i2) {
                    c13np.a = c13no4;
                    c13no = c13no4;
                }
                if (c13no4.getBitRate() == i4) {
                    c13no2 = c13no4;
                }
                if (c13no4.getBitRate() == i5) {
                    c13no3 = c13no4;
                }
                if (c13no != null && c13no2 != null && c13no3 != null) {
                    break;
                }
            }
            if (c13no3 instanceof SimBitRate) {
                SessionManager.LJJIIZ.LJJII(str, (SimBitRate) c13no3);
            }
            StringBuilder sb3 = c13np.e;
            if (sb3 != null) {
                sb3.append(map3.get("select_reason"));
                c13np.e.append(map3.get("extra_info"));
            }
            if (c13no != null) {
                String strValueOf3 = "none";
                double dDoubleValue4 = 0.0d;
                try {
                    dDoubleValue4 = Double.valueOf(String.valueOf(map3.get("video_calc_bitrate"))).doubleValue();
                    strValueOf3 = String.valueOf(map3.get("curve_name"));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sim2.im.bit.nat4", "paselres", "java/lang/Throwable", ProfileManager.VERSION);
                }
                c13np.d = dDoubleValue4;
                if (!TextUtils.isEmpty(strValueOf3)) {
                    SessionManager.LJJIIZ.LJJIII(str, strValueOf3);
                    c13np.f = strValueOf3;
                }
            }
            if (i3 != 0 && (map.get("sim_video_url_model") instanceof SimVideoUrlModel) && (audioBitrate = ((SimVideoUrlModel) map.get("sim_video_url_model")).getAudioBitrate()) != null && !audioBitrate.isEmpty()) {
                Iterator<SimAudioBitrate> it3 = audioBitrate.iterator();
                while (it3.hasNext()) {
                    next = it3.next();
                    if (next != null && next.getBitRate() == i3) {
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
                SessionManager sessionManager2 = SessionManager.LJJIIZ;
                sessionManager2.LJIJJ(str, str2);
                sessionManager2.LJJIIJZLJL(str, str3);
                String strValueOf4 = String.valueOf(map3.get("sr_result"));
                if (!TextUtils.isEmpty(strValueOf4)) {
                    JSONObject jSONObject = new JSONObject(strValueOf4);
                    int iOptInt = jSONObject.optInt("gear_sharpen", 30);
                    int iOptInt2 = jSONObject.optInt("gear_sr", 30);
                    int iOptInt3 = jSONObject.optInt("general_sharpen", 100);
                    int iOptInt4 = jSONObject.optInt("general_sr", 100);
                    int iOptInt5 = jSONObject.optInt("srScale", -1);
                    int iOptInt6 = jSONObject.optInt("srSharpeness", -1);
                    int iOptInt7 = jSONObject.optInt("type", -1);
                    boolean z2 = true;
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
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sim2.im.bit.nat4", "paselres", "java/lang/Exception", ProfileManager.VERSION);
            }
            c13o1LIZIZ.f4088t = (int) f;
            c13o1LIZIZ.w = c13no2;
            StringBuilder sb4 = c13np.e;
            if (sb4 != null) {
                sb.append((CharSequence) sb4);
            }
            sb.append("]");
            c13o1LIZIZ.q = sb.toString();
            c13o1LIZIZ.r = i;
            c13o1LIZIZ.s = sb2.toString();
            return c13o1LIZIZ;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sim2.im.bit.nat4", "paselres", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
