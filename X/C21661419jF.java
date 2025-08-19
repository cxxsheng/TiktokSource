package X;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.applog.monitor.v3.StatsCountKeys;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19jF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21661419jF {
    public static final List<String> LJII = Collections.singletonList("DeviceManager");
    public final InterfaceC21661619jH LIZ;
    public volatile boolean LIZIZ;
    public volatile boolean LIZJ;
    public final C21665019jp LIZLLL;
    public volatile JSONObject LJ = new JSONObject();
    public final SharedPreferences LJFF;
    public final C21664919jo LJI;

    public final JSONObject LIZ() {
        return C12ZC.LJFF(this.LJ);
    }

    public final String LIZLLL() {
        if (this.LIZIZ) {
            return this.LJ.optString("user_unique_id", "");
        }
        C21665019jp c21665019jp = this.LIZLLL;
        if (c21665019jp == null) {
            return "";
        }
        if (c21665019jp.LJIIZILJ == null) {
            c21665019jp.LJIIZILJ = c21665019jp.LIZJ.getString("user_unique_id", "");
        }
        return c21665019jp.LJIIZILJ;
    }

    public static boolean LJ(JSONObject jSONObject) {
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("device_id", "");
            String strOptString2 = jSONObject.optString("install_id", "");
            if (C12ZC.LIZ(strOptString) && C12ZC.LIZ(strOptString2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static Set LIZJ(String str) {
        String[] strArrSplit;
        HashSet hashSet = new HashSet();
        if (!TextUtils.isEmpty(str) && (strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) != null && strArrSplit.length > 0) {
            for (String str2 : strArrSplit) {
                if (!TextUtils.isEmpty(str2)) {
                    hashSet.add(str2);
                }
            }
        }
        return hashSet;
    }

    public final void LJFF(JSONObject jSONObject) throws JSONException {
        String str;
        boolean zBooleanValue = C442530HGu.LIZ.LIZIZ(new Object[0]).booleanValue();
        if (zBooleanValue) {
            str = "Harmony";
        } else {
            str = "Android";
        }
        try {
            jSONObject.put("platform", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.app1.man.DeviceManager", "loadHarmonyInfo", "org/json/JSONException", ProfileManager.VERSION);
            this.LJI.LJJLIL.LJIILLIIL(LJII, "loadHarmonyInfo failed", e, new Object[0]);
        }
        if (!zBooleanValue) {
            return;
        }
        try {
            jSONObject.put("harmony_os_api", C0H94.LIZ("hw_sc.build.os.apiversion"));
            jSONObject.put("harmony_os_version", C0H94.LIZ("hw_sc.build.platform.version"));
            jSONObject.put("harmony_release_type", C0H94.LIZ("hw_sc.build.os.releasetype"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.app1.man.DeviceManager", "loadHarmonyInfo", "java/lang/Throwable", ProfileManager.VERSION);
            this.LJI.LJJLIL.LJFF(0, LJII, "loadHarmonyInfo failed", th);
        }
    }

    public final void LJI(String str) {
        boolean z;
        if (((CopyOnWriteArrayList) this.LJI.LJJLJLI).contains("ab_sdk_version")) {
            this.LJI.LJJLIL.LJIIJ(0, LJII, "update header failed for header: {} is blocked!", "ab_sdk_version");
            return;
        }
        Object objOpt = this.LJ.opt("ab_sdk_version");
        if (str == null ? objOpt == null : str.equals(objOpt)) {
            z = false;
        } else {
            synchronized (this) {
                try {
                    JSONObject jSONObject = this.LJ;
                    JSONObject jSONObject2 = new JSONObject();
                    C12ZC.LJ(jSONObject2, jSONObject);
                    jSONObject2.put("ab_sdk_version", str);
                    this.LJ = jSONObject2;
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.app1.man.DeviceManager", "uhea", "org/json/JSONException", ProfileManager.VERSION);
                    this.LJI.LJJLIL.LJIILLIIL(LJII, "update header failed", e, new Object[0]);
                }
            }
            z = true;
        }
        this.LJI.LJJLIL.LJFF(0, LJII, "updateHeader -> key:{}, old:{}, new:{}", "ab_sdk_version", objOpt, str);
        if (!z) {
            return;
        }
        C21665019jp c21665019jp = this.LIZLLL;
        c21665019jp.LJIILLIIL = str;
        c21665019jp.LIZJ.edit().putString("ab_sdk_version", str).apply();
    }

    public final void LJII(JSONObject jSONObject) {
        this.LJI.LJJLIL.LJFF(0, LJII, "updateHeader: {}", jSONObject);
        JSONObject jSONObject2 = new JSONObject();
        String abSdkVersion = this.LJI.getAbSdkVersion();
        synchronized (this) {
            C12ZC.LJ(jSONObject2, this.LJ);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!TextUtils.isEmpty(next)) {
                    try {
                        jSONObject2.put(next, LIZIZ(next, jSONObject));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.app1.man.DeviceManager", "uhea", "org/json/JSONException", ProfileManager.VERSION);
                        this.LJI.LJJLIL.LJIILLIIL(null, "updateHeader put header key:{} value failed", null, next, e);
                    }
                }
            }
            try {
                jSONObject2.put("sdk_version", 507110390);
                jSONObject2.put("sdk_version_code", C21661519jG.LIZ);
                jSONObject2.put("sdk_version_name", "5.7.11-bugfix.3");
                if (!TextUtils.isEmpty(abSdkVersion)) {
                    jSONObject2.put("ab_sdk_version", abSdkVersion);
                }
                LJFF(jSONObject2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.app1.man.DeviceManager", "uhea", "java/lang/Throwable", ProfileManager.VERSION);
                this.LJI.LJJLIL.LJIILLIIL(null, "updateHeader put header sdk version or load harmony info failed", th, new Object[0]);
                this.LJI.LJJJJL.LJ(StatsCountKeys.JSON_ERROR_COUNT, 1);
            }
            Iterator it = ((CopyOnWriteArrayList) this.LJI.LJJLJLI).iterator();
            while (it.hasNext()) {
                jSONObject2.remove((String) it.next());
            }
            this.LJ = jSONObject2;
            this.LIZIZ = true;
            this.LIZJ = LJ(this.LJ);
        }
        SharedPreferences.Editor editorEdit = this.LJFF.edit();
        editorEdit.putLong("version_code", this.LJ.optLong("version_code", 0L));
        editorEdit.putString("channel", this.LJ.optString("channel", ""));
        editorEdit.apply();
        if (!C21667519kE.LIZIZ()) {
            C21667519kE.LIZJ("set_header", new C0H2H() { // from class: X.19jE
                @Override // X.C0H2H
                public final Object fetch() {
                    JSONObject jSONObject3 = new JSONObject();
                    C0WNT.LIZIZ(this.LIZ.LJ, jSONObject3);
                    try {
                        jSONObject3.put("appId", this.LIZ.LJI.LJIIIIZZ);
                        return jSONObject3;
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.app1.man.DeviceManager$1", "fet", "java/lang/Throwable", ProfileManager.VERSION);
                        this.LIZ.LJI.LJJJJL.LJ(StatsCountKeys.JSON_ERROR_COUNT, 1);
                        return jSONObject3;
                    }
                }
            });
        }
    }

    public final Object LIZIZ(String str, JSONObject jSONObject) {
        List<String> list;
        if ("custom".equals(str) && this.LJI.LJJLIIIJJI) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
            if (jSONObjectOptJSONObject == null) {
                return jSONObject.opt(str);
            }
            ArrayList arrayList = new ArrayList();
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                C21665019jp c21665019jp = this.LIZLLL;
                if (c21665019jp.LJIILIIL.LJJLIIIJJI && (list = c21665019jp.LJIJJ) != null && !((ArrayList) list).isEmpty() && !((ArrayList) c21665019jp.LJIJJ).contains(next)) {
                    arrayList.add(next);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                jSONObjectOptJSONObject.remove(str2);
                this.LJI.LJJLIL.LIZLLL(0, LJII, "custom header:{} removed by header control ", str2);
                this.LJI.LJJJJL.LJ(StatsCountKeys.REMOVE_CUSTOM_HEADER_COUNT, 1);
            }
            return jSONObjectOptJSONObject;
        }
        return jSONObject.opt(str);
    }

    public C21661419jF(C21664919jo c21664919jo, C21665019jp c21665019jp, C21667719kG c21667719kG) {
        this.LJI = c21664919jo;
        this.LIZLLL = c21665019jp;
        this.LIZ = c21667719kG;
        this.LJFF = c21665019jp.LJ;
    }
}
