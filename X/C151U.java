package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.scene.Scene;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogALog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogSDKApiManager;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings;
import com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.api.ILuckyDogCommonSettingRequestApi;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ScheduledFuture;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS79S2100000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.151U, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C151U extends C151S {
    public boolean LJIJI;
    public JSONArray LJIJJ;
    public final String LJIJJLI = "LuckyDogStaticSettings";
    public final ILuckyDogCommonSettingsService.Channel LJIL = ILuckyDogCommonSettingsService.Channel.STATIC;

    @Override // X.C151S
    public final ILuckyDogCommonSettingsService.Channel LJFF() {
        return this.LJIL;
    }

    @Override // X.C151S
    public final String LJIIJJI() {
        return this.LJIJJLI;
    }

    @Override // X.C151S
    public final boolean LIZ() {
        return super.LIZ();
    }

    @Override // X.C151S
    public final void LJJ() {
        LuckyDogLocalSettings luckyDogLocalSettings = this.LJIIL;
        if (luckyDogLocalSettings != null) {
            luckyDogLocalSettings.setStaticSettings(String.valueOf(this.LIZJ));
        }
    }

    @Override // X.C151S
    public final long LJI() {
        long jLongValue;
        Long l = (Long) LJIIIIZZ(Long.TYPE, "data.settings_meta.static_settings_meta.polling_interval");
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 3600;
        }
        return jLongValue * 1000;
    }

    @Override // X.C151S
    public final void LJIILIIL() {
        if (C204946151h.LIZJ()) {
            if (!C204946151h.LIZIZ()) {
                LuckyDogSDKApiManager luckyDogSDKApiManager = LuckyDogSDKApiManager.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(luckyDogSDKApiManager, "LuckyDogSDKApiManager.getInstance()");
                if (!luckyDogSDKApiManager.LJIJJ) {
                    LJJIII("data");
                    return;
                }
            }
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "LuckyDogStaticSettings_loadCacheIfNeed");
            transmitHandler.postDelayed(new Runnable() { // from class: X.151Y
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LuckyDogALog.i(this.a.LJIJJLI, "onFeedShow time out");
                    this.a.LJIIZILJ();
                }
            }, 50000L);
        }
    }

    @Override // X.C151S
    public final void LJIIZILJ() {
        if (C204946151h.LIZJ() && C204946151h.LIZIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LJIJJLI);
            sb.append("launch_optimize");
            LuckyDogALog.i(StringBuilderCache.release(sb), "on feed show, load cache");
            LJJIII("data");
        }
    }

    @Override // X.C151S
    public final void LJIIL() {
        JSONObject jSONObject;
        String staticSettings;
        if (C204946151h.LIZJ()) {
            return;
        }
        C204946151h.LJ("static_settings_parse_duration");
        try {
            LuckyDogLocalSettings luckyDogLocalSettings = this.LJIIL;
            if (luckyDogLocalSettings == null || (staticSettings = luckyDogLocalSettings.getStaticSettings()) == null) {
                staticSettings = "";
            }
            jSONObject = new JSONObject(staticSettings);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.set1.commonsettings.im.LuckyDogStaticSettings", "loadCache$luckydog_api_release", "java/lang/Exception", ProfileManager.VERSION);
            String str = this.LJIJJLI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load cache fail ");
            sb.append(e);
            LuckyDogLogger.e(str, StringBuilderCache.release(sb));
            jSONObject = this.LIZJ;
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
        }
        this.LIZJ = jSONObject;
        try {
            String strOptString = jSONObject.optString("key_setting_hash");
            LuckyDogLogger.i(this.LJIJJLI, "loadCache hash key is" + strOptString);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ug.sd.luc.api.set1.commonsettings.im.LuckyDogStaticSettings", "loadCache$luckydog_api_release", "java/lang/Exception", ProfileManager.VERSION);
            LuckyDogLogger.e(this.LJIJJLI, "opt key_setting_hash fail " + e2);
        }
        C204946151h.LIZLLL("static_settings_parse_duration");
    }

    @Override // X.C151S
    public final void LJIL(JSONObject jSONObject) {
        this.LIZJ = jSONObject;
    }

    public final void LJJIIJ(JSONObject jSONObject) {
        JSONObject jSONObject2;
        String string;
        JSONObject jSONObjectOptJSONObject;
        LuckyDogLogger.i(this.LJIJJLI, "updateSettings called");
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("sdk_key_LuckyDog")) == null || (jSONObject2 = jSONObjectOptJSONObject.optJSONObject("settings_config")) == null) {
            jSONObject2 = new JSONObject();
        }
        this.LJIJJ = jSONObject2.optJSONArray("static_setting_proxy_keys");
        SharePrefHelper sharePrefHelper = SharePrefHelper.getInstance();
        JSONArray jSONArray = this.LJIJJ;
        if (jSONArray != null) {
            string = jSONArray.toString();
        } else {
            string = null;
        }
        sharePrefHelper.setPref("static_setting_proxy_keys", string);
    }

    @Override // X.C151S
    public final int LJII(JSONObject jSONObject) {
        Object objLIZLLL;
        if (C204946151h.LIZJ()) {
            Object objLJIIIZ = LJIIIZ("data.settings_meta.static_settings_meta.version");
            String str = this.LJIJJLI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("settings version = ");
            sb.append(objLJIIIZ);
            LuckyDogLogger.i(str, StringBuilderCache.release(sb));
            if (!(objLJIIIZ instanceof Integer)) {
                return 0;
            }
            return ((Number) objLJIIIZ).intValue();
        }
        if (jSONObject != null) {
            objLIZLLL = C471280ITj.LIZLLL("data.settings_meta.static_settings_meta.version", jSONObject);
        } else {
            objLIZLLL = null;
        }
        String str2 = this.LJIJJLI;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("settings version = ");
        sb2.append(objLIZLLL);
        LuckyDogLogger.i(str2, StringBuilderCache.release(sb2));
        if (!(objLIZLLL instanceof Integer)) {
            return 0;
        }
        return ((Number) objLIZLLL).intValue();
    }

    @Override // X.C151S
    public final Call<C151X<JsonObject>> LJIJI(int i) {
        String strOptString;
        Object obj = "";
        if (C204946151h.LIZJ()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Object objLJIIIZ = LJIIIZ("key_setting_hash");
            if (!(objLJIIIZ instanceof String)) {
                objLJIIIZ = null;
            }
            ILuckyDogCommonSettingRequestApi iLuckyDogCommonSettingRequestApi = this.LIZ;
            if (iLuckyDogCommonSettingRequestApi == null) {
                return null;
            }
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to(Scene.SCENE_SERVICE, Integer.valueOf(i));
            if (objLJIIIZ != null) {
                obj = objLJIIIZ;
            }
            pairArr[1] = TuplesKt.to("settings_hash", obj);
            return iLuckyDogCommonSettingRequestApi.getStaticSettings(linkedHashMap, MapsKt__MapsKt.mapOf(pairArr));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        ILuckyDogCommonSettingRequestApi iLuckyDogCommonSettingRequestApi2 = this.LIZ;
        if (iLuckyDogCommonSettingRequestApi2 == null) {
            return null;
        }
        Pair[] pairArr2 = new Pair[2];
        pairArr2[0] = TuplesKt.to(Scene.SCENE_SERVICE, Integer.valueOf(i));
        JSONObject jSONObject = this.LIZJ;
        if (jSONObject != null && (strOptString = jSONObject.optString("key_setting_hash")) != null) {
            obj = strOptString;
        }
        pairArr2[1] = TuplesKt.to("settings_hash", obj);
        return iLuckyDogCommonSettingRequestApi2.getStaticSettings(linkedHashMap2, MapsKt__MapsKt.mapOf(pairArr2));
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.util.livedata.ObserverLocal
    public final void onChange(String str) {
        String str2 = str;
        if (str2 != null) {
            if (this.LJIIIZ.getAndSet(true)) {
                String str3 = this.LJIJJLI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("current has a request, ignore ");
                sb.append(str2);
                LuckyDogLogger.i(str3, StringBuilderCache.release(sb));
                return;
            }
            String str4 = this.LJIJJLI;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("scene ");
            sb2.append(str2);
            sb2.append(" cal onChange");
            LuckyDogLogger.i(str4, StringBuilderCache.release(sb2));
            ScheduledFuture<?> scheduledFuture = this.LJIIJJI;
            if (scheduledFuture != null && scheduledFuture.cancel(false)) {
                LuckyDogLogger.i(this.LJIJJLI, "cancel success");
                this.LJIIJ = 0;
            }
            this.LJIIJJI = null;
            C151W.LIZIZ(new ALambdaS79S2100000_41(str2, this, str2, 3));
        }
    }

    @Override // X.C151S
    public final void LJJI(JSONObject jSONObject) throws JSONException {
        if ((!(this instanceof C151V)) && jSONObject.optBoolean("no_update")) {
            LuckyDogLogger.i(this.LJIJJLI, "not need update upload settings log");
            return;
        }
        String pref = SharePrefHelper.getInstance().getPref("static_setting_proxy_keys", "");
        if (!TextUtils.isEmpty(pref)) {
            try {
                this.LJIJJ = new JSONArray(pref);
                JSONObject jSONObject2 = new JSONObject();
                ArrayList arrayList = new ArrayList();
                JSONArray jSONArray = this.LJIJJ;
                if (jSONArray != null) {
                    ArrayList arrayList2 = new ArrayList();
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        String strOptString = jSONArray.optString(i);
                        Intrinsics.checkExpressionValueIsNotNull(strOptString, "optString(i)");
                        arrayList2.add(strOptString);
                    }
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        if (LJIIIZ(str) == null) {
                            LuckyDogLogger.e(this.LJIJJLI, "key:" + str + "proxy json is empty");
                            arrayList.add(str);
                        }
                    }
                }
                if (!CollectionUtils.isEmpty(arrayList)) {
                    jSONObject2.putOpt("static_settings_keys", arrayList.toString());
                    LuckyDogAppLog.onAppLogEvent("luckydog_settings_data", jSONObject2);
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.set1.commonsettings.im.LuckyDogStaticSettings", "upLoadSettingsALog", "java/lang/Exception", ProfileManager.VERSION);
                String str2 = this.LJIJJLI;
                StringBuilder sb = new StringBuilder("syntax proxy json error");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                sb.append(Unit.INSTANCE);
                LuckyDogLogger.e(str2, sb.toString());
                return;
            }
        }
        LuckyDogLogger.e(this.LJIJJLI, "proxy json is empty");
    }

    public final void LJJIII(String str) {
        JSONObject jSONObject;
        String staticSettings;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJIJJLI);
        sb.append(" launch_optimize");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("loadCacheForCacheSnapshot for ");
        sb2.append(str);
        LuckyDogALog.i(strRelease, StringBuilderCache.release(sb2));
        if (this.LJIJI) {
            return;
        }
        this.LJIJI = true;
        if (this.LIZJ != null) {
            return;
        }
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("key", str);
                LuckyDogAppLog.onAppLogEvent("trigger_load_cache", jSONObject2);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.set1.commonsettings.im.LuckyDogStaticSettings", "reportTriggerLoadCacheEvent", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogALog.LIZ(this.LJIJJLI, th.getMessage(), th);
        }
        if (LuckyDogApiConfigManager.INSTANCE.isDebug()) {
            Exception exc = new Exception(str);
            LuckyDogLogger.i("launch_optimize", exc.getMessage(), exc);
        }
        C204946151h.LJIILL = true;
        if (str != null) {
            C204946151h.LJIILLIIL = str;
        }
        C204946151h.LJIIZILJ = System.currentTimeMillis();
        C204946151h.LJ("static_settings_snapshot_fail_parse_duration");
        try {
            LuckyDogLocalSettings luckyDogLocalSettings = this.LJIIL;
            if (luckyDogLocalSettings == null || (staticSettings = luckyDogLocalSettings.getStaticSettings()) == null) {
                staticSettings = "";
            }
            jSONObject = new JSONObject(staticSettings);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.set1.commonsettings.im.LuckyDogStaticSettings", "loadCacheForCacheSnapshot", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(this.LJIJJLI);
            sb3.append(" launch_optimize");
            String strRelease2 = StringBuilderCache.release(sb3);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("load cache fail ");
            sb4.append(e);
            LuckyDogLogger.e(strRelease2, StringBuilderCache.release(sb4));
            jSONObject = this.LIZJ;
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
        }
        this.LIZJ = jSONObject;
        C204946151h.LIZLLL("static_settings_snapshot_fail_parse_duration");
    }

    @Override // X.C151S
    public final Object LJIIJ(String str) {
        String string;
        String string2;
        String string3;
        if (!TextUtils.isEmpty(str) && !C204945151g.LJFF && C204946151h.LIZIZ()) {
            CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) C204945151g.LJIIIIZZ;
            if (!copyOnWriteArraySet.contains(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("try save used settings key before feed show: ");
                sb.append(str);
                LuckyDogALog.i("launch_optimize LuckyDogStaticSettingsCache", StringBuilderCache.release(sb));
                if (StringsKt__StringsKt.split$default((CharSequence) str, new char[]{'.'}, false, 0, 6, (Object) null).size() <= 1 && Intrinsics.areEqual("data", str)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("can not save key : ");
                    sb2.append(str);
                    LuckyDogALog.i("launch_optimize LuckyDogStaticSettingsCache", StringBuilderCache.release(sb2));
                } else if (Intrinsics.areEqual(str, "data.common_info.extra")) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("can not save key: ");
                    sb3.append(str);
                    LuckyDogALog.i("launch_optimize LuckyDogStaticSettingsCache", StringBuilderCache.release(sb3));
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("add key: ");
                    sb4.append(str);
                    LuckyDogALog.i("launch_optimize LuckyDogStaticSettingsCache", StringBuilderCache.release(sb4));
                    copyOnWriteArraySet.add(str);
                }
            }
        }
        String str2 = "value is null";
        if (!C204946151h.LIZJ()) {
            Object objLJIIJ = super.LJIIJ(str);
            if (LuckyDogApiConfigManager.INSTANCE.isDebug()) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("disable snapshot, key : ");
                sb5.append(str);
                sb5.append(", value : ");
                if (objLJIIJ != null && (string3 = objLJIIJ.toString()) != null) {
                    str2 = string3;
                }
                sb5.append(str2);
                LuckyDogALog.i("launch_optimize", StringBuilderCache.release(sb5));
            }
            return objLJIIJ;
        }
        if (this.LIZJ != null) {
            LuckyDogALog.i("launch_optimize", "mSetting is not null");
            Object objLJIIJ2 = super.LJIIJ(str);
            if (LuckyDogApiConfigManager.INSTANCE.isDebug()) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("key : ");
                sb6.append(str);
                sb6.append(", value : ");
                if (objLJIIJ2 != null && (string2 = objLJIIJ2.toString()) != null) {
                    str2 = string2;
                }
                sb6.append(str2);
                LuckyDogALog.i("launch_optimize", StringBuilderCache.release(sb6));
            }
            return objLJIIJ2;
        }
        if (!C204945151g.LIZJ(str)) {
            LJJIII(str);
            Object objLJIIJ3 = super.LJIIJ(str);
            if (LuckyDogApiConfigManager.INSTANCE.isDebug()) {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("is cacke key: false, key : ");
                sb7.append(str);
                sb7.append(", value : ");
                if (objLJIIJ3 != null && (string = objLJIIJ3.toString()) != null) {
                    str2 = string;
                }
                sb7.append(str2);
                LuckyDogALog.i("launch_optimize", StringBuilderCache.release(sb7));
            }
            return objLJIIJ3;
        }
        Object objLIZIZ = C204945151g.LIZIZ(str);
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("get key: ");
        sb8.append(str);
        sb8.append(" from cache snapshot, value: ");
        sb8.append(objLIZIZ);
        LuckyDogALog.i("launch_optimize", StringBuilderCache.release(sb8));
        if (objLIZIZ instanceof C204942151d) {
            return null;
        }
        if (objLIZIZ == null) {
            LJJIII(str);
            return super.LJIIJ(str);
        }
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("class name: ");
        sb9.append(C151U.class.getName());
        sb9.append(" key: ");
        sb9.append(str);
        sb9.append(" value: ");
        sb9.append(objLIZIZ);
        LuckyDogALog.i("launch_optimize", StringBuilderCache.release(sb9));
        return objLIZIZ;
    }
}
