package X;

import O.O;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.videoarch.live.LiveIOWrapper;
import com.ss.videoarch.liveplayer.log.MyLog;
import com.ss.videoarch.strategy.LiveStrategyManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Gti, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C434270Gti {
    public final Context LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public int LJIILJJIL;
    public int LJIILL;
    public int LJIILLIIL;
    public int LJIIZILJ;
    public int LJIJJLI;
    public JSONObject LJJI;
    public int LIZ = -1;
    public int LIZIZ = -1;
    public int LJIIL = 1048576;
    public int LJIILIIL = -1;
    public int LJIJ = 1000;
    public int LJIJI = 4;
    public int LJIJJ = -1;
    public int LJIL = 0;
    public String LJJ = "";

    public final void LJIIIZ(int i) {
        this.LJIILJJIL = i;
    }

    public C434270Gti(Context context) {
        this.LIZJ = context;
    }

    public final JSONObject LIZJ(JSONObject jSONObject) throws JSONException {
        try {
            int i = 1;
            if (this.LJIJJLI == 1) {
                if (this.LJIIIIZZ != 1 || this.LJIILJJIL != 1) {
                    i = 0;
                }
                jSONObject.put("http_keep_origin_host", i);
                return jSONObject;
            }
            jSONObject.put("http_keep_origin_host", this.LJIIIIZZ);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.liveio.LiveIO", "getKeepOriginHostConfig", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public final JSONObject LJI(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = this.LJJI;
        if (jSONObject2 != null && jSONObject2.has("httpx")) {
            try {
                JSONObject jSONObjectOptJSONObject = this.LJJI.optJSONObject("httpx");
                if (jSONObjectOptJSONObject != null) {
                    if (this.LJIILJJIL == 1 && C435360GvT.LIZJ(this.LIZJ) != 1) {
                        return jSONObject;
                    }
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        Object objOptString = jSONObjectOptJSONObject.get(next);
                        if (objOptString instanceof JSONObject) {
                            objOptString = jSONObjectOptJSONObject.optString(next);
                        }
                        jSONObject.put(next, objOptString);
                    }
                    String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.LIZJ).getAbsolutePath();
                    new StringBuilder();
                    jSONObject.put("HttpScfgPath", O.C(absolutePath, "/pullstreamso.scfg"));
                    return jSONObject;
                }
                return jSONObject;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.liveio.LiveIO", "mergeQuicConfig", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return jSONObject;
    }

    public final JSONObject LJIIIIZZ(JSONObject jSONObject) throws JSONException {
        try {
            jSONObject.put("ipv4_race_node_size", this.LIZ).put("ipv6_race_node_size", this.LIZIZ).put("ipv6_exp_version", this.LJIJJ).put("node_race_enable", this.LJIILLIIL).put("node_race_disable_reason", this.LJIL).put("node_race_first", this.LJIIZILJ).put("node_reace_degrade_delay", this.LJIJ);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.liveio.LiveIO", "serialLiveIOLog", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public final void LJII(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        this.LJJI = jSONObject;
        if (jSONObject.has("LiveIOConfig") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("LiveIOConfig")) != null) {
            this.LIZLLL = ((Integer) C434290Gtk.LIZLLL("EnableLiveIO", Integer.valueOf(this.LIZLLL), jSONObjectOptJSONObject)).intValue();
            int iIntValue = ((Integer) C434290Gtk.LIZLLL("EnableP2P", Integer.valueOf(this.LJ), jSONObjectOptJSONObject)).intValue();
            this.LJ = iIntValue;
            this.LJFF = ((Integer) C434290Gtk.LIZLLL("EnableP2PQuic", Integer.valueOf(iIntValue), jSONObjectOptJSONObject)).intValue();
            this.LJIILL = ((Integer) C434290Gtk.LIZLLL("EnableP2pUp", Integer.valueOf(this.LJIILL), jSONObjectOptJSONObject)).intValue();
            this.LJI = ((Integer) C434290Gtk.LIZLLL("EnableHttpPrepare", Integer.valueOf(this.LJI), jSONObjectOptJSONObject)).intValue();
            this.LJII = ((Integer) C434290Gtk.LIZLLL("EnableHttpReadBlock", Integer.valueOf(this.LJII), jSONObjectOptJSONObject)).intValue();
            this.LJIIIZ = ((Integer) C434290Gtk.LIZLLL("EnableHttpKeepOriginAgent", Integer.valueOf(this.LJIIIZ), jSONObjectOptJSONObject)).intValue();
            this.LJIIJ = ((Integer) C434290Gtk.LIZLLL("EnableHttpKeepRedirectIP", Integer.valueOf(this.LJIIJ), jSONObjectOptJSONObject)).intValue();
            this.LJIIJJI = ((Integer) C434290Gtk.LIZLLL("EnableLiveIOTimeoutInternal", Integer.valueOf(this.LJIIJJI), jSONObjectOptJSONObject)).intValue();
            this.LJIILIIL = ((Integer) C434290Gtk.LIZLLL("HttpReadBlockDelay", Integer.valueOf(this.LJIILIIL), jSONObjectOptJSONObject)).intValue();
            this.LJIIL = ((Integer) C434290Gtk.LIZLLL("LiveIOReadBuffer", Integer.valueOf(this.LJIIL), jSONObjectOptJSONObject)).intValue();
            this.LJIILLIIL = ((Integer) C434290Gtk.LIZLLL("EnableLiveIORace", Integer.valueOf(this.LJIILLIIL), jSONObjectOptJSONObject)).intValue();
            this.LJIIZILJ = ((Integer) C434290Gtk.LIZLLL("EnableLiveIORaceIPV6First", Integer.valueOf(this.LJIIZILJ), jSONObjectOptJSONObject)).intValue();
            this.LJIJI = ((Integer) C434290Gtk.LIZLLL("RaceMaxNodeSize", Integer.valueOf(this.LJIJI), jSONObjectOptJSONObject)).intValue();
            this.LJIJ = ((Integer) C434290Gtk.LIZLLL("Ipv6DegradeDelay", Integer.valueOf(this.LJIJ), jSONObjectOptJSONObject)).intValue();
            this.LJIJJ = ((Integer) C434290Gtk.LIZLLL("Ipv6Expversion", Integer.valueOf(this.LJIJJ), jSONObjectOptJSONObject)).intValue();
            this.LJIJJLI = ((Integer) C434290Gtk.LIZLLL("KeepOriginHostOnlyInFreeFlow", Integer.valueOf(this.LJIJJLI), jSONObjectOptJSONObject)).intValue();
            this.LJIIIIZZ = ((Integer) C434290Gtk.LIZLLL("EnableHttpKeepOriginHost", Integer.valueOf(this.LJIIIIZZ), jSONObjectOptJSONObject)).intValue();
        }
    }

    public static List LIZIZ(int i, String str) {
        ArrayList arrayList = new ArrayList();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("protocolType", i);
            jSONObject.put("host", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.liveio.LiveIO", "getIPList", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return (List) LiveStrategyManager.inst().getConfigAndStrategyByKeyInt(0, 24, arrayList, jSONObject);
    }

    public final JSONObject LIZ(String str, JSONObject jSONObject) {
        try {
            if (this.LJIILLIIL == 1 && this.LJIL == 0) {
                JSONArray jSONArrayLJFF = LJFF(0, str);
                if (jSONArrayLJFF.length() != 0) {
                    jSONObject.put("trans_enable_race", this.LJIILLIIL);
                    jSONObject.put("trans_ipv6_list", jSONArrayLJFF.toString());
                    jSONObject.put("trans_ipv4_list", LJFF(1, str).toString());
                    jSONObject.put("trans_ipv6_race_first", this.LJIIZILJ);
                    jSONObject.put("trans_race_max_node", this.LJIJI);
                    jSONObject.put("trans_ipv6_degrad_delay", this.LJIJ);
                    jSONObject.put("trans_ipv6_degrade_delay", this.LJIJ);
                } else {
                    jSONObject.put("trans_enable_race", 0);
                    this.LJIL = 2;
                }
            }
            jSONObject.put("is_enable_p2p_quic", this.LJFF);
            LJI(jSONObject);
            LIZJ(jSONObject);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.liveio.LiveIO", "gcon", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public final JSONArray LJFF(int i, String str) {
        ArrayList arrayList = new ArrayList(LIZIZ(i, str));
        JSONArray jSONArray = new JSONArray();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            jSONArray.put(arrayList.get(i2));
        }
        if (1 == i) {
            this.LIZ = jSONArray.length();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ipv4 node size: ");
            sb.append(this.LIZ);
            MyLog.i("LiveIO", StringBuilderCache.release(sb));
        } else if (i == 0) {
            int length = jSONArray.length();
            this.LIZIZ = length;
            String str2 = this.LJJ;
            if (str2 != null && length == 0 && str2.startsWith("[")) {
                jSONArray.put(this.LJJ);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ipv6 node size: ");
            sb2.append(this.LIZIZ);
            MyLog.i("LiveIO", StringBuilderCache.release(sb2));
            return jSONArray;
        }
        return jSONArray;
    }

    public static C434250Gtg LJ(C434250Gtg c434250Gtg, String str) {
        if (c434250Gtg == null) {
            return null;
        }
        c434250Gtg.LLJILJIL = (int) LiveIOWrapper.LIZIZ().LIZLLL(str, 1141);
        c434250Gtg.LLJJIJI = (int) LiveIOWrapper.LIZIZ().LIZLLL(str, 1105);
        c434250Gtg.LLJJLIIIJLLLLLLLZ = (int) LiveIOWrapper.LIZIZ().LIZLLL(str, 1139);
        c434250Gtg.LLJJI = (int) LiveIOWrapper.LIZIZ().LIZLLL(str, 1107);
        c434250Gtg.LLJJIII = (int) LiveIOWrapper.LIZIZ().LIZLLL(str, 1106);
        c434250Gtg.LLJ = (int) LiveIOWrapper.LIZIZ().LIZLLL(str, 1111);
        c434250Gtg.LLJLLIL = (int) LiveIOWrapper.LIZIZ().LIZLLL(str, 1116);
        c434250Gtg.LLJLLL = (int) LiveIOWrapper.LIZIZ().LIZLLL(str, 1117);
        c434250Gtg.LLJZ = (int) LiveIOWrapper.LIZIZ().LIZLLL(str, 1118);
        c434250Gtg.LLJZIJLIL = (int) LiveIOWrapper.LIZIZ().LIZLLL(str, 1119);
        c434250Gtg.LLIZ = LIZLLL(1110, str, c434250Gtg.LLIZ);
        c434250Gtg.LLJJJ = LIZLLL(1138, str, c434250Gtg.LLJJJ);
        c434250Gtg.LLJI = LIZLLL(1140, str, c434250Gtg.LLJI);
        c434250Gtg.LLIZLLLIL = LIZLLL(1112, str, c434250Gtg.LLIZLLLIL);
        c434250Gtg.LLL = LIZLLL(1120, str, c434250Gtg.LLL);
        c434250Gtg.LLLF = LIZLLL(1121, str, c434250Gtg.LLLF);
        c434250Gtg.LLLFF = LIZLLL(1122, str, c434250Gtg.LLLFF);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("liveio tt_quic_sdk_version: ");
        sb.append(c434250Gtg.LLIZ);
        sb.append(", quic_connection_id: ");
        sb.append(c434250Gtg.LLJJJ);
        sb.append(", h2NegotiateProtocol: ");
        sb.append(c434250Gtg.LLJI);
        sb.append(", h2RaceResult: ");
        sb.append(c434250Gtg.LLJILJIL);
        sb.append(", h2Reused: ");
        sb.append(c434250Gtg.LLJJLIIIJLLLLLLLZ);
        sb.append(", quicOpenResult: ");
        sb.append(c434250Gtg.LLJJIJI);
        sb.append(", quicConfigCached: ");
        sb.append(c434250Gtg.LLJJI);
        sb.append(", quicCHLOCount:");
        sb.append(c434250Gtg.LLJJIII);
        sb.append(", rej count: ");
        sb.append(c434250Gtg.LLJ);
        sb.append(", quicRejReasons: ");
        sb.append(c434250Gtg.LLIZLLLIL);
        MyLog.i("LiveIO", StringBuilderCache.release(sb));
        return c434250Gtg;
    }

    public static String LIZLLL(int i, String str, String str2) {
        String strLJ = LiveIOWrapper.LIZIZ().LJ(str, i);
        if (!TextUtils.isEmpty(strLJ)) {
            return strLJ;
        }
        return str2;
    }
}
