package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.scene.Scene;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings;
import com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.api.ILuckyDogCommonSettingRequestApi;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.bytedance.ug.sdk.luckydog.api.window.LuckyDogRainDialogUtils;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS79S2100000_41;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.151T, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C151T extends C151S {
    public final String LJIJI = "LuckyDogDynamicSettings";
    public final ILuckyDogCommonSettingsService.Channel LJIJJ = ILuckyDogCommonSettingsService.Channel.DYNAMIC;
    public final AtomicBoolean LJIJJLI = new AtomicBoolean(LuckyDogApiConfigManager.INSTANCE.isLogin());
    public JSONObject LJIL;
    public JSONArray LJJ;

    @Override // X.C151S
    public final ILuckyDogCommonSettingsService.Channel LJFF() {
        return this.LJIJJ;
    }

    @Override // X.C151S
    public final String LJIIJJI() {
        return this.LJIJI;
    }

    @Override // X.C151S
    public final long LJI() {
        long jLongValue;
        Long l = (Long) LJIIIIZZ(Long.TYPE, "data.settings_meta.dynamic_settings_meta.polling_interval");
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 3600;
        }
        return jLongValue * 1000;
    }

    public final int LJJIII() {
        Object objLIZLLL;
        JSONObject jSONObject = this.LIZJ;
        if (jSONObject != null) {
            objLIZLLL = C471280ITj.LIZLLL("data.settings_meta.dynamic_settings_meta.version", jSONObject);
        } else {
            objLIZLLL = null;
        }
        if (objLIZLLL instanceof Integer) {
            return ((Number) objLIZLLL).intValue();
        }
        return 0;
    }

    @Override // X.C151S
    public final void LJJ() throws JSONException {
        JSONObject jSONObject;
        String dynamicSettings;
        try {
            LuckyDogLocalSettings luckyDogLocalSettings = this.LJIIL;
            if (luckyDogLocalSettings != null && (dynamicSettings = luckyDogLocalSettings.getDynamicSettings()) != null && dynamicSettings.length() != 0) {
                jSONObject = new JSONObject(dynamicSettings);
            } else {
                jSONObject = new JSONObject();
            }
            jSONObject.put(LuckyDogApiConfigManager.INSTANCE.getUserId(), this.LIZJ);
            LuckyDogLocalSettings luckyDogLocalSettings2 = this.LJIIL;
            if (luckyDogLocalSettings2 != null) {
                luckyDogLocalSettings2.setDynamicSettings(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.set1.commonsettings.im.LuckyDogDynamicSettings", "storeCache$luckydog_api_release", "java/lang/Exception", ProfileManager.VERSION);
            LuckyDogLogger.e(this.LJIJI, "exception when store cache: " + e);
        }
    }

    @Override // X.C151S
    public final void LJIIL() {
        JSONObject jSONObject;
        String strOptString;
        String dynamicSettings;
        String userId = LuckyDogApiConfigManager.INSTANCE.getUserId();
        try {
            LuckyDogLocalSettings luckyDogLocalSettings = this.LJIIL;
            if (luckyDogLocalSettings == null || (dynamicSettings = luckyDogLocalSettings.getDynamicSettings()) == null) {
                dynamicSettings = "";
            }
            jSONObject = new JSONObject(dynamicSettings).optJSONObject(userId);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.set1.commonsettings.im.LuckyDogDynamicSettings", "loadCache$luckydog_api_release", "java/lang/Exception", ProfileManager.VERSION);
            String str = this.LJIJI;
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
        if (jSONObject == null) {
            strOptString = null;
        } else {
            try {
                strOptString = jSONObject.optString("key_setting_hash");
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ug.sd.luc.api.set1.commonsettings.im.LuckyDogDynamicSettings", "loadCache$luckydog_api_release", "java/lang/Exception", ProfileManager.VERSION);
                LuckyDogLogger.e(this.LJIJI, "opt key_setting_hash fail " + e2);
            }
        }
        LuckyDogLogger.i(this.LJIJI, "loadCache hash key is" + strOptString);
        LuckyDogRainDialogUtils.INSTANCE.LJIIIIZZ();
    }

    @Override // X.C151S
    public final void LJIL(JSONObject jSONObject) {
        this.LIZJ = jSONObject;
    }

    @Override // X.C151S
    public final int LJII(JSONObject jSONObject) {
        Object objLIZLLL;
        if (jSONObject != null) {
            objLIZLLL = C471280ITj.LIZLLL("data.settings_meta.dynamic_settings_meta.version", jSONObject);
        } else {
            objLIZLLL = null;
        }
        String str = this.LJIJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("settings version = ");
        sb.append(objLIZLLL);
        LuckyDogLogger.i(str, StringBuilderCache.release(sb));
        if (objLIZLLL instanceof Integer) {
            return ((Number) objLIZLLL).intValue();
        }
        return 0;
    }

    @Override // X.C151S
    public final Call<C151X<JsonObject>> LJIJI(int i) {
        String strOptString;
        ILuckyDogCommonSettingRequestApi iLuckyDogCommonSettingRequestApi = this.LIZ;
        if (iLuckyDogCommonSettingRequestApi != null) {
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to(Scene.SCENE_SERVICE, Integer.valueOf(i));
            JSONObject jSONObject = this.LIZJ;
            if (jSONObject == null || (strOptString = jSONObject.optString("key_setting_hash")) == null) {
                strOptString = "";
            }
            pairArr[1] = TuplesKt.to("settings_hash", strOptString);
            return iLuckyDogCommonSettingRequestApi.getDynamicSettings(MapsKt__MapsKt.mapOf(pairArr));
        }
        return null;
    }

    public final void LJJIIJ(JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject;
        LuckyDogLogger.i(this.LJIJI, "updateSettings called");
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("sdk_key_LuckyDog")) == null || (jSONObject2 = jSONObjectOptJSONObject.optJSONObject("settings_config")) == null) {
            jSONObject2 = new JSONObject();
        }
        this.LJIL = jSONObject2;
        SharePrefHelper.getInstance().setPref("enable_dynamic_setting_request_fix", jSONObject2.optBoolean("enable_dynamic_setting_request_fix"));
        JSONObject jSONObject3 = this.LJIL;
        String string = null;
        if (jSONObject3 != null) {
            jSONArrayOptJSONArray = jSONObject3.optJSONArray("dynamic_setting_proxy_keys");
        } else {
            jSONArrayOptJSONArray = null;
        }
        this.LJJ = jSONArrayOptJSONArray;
        SharePrefHelper sharePrefHelper = SharePrefHelper.getInstance();
        JSONArray jSONArray = this.LJJ;
        if (jSONArray != null) {
            string = jSONArray.toString();
        }
        sharePrefHelper.setPref("dynamic_setting_proxy_keys", string);
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.util.livedata.ObserverLocal
    public final void onChange(String str) {
        String str2 = str;
        if (str2 != null) {
            if (this.LJIIIZ.getAndSet(true)) {
                String str3 = this.LJIJI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("current has a request, ignore ");
                sb.append(str2);
                LuckyDogLogger.i(str3, StringBuilderCache.release(sb));
                if (Intrinsics.areEqual(str2, "login") || Intrinsics.areEqual(str2, "bind")) {
                    LuckyDogLogger.i(this.LJIJI, "has a request, mark need compensate");
                    this.LJIIZILJ.set(true);
                    this.LJIJ = str2;
                    return;
                }
                return;
            }
            String str4 = this.LJIJI;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("scene ");
            sb2.append(str2);
            sb2.append(" cal onChange");
            LuckyDogLogger.i(str4, StringBuilderCache.release(sb2));
            ScheduledFuture<?> scheduledFuture = this.LJIIJJI;
            if (scheduledFuture != null && scheduledFuture.cancel(false)) {
                LuckyDogLogger.i(this.LJIJI, "cancel success");
                this.LJIIJ = 0;
            }
            this.LJIIJJI = null;
            C151W.LIZIZ(new ALambdaS79S2100000_41(str2, this, str2, 1));
        }
    }

    @Override // X.C151S
    public final void LJJI(JSONObject jSONObject) throws JSONException {
        if ((!(this instanceof C151V)) && jSONObject.optBoolean("no_update")) {
            LuckyDogLogger.i(this.LJIJI, "not need update upload settings log");
            return;
        }
        String pref = SharePrefHelper.getInstance().getPref("dynamic_setting_proxy_keys", "");
        if (!TextUtils.isEmpty(pref)) {
            try {
                this.LJJ = new JSONArray(pref);
                JSONObject jSONObject2 = new JSONObject();
                ArrayList arrayList = new ArrayList();
                JSONArray jSONArray = this.LJJ;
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
                            arrayList.add(str);
                            LuckyDogLogger.e(this.LJIJI, "key:" + str + "proxy json is empty");
                        }
                    }
                }
                if (!CollectionUtils.isEmpty(arrayList)) {
                    jSONObject2.putOpt("dynamic_settings_keys", arrayList.toString());
                    LuckyDogAppLog.onAppLogEvent("luckydog_settings_data", jSONObject2);
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.set1.commonsettings.im.LuckyDogDynamicSettings", "upLoadSettingsALog", "java/lang/Exception", ProfileManager.VERSION);
                String str2 = this.LJIJI;
                StringBuilder sb = new StringBuilder("syntax proxy json error");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                sb.append(Unit.INSTANCE);
                LuckyDogLogger.e(str2, sb.toString());
                return;
            }
        }
        LuckyDogLogger.e(this.LJIJI, "proxy json is empty");
    }
}
