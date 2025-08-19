package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.webx.seclink.util.ReportUtil;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qt6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1571490qt6 {
    public final C1571610qtI a;

    public final String LIZJ() {
        String strRelease;
        if (C1571470qt4.LIZLLL().endsWith("/")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1571470qt4.LIZLLL());
            sb.append("api/verify/v1");
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(C1571470qt4.LIZLLL());
            sb2.append("/api/verify/v1");
            strRelease = StringBuilderCache.release(sb2);
        }
        HashMap map = (HashMap) C1557310qWE.LIZ();
        map.put("aid", this.a.LIZ);
        String str = this.a.LJIIIZ;
        if (!TextUtils.isEmpty(str)) {
            map.put("sec_link_biz_tag", str);
        }
        if (!TextUtils.isEmpty(strRelease)) {
            StringBuilder sb3 = new StringBuilder(strRelease);
            if (!strRelease.endsWith("?")) {
                sb3.append("?");
            }
            Iterator it = map.keySet().iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                String str3 = (String) map.get(str2);
                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                    sb3.append(str2);
                    sb3.append("=");
                    sb3.append(str3);
                    if (it.hasNext()) {
                        sb3.append("&");
                    }
                }
            }
            return sb3.toString();
        }
        return strRelease;
    }

    public final JSONObject LIZ() throws JSONException, NoSuchAlgorithmException {
        String string;
        JSONObject jSONObject = new JSONObject();
        Map<String, Object> map = this.a.LJIIIIZZ;
        if (map != null && map.size() > 0) {
            for (String str : map.keySet()) {
                Object obj = map.get(str);
                if (!TextUtils.isEmpty(str) && obj != null) {
                    jSONObject.put(str, obj);
                }
            }
        }
        jSONObject.put("aid", this.a.LIZ);
        jSONObject.put(Scene.SCENE_SERVICE, this.a.LIZIZ);
        jSONObject.put("ts", this.a.LIZLLL);
        jSONObject.put("target", this.a.LIZJ);
        jSONObject.put(SyncSampleEntry.TYPE, this.a.LJFF);
        if (this.a.LJI < 3) {
            jSONObject.put("flag", true);
        } else {
            jSONObject.put("flag", false);
        }
        String str2 = this.a.LIZ + "|" + this.a.LIZIZ + "|" + this.a.LIZJ + "|" + this.a.LIZLLL + "|" + this.a.LJ;
        if (str2 == null) {
            string = null;
        } else {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                messageDigest.update(str2.getBytes());
                byte[] bArrDigest = messageDigest.digest();
                StringBuilder sb = new StringBuilder(bArrDigest.length * 2);
                for (byte b : bArrDigest) {
                    char[] cArr = C1571690qtQ.LIZ;
                    char c = cArr[(b & 240) >> 4];
                    char c2 = cArr[b & 15];
                    sb.append(c);
                    sb.append(c2);
                }
                string = sb.toString();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.webx.sec1.uti.md54", "getMd5", "java/lang/Exception", ProfileManager.VERSION);
                if (C1571430qt0.LIZ) {
                    C0H2Q.LIZ("MD5Util");
                }
                string = "";
            }
        }
        jSONObject.put("token", string);
        return jSONObject;
    }

    public AbstractC1571490qt6(C1571610qtI c1571610qtI) {
        this.a = c1571610qtI;
    }

    public final void LJI(C1557280qWB c1557280qWB) {
        long j = c1557280qWB.LJ;
        if (j > 0) {
            long j2 = j * 1000;
            C1571550qtC c1571550qtCLIZ = C1571550qtC.LIZ();
            c1571550qtCLIZ.getClass();
            if (j2 >= 0 && j2 != C1571550qtC.LIZJ) {
                C1571550qtC.LIZJ = j2;
                c1571550qtCLIZ.LIZIZ.edit().putLong("valid_time", j2).apply();
            }
        }
        C1571610qtI c1571610qtI = this.a;
        InterfaceC1571670qtO interfaceC1571670qtO = c1571610qtI.LJII;
        if (interfaceC1571670qtO != null) {
            interfaceC1571670qtO.LIZ(c1571610qtI.LIZJ, c1557280qWB);
        }
        C1571530qtA.LIZIZ().LIZ(this.a, c1557280qWB, "");
    }

    public static C1557280qWB LJFF(String str, String str2) {
        JSONObject jSONObject = new JSONObject(str2);
        C1557280qWB c1557280qWB = new C1557280qWB(str);
        c1557280qWB.LIZJ = JSONObjectProtectorUtils.getInt(jSONObject, "risk");
        c1557280qWB.LIZLLL = JSONObjectProtectorUtils.getBoolean(jSONObject, "show_mid_page");
        c1557280qWB.LJ = JSONObjectProtectorUtils.getLong(jSONObject, "safe_duration");
        c1557280qWB.LJFF = jSONObject.optBoolean("show_banner", false);
        c1557280qWB.LJI = jSONObject.optString("banner_text");
        if (jSONObject.optBoolean("need_update_setting", false)) {
            ReportUtil.LJIIIIZZ("setting_version");
            C1571500qt7 c1571500qt7LIZJ = C1571500qt7.LIZJ();
            c1571500qt7LIZJ.LJ = 0;
            c1571500qt7LIZJ.LJIIIIZZ();
        }
        c1557280qWB.LIZIZ = true;
        return c1557280qWB;
    }

    public final void LIZLLL(int i, String str) {
        String str2;
        String str3;
        String type = ReportUtil.ERROR_TYPE.Other.getType();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("custom", "errorType:" + type + ";error_code:-1;errorMsg:" + str);
            jSONObject.put("key", BgAudioManagerClient.API_CALLBACK_EXCEPTION);
            ReportUtil.onEvent("seclink_special_event", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.webx.sec1.uti.ReportUtil", "rer", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C1571610qtI c1571610qtI = this.a;
        InterfaceC1571670qtO interfaceC1571670qtO = c1571610qtI.LJII;
        if (interfaceC1571670qtO != null) {
            interfaceC1571670qtO.onFail(c1571610qtI.LIZJ, str);
        }
        C1571530qtA.LIZIZ().LIZ(this.a, null, str);
        if (1 == i) {
            C1571500qt7 c1571500qt7LIZJ = C1571500qt7.LIZJ();
            synchronized (c1571500qt7LIZJ) {
                int i2 = c1571500qt7LIZJ.LIZ + 1;
                c1571500qt7LIZJ.LIZ = i2;
                if (i2 % 3 == 0) {
                    c1571500qt7LIZJ.LIZLLL++;
                    c1571500qt7LIZJ.LJIIJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(c1571500qt7LIZJ.LIZLLL);
                    sb.append("");
                    c1571500qt7LIZJ.LIZ(StringBuilderCache.release(sb), "verify_host_index");
                    ReportUtil.LJ(c1571500qt7LIZJ.LIZLLL, "verify");
                }
            }
        }
        int i3 = C1571530qtA.LJ;
        if (i3 == 0) {
            C1571530qtA.LJ = 1;
            C1571530qtA.LJFF = System.currentTimeMillis();
        } else if (i3 < C1571530qtA.LJII) {
            if (System.currentTimeMillis() - C1571530qtA.LJFF < C1571530qtA.LJIIIIZZ) {
                C1571530qtA.LJ++;
            } else {
                C1571530qtA.LJ = 1;
                C1571530qtA.LJFF = System.currentTimeMillis();
            }
        }
        if (C1571530qtA.LJ >= C1571530qtA.LJII) {
            ReportUtil.LJIIIIZZ("shield");
            C1571500qt7 c1571500qt7LIZJ2 = C1571500qt7.LIZJ();
            c1571500qt7LIZJ2.LJ = 0;
            c1571500qt7LIZJ2.LJIIIIZZ();
            C1571610qtI c1571610qtI2 = this.a;
            if (c1571610qtI2 != null) {
                str2 = c1571610qtI2.LIZJ;
                str3 = c1571610qtI2.LIZIZ;
            } else {
                str2 = "";
                str3 = "";
            }
            long j = C1571530qtA.LJII;
            long j2 = C1571530qtA.LJIIIIZZ;
            long j3 = C1571530qtA.LJIIIZ;
            try {
                JSONObject jSONObject2 = new JSONObject();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("maxErrorNum=");
                sb2.append(j);
                sb2.append(",errorDurationTime=");
                sb2.append(j2);
                sb2.append(",shieldDurationTime=");
                sb2.append(j3);
                jSONObject2.put("custom", StringBuilderCache.release(sb2));
                jSONObject2.put("key", "shield");
                jSONObject2.put("url", str2);
                jSONObject2.put(Scene.SCENE_SERVICE, str3);
                ReportUtil.onEvent("seclink_special_event", jSONObject2);
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.webx.sec1.uti.ReportUtil", "shield", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            C1571530qtA.LJ = 0;
            C1571530qtA.LJFF = 0L;
            C1571530qtA.LJI = System.currentTimeMillis();
        }
    }
}
