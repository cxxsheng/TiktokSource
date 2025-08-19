package X;

import O.O;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.alliance.utils.Utils;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.push.trace.PushTraceSceneType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0HWv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C446700HWv {
    public static final long LJIIJ;
    public static final long LJIIJJI;
    public static final long LJIIL;
    public List<String> LIZIZ;
    public JSONObject LIZJ;
    public final Context LIZLLL;
    public C446730HWy LJI;
    public C446710HWw LJIIIIZZ;
    public int LIZ = -1;
    public final Map<String, C446690HWu> LJ = new LinkedHashMap();
    public final Map<String, C0HX0> LJFF = new LinkedHashMap();
    public String LJII = "";
    public long LJIIIZ = TimeUnit.MINUTES.toSeconds(5);

    public static long LIZ(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101325, packageInfo)) {
            return packageInfo.firstInstallTime;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101325, packageInfo, objArr)) {
            return packageInfo.firstInstallTime;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "J");
        extraInfo.setHashTokenValue(-725246742);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfo, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long j = packageInfo.firstInstallTime;
        heliosApiHook.postInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfo, objArr, Long.valueOf(j), extraInfo, true);
        return j;
    }

    static {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        LJIIJ = timeUnit.toSeconds(5L);
        LJIIJJI = timeUnit.toSeconds(5L);
        LJIIL = timeUnit.toSeconds(5L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0196 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0169 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0251  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            Method dump skipped, instructions count: 834
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C446700HWv.LIZJ():void");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|2|(1:4)(39:7|119|8|11|(1:13)|14|(1:32)(1:20)|(1:22)(1:31)|23|(4:27|(2:30|28)|124|33)|34|(1:36)|37|(1:39)|40|(1:42)|43|(1:45)|46|(1:48)(1:65)|49|(1:51)(1:64)|52|(1:54)(1:63)|55|(1:57)(1:62)|58|(1:60)|61|121|66|(1:68)|69|(6:74|(2:76|(2:(5:122|80|127|126|78)|125))|83|(3:85|(4:88|(3:130|90|133)(1:132)|131|86)|129)|91|(1:93)(4:94|(2:96|(1:98)(1:100))(1:99)|101|(4:103|(1:105)|106|(1:108))(1:109)))(2:71|(7:73|74|(0)|83|(0)|91|(0)(0)))|6|117|112|115|116)|5|6|117|112|115|116) */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0487, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0488, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, "c.b.all.h.PartnerWakeUpHelper", "doCheckPartners", "org/json/JSONException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r2);
     */
    /* JADX WARN: Removed duplicated region for block: B:76:0x027e A[Catch: all -> 0x046a, TryCatch #2 {all -> 0x046a, blocks: (B:66:0x0233, B:68:0x0237, B:69:0x0249, B:71:0x0257, B:73:0x0269, B:74:0x026e, B:76:0x027e, B:78:0x028c, B:82:0x02ad, B:83:0x02b6, B:85:0x02e6, B:86:0x02ea, B:88:0x02f0, B:90:0x0311, B:91:0x0315, B:93:0x035c, B:94:0x036a, B:96:0x03a4, B:98:0x03c2, B:100:0x03f0, B:101:0x03fe, B:103:0x040a, B:105:0x0424, B:106:0x043f, B:108:0x044e, B:109:0x045c, B:99:0x03cc, B:80:0x0292), top: B:121:0x0233, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02e6 A[Catch: all -> 0x046a, TryCatch #2 {all -> 0x046a, blocks: (B:66:0x0233, B:68:0x0237, B:69:0x0249, B:71:0x0257, B:73:0x0269, B:74:0x026e, B:76:0x027e, B:78:0x028c, B:82:0x02ad, B:83:0x02b6, B:85:0x02e6, B:86:0x02ea, B:88:0x02f0, B:90:0x0311, B:91:0x0315, B:93:0x035c, B:94:0x036a, B:96:0x03a4, B:98:0x03c2, B:100:0x03f0, B:101:0x03fe, B:103:0x040a, B:105:0x0424, B:106:0x043f, B:108:0x044e, B:109:0x045c, B:99:0x03cc, B:80:0x0292), top: B:121:0x0233, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x035c A[Catch: all -> 0x046a, TryCatch #2 {all -> 0x046a, blocks: (B:66:0x0233, B:68:0x0237, B:69:0x0249, B:71:0x0257, B:73:0x0269, B:74:0x026e, B:76:0x027e, B:78:0x028c, B:82:0x02ad, B:83:0x02b6, B:85:0x02e6, B:86:0x02ea, B:88:0x02f0, B:90:0x0311, B:91:0x0315, B:93:0x035c, B:94:0x036a, B:96:0x03a4, B:98:0x03c2, B:100:0x03f0, B:101:0x03fe, B:103:0x040a, B:105:0x0424, B:106:0x043f, B:108:0x044e, B:109:0x045c, B:99:0x03cc, B:80:0x0292), top: B:121:0x0233, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x036a A[Catch: all -> 0x046a, TryCatch #2 {all -> 0x046a, blocks: (B:66:0x0233, B:68:0x0237, B:69:0x0249, B:71:0x0257, B:73:0x0269, B:74:0x026e, B:76:0x027e, B:78:0x028c, B:82:0x02ad, B:83:0x02b6, B:85:0x02e6, B:86:0x02ea, B:88:0x02f0, B:90:0x0311, B:91:0x0315, B:93:0x035c, B:94:0x036a, B:96:0x03a4, B:98:0x03c2, B:100:0x03f0, B:101:0x03fe, B:103:0x040a, B:105:0x0424, B:106:0x043f, B:108:0x044e, B:109:0x045c, B:99:0x03cc, B:80:0x0292), top: B:121:0x0233, inners: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZIZ() throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1193
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C446700HWv.LIZIZ():java.lang.String");
    }

    public C446700HWv(Context context) {
        this.LIZLLL = context;
    }

    public final void LJFF(JSONObject jSONObject) {
        PushServiceManager.get().getPushTraceExternalService().getTraceScene(PushTraceSceneType.ALLIANCE_WAKEUP).enterNode("alliance_wakeup_partners", "alliance partners");
        try {
            Map<String, C446690HWu> mapLJ = LJ(jSONObject);
            String strLIZJ = "";
            try {
                strLIZJ = Utils.LIZJ(this.LIZLLL);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.all.h.PartnerWakeUpHelper", "v3Strategy", "java/lang/Throwable", ProfileManager.VERSION);
                if (!C0HZA.LIZ) {
                    C0HTH.LIZJ("BDAlliance", "PartnerWakeUp doStartWakeup getDeviceId error", th);
                } else {
                    throw th;
                }
            }
            C0HWX c0hwx = C443700HLh.LIZ;
            ((C446590HWk) c0hwx.LIZLLL()).LIZJ();
            ((C446590HWk) c0hwx.LIZLLL()).LIZLLL();
            if (mapLJ != null && !mapLJ.isEmpty()) {
                PushServiceManager.get().getPushTraceExternalService().getTraceScene(PushTraceSceneType.ALLIANCE_WAKEUP).enterNode("alliance_delay_wakeup_partner_by_flexible_strategy", "use FlexibleStrategy alliance partners");
                Context context = this.LIZLLL;
                if (C446710HWw.h == null) {
                    synchronized (C446710HWw.class) {
                        if (C446710HWw.h == null) {
                            C446710HWw.h = new C446710HWw(context, strLIZJ);
                        }
                    }
                }
                C446710HWw c446710HWw = C446710HWw.h;
                this.LJIIIIZZ = c446710HWw;
                ArrayList arrayList = new ArrayList(((LinkedHashMap) mapLJ).values());
                c446710HWw.d = arrayList;
                int size = arrayList.size();
                int i = c446710HWw.g;
                if (size > i) {
                    c446710HWw.d = c446710HWw.d.subList(0, i);
                }
                this.LJIIIIZZ.LIZJ();
            }
            ((C0HXE) c0hwx.LIZ()).LJJIIJZLJL(jSONObject.optJSONObject("account_retry_config"));
            ((C446440HVv) c0hwx.LJIIIZ()).LIZ(this.LIZJ, jSONObject);
            C440770HAa.LIZJ().LJ(new Runnable() { // from class: X.0HYU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZJ();
                }
            }, TimeUnit.SECONDS.toMillis(this.LJIIIZ));
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.all.h.PartnerWakeUpHelper", "v3Strategy", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
        }
    }

    public final void LIZLLL(JSONObject jSONObject) {
        boolean z;
        JSONArray jSONArrayOptJSONArray;
        C0HTH.LIZ("BDAlliance", O.C("parseConfig = ", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
        if (jSONObject.optInt("is_strategy_by_server", 0) > 0) {
            z = true;
        } else {
            z = false;
        }
        C0HWX c0hwx = C443700HLh.LIZ;
        ((C0HWM) c0hwx.LJIIJJI()).LIZJ(this.LIZLLL).LJJIFFI(z);
        ((C0HWM) c0hwx.LJIIJJI()).LIZJ(this.LIZLLL).LJJII(jSONObject.optBoolean("is_use_uri", false));
        try {
            jSONArrayOptJSONArray = jSONObject.optJSONArray("partners");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.all.h.PartnerWakeUpHelper", "pacon", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            int length = jSONArrayOptJSONArray.length();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                C446690HWu c446690HWu = new C446690HWu();
                c446690HWu.LIZIZ(jSONObjectOptJSONObject);
                ((C446590HWk) C443700HLh.LIZ.LIZLLL()).LJ(c446690HWu);
                if (c446690HWu.LIZ(this.LIZLLL) && !linkedHashMap.containsKey(c446690HWu.LIZ)) {
                    Map<String, C446690HWu> map = this.LJ;
                    if (map != null && map.containsKey(c446690HWu.LIZ)) {
                        C446690HWu c446690HWu2 = (C446690HWu) ((LinkedHashMap) this.LJ).get(c446690HWu.LIZ);
                        if (c446690HWu2 != null) {
                            c446690HWu.LJFF = c446690HWu2.LJFF;
                        }
                    }
                    linkedHashMap.put(c446690HWu.LIZ, c446690HWu);
                }
            }
            ((LinkedHashMap) this.LJ).clear();
            this.LJ.putAll(linkedHashMap);
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("blacklist");
            if (jSONArrayOptJSONArray2 != null) {
                ((C0HWM) C443700HLh.LIZ.LJIIJJI()).LIZJ(this.LIZLLL).LLLLLLZ(jSONArrayOptJSONArray2.toString());
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("interval");
            if (jSONObjectOptJSONObject2 != null) {
                long jOptLong = jSONObjectOptJSONObject2.optLong("conservative_wakeup_in_second", LJIIJ);
                C0HWX c0hwx2 = C443700HLh.LIZ;
                ((C0HWM) c0hwx2.LJIIJJI()).LIZJ(this.LIZLLL).LLILZ(jOptLong);
                ((C0HWM) c0hwx2.LJIIJJI()).LIZJ(this.LIZLLL).LLLLLLLLL(jSONObjectOptJSONObject2.optLong("request_config_in_second", LJIIL));
            }
        }
    }

    public final Map<String, C446690HWu> LJ(JSONObject jSONObject) {
        boolean z;
        boolean z2;
        C0HTH.LIZ("BDAlliance", "parseConfigV3 = " + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        boolean z3 = true;
        if (jSONObject.optInt("is_strategy_by_server", 0) > 0) {
            z = true;
        } else {
            z = false;
        }
        if (jSONObject.optInt("depths_in_main_process", 0) > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean zOptBoolean = jSONObject.optBoolean("is_use_uri", false);
        boolean zOptBoolean2 = jSONObject.optBoolean("opt_activity_lifecycle", false);
        if (jSONObject.optInt("support_wakeup", 0) <= 0) {
            z3 = false;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("hw_user_tag");
        C0HWX c0hwx = C443700HLh.LIZ;
        ((C0HWM) c0hwx.LJIIJJI()).LIZJ(this.LIZLLL).LLLLIIIILLL(z3);
        ((C0HWM) c0hwx.LJIIJJI()).LIZJ(this.LIZLLL).LJJIFFI(z);
        ((C0HWM) c0hwx.LJIIJJI()).LIZJ(this.LIZLLL).LLIIZ(zOptBoolean2);
        ((C0HWM) c0hwx.LJIIJJI()).LIZJ(this.LIZLLL).LJJII(zOptBoolean);
        ((C0HWM) c0hwx.LJIIJJI()).LIZJ(this.LIZLLL).LLIIIILZ(z2);
        c0hwx.LIZJ().getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[tryUpdateHwUserTag]tagResource:");
        sb.append("lt_v3");
        sb.append(" hwUserTag:");
        sb.append(jSONArrayOptJSONArray);
        C0HTH.LIZ("AwarenessService", StringBuilderCache.release(sb));
        if (jSONArrayOptJSONArray == null) {
            C0HTH.LIZ("AwarenessService", "[tryUpdateHwUserTag]do nothing because hwUserTag is null");
        } else {
            Application application = C0HAY.LIZ;
            Bundle bundle = new Bundle();
            bundle.putInt("setting_type", 2);
            bundle.putString("mt_labels", jSONArrayOptJSONArray.toString());
            String strLJII = C0HYF.LJII(application, bundle);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[tryUpdateHwUserTag]result:");
            sb2.append(strLJII);
            C0HTH.LIZ("AwarenessService", StringBuilderCache.release(sb2));
            if (TextUtils.equals(strLJII, ProfileManager.VERSION)) {
                ((C0HWL) c0hwx.LJII()).LJI(application, "user_tag", "lt_v3", "success", true);
            } else {
                ((C0HWL) c0hwx.LJII()).LJI(application, "user_tag", "lt_v3", strLJII, false);
            }
        }
        try {
            if (this.LIZIZ == null) {
                this.LIZIZ = new ArrayList();
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("collect_sdk_version_pkg_list");
            ((ArrayList) this.LIZIZ).clear();
            if (jSONArrayOptJSONArray2 != null) {
                int length = jSONArrayOptJSONArray2.length();
                ((ArrayList) this.LIZIZ).clear();
                for (int i = 0; i < length; i++) {
                    String string = JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray2, i);
                    if (!TextUtils.isEmpty(string)) {
                        ((ArrayList) this.LIZIZ).add(string);
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.h.PartnerWakeUpHelper", "parseConfigV3", "java/lang/Throwable", ProfileManager.VERSION);
            C0HTH.LIZJ("BDAlliance", "parseConfigV3 error", th);
        }
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("partners");
        if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 0) {
            int length2 = jSONArrayOptJSONArray3.length();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (int i2 = 0; i2 < length2; i2++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray3.optJSONObject(i2);
                C446690HWu c446690HWu = new C446690HWu();
                c446690HWu.LIZIZ(jSONObjectOptJSONObject);
                ((C446590HWk) C443700HLh.LIZ.LIZLLL()).LJ(c446690HWu);
                if (c446690HWu.LIZ(this.LIZLLL) && !linkedHashMap.containsKey(c446690HWu.LIZ)) {
                    linkedHashMap.put(c446690HWu.LIZ, c446690HWu);
                }
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("interval");
            if (jSONObjectOptJSONObject2 != null) {
                long jOptLong = jSONObjectOptJSONObject2.optLong("request_config_in_second", LJIIL);
                if (jOptLong <= 0) {
                    jOptLong = TimeUnit.MINUTES.toSeconds(5L);
                }
                this.LJIIIZ = jOptLong;
            }
            return linkedHashMap;
        }
        return null;
    }
}
