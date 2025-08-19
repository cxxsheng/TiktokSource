package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.scene.Scene;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings;
import com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.api.ILuckyDogCommonSettingRequestApi;
import com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.utils.PollingSettingsDataUtils;
import com.bytedance.ug.sdk.luckydog.api.time.TimeManager;
import com.bytedance.ug.sdk.luckydog.service.model.PollSettingsModel;
import com.google.gson.JsonObject;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS79S2100000_41;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.151V, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C151V extends C151S {
    public String LJIJI = "";
    public final AtomicBoolean LJIJJ = new AtomicBoolean(true);
    public final String LJIJJLI = "LuckyDogPollingSettings";
    public final ILuckyDogCommonSettingsService.Channel LJIL = ILuckyDogCommonSettingsService.Channel.POLL;

    @Override // X.C151S
    public final boolean LJ() {
        return false;
    }

    @Override // X.C151S
    public final ILuckyDogCommonSettingsService.Channel LJFF() {
        return this.LJIL;
    }

    @Override // X.C151S
    public final String LJIIJJI() {
        return this.LJIJJLI;
    }

    @Override // X.C151S
    public final boolean LIZLLL() {
        return this.LJIJJ.get();
    }

    @Override // X.C151S
    public final boolean LIZ() {
        long jLongValue;
        Long l;
        Long l2;
        C151U c151u = C151N.LIZ;
        ILuckyDogCommonSettingsService.Channel channel = ILuckyDogCommonSettingsService.Channel.STATIC;
        C151S c151sLIZIZ = C151N.LIZIZ(channel);
        long jLongValue2 = -1;
        if (c151sLIZIZ != null && (l2 = (Long) c151sLIZIZ.LJIIIIZZ(Long.TYPE, "data.settings_meta.polling_settings_meta.start_time_ms")) != null) {
            jLongValue = l2.longValue();
        } else {
            jLongValue = -1;
        }
        C151S c151sLIZIZ2 = C151N.LIZIZ(channel);
        if (c151sLIZIZ2 != null && (l = (Long) c151sLIZIZ2.LJIIIIZZ(Long.TYPE, "data.settings_meta.polling_settings_meta.end_time_ms")) != null) {
            jLongValue2 = l.longValue();
        }
        String str = this.LJIJJLI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canRequestNow pollStartTime = ");
        sb.append(jLongValue);
        sb.append(", pollEndTime = ");
        sb.append(jLongValue2);
        LuckyDogLogger.i(str, StringBuilderCache.release(sb));
        if (super.LIZ()) {
            TimeManager timeManagerInst = TimeManager.inst();
            Intrinsics.checkExpressionValueIsNotNull(timeManagerInst, "TimeManager.inst()");
            long currentTimeStamp = timeManagerInst.getCurrentTimeStamp();
            if (jLongValue <= currentTimeStamp && jLongValue2 >= currentTimeStamp) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.C151S
    public final long LJI() {
        long jLongValue;
        C151S c151sLIZIZ;
        Long l;
        C151U c151u = C151N.LIZ;
        C151S c151sLIZIZ2 = C151N.LIZIZ(ILuckyDogCommonSettingsService.Channel.STATIC);
        if (c151sLIZIZ2 != null && (l = (Long) c151sLIZIZ2.LJIIIIZZ(Long.TYPE, "data.settings_meta.polling_settings_meta.polling_interval")) != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 30;
        }
        long j = jLongValue * 1000;
        LuckyDogLocalSettings luckyDogLocalSettings = this.LJIIL;
        Long lValueOf = null;
        if (luckyDogLocalSettings != null && luckyDogLocalSettings.getPollSettings() != null && (c151sLIZIZ = C151N.LIZIZ(ILuckyDogCommonSettingsService.Channel.POLL)) != null && (lValueOf = (Long) c151sLIZIZ.LJIIIIZZ(Long.TYPE, "data.meta.polling_interval")) != null) {
            lValueOf = Long.valueOf(lValueOf.longValue() * 1000);
        }
        String str = this.LJIJJLI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pollingInterval = ");
        sb.append(lValueOf);
        sb.append(", staticPollingInterval = ");
        sb.append(j);
        LuckyDogLogger.i(str, StringBuilderCache.release(sb));
        if (lValueOf != null) {
            return lValueOf.longValue();
        }
        return j;
    }

    @Override // X.C151S
    public final void LJJ() throws JSONException {
        JSONObject jSONObject;
        boolean z;
        String pollSettings;
        JSONObject jSONObject2;
        String pollSettings2;
        try {
            JSONObject jSONObject3 = this.LIZJ;
            if (jSONObject3 == null || (jSONObject = jSONObject3.optJSONObject("data")) == null) {
                jSONObject = new JSONObject();
            }
            LuckyDogLocalSettings luckyDogLocalSettings = this.LJIIL;
            if (luckyDogLocalSettings != null) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("dg");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                luckyDogLocalSettings.setPollSettingsDg(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject));
            }
            String userId = LuckyDogApiConfigManager.INSTANCE.getUserId();
            PollingSettingsDataUtils pollingSettingsDataUtils = PollingSettingsDataUtils.INSTANCE;
            pollingSettingsDataUtils.getClass();
            if (PollingSettingsDataUtils.LIZJ.get() != 1) {
                z = false;
            } else {
                z = true;
            }
            String pollSettings3 = null;
            if (!z) {
                LuckyDogLocalSettings luckyDogLocalSettings2 = this.LJIIL;
                if (luckyDogLocalSettings2 != null) {
                    pollSettings2 = luckyDogLocalSettings2.getPollSettings();
                } else {
                    pollSettings2 = null;
                }
                if (PollingSettingsDataUtils.LIZ(userId, pollSettings2, this.LIZJ)) {
                    this.LJIJJ.set(false);
                    ConcurrentHashMap<String, PollSettingsModel> concurrentHashMap = PollingSettingsDataUtils.LIZ;
                    if (!concurrentHashMap.containsKey(userId) || concurrentHashMap.get(userId) == null) {
                        pollingSettingsDataUtils.LJFF(userId, this.LIZJ);
                        pollingSettingsDataUtils.LJI(userId);
                    }
                    LuckyDogLogger.i(this.LJIJJLI, "polling settings not change");
                    return;
                }
            }
            LuckyDogLocalSettings luckyDogLocalSettings3 = this.LJIIL;
            if (luckyDogLocalSettings3 != null) {
                pollSettings = luckyDogLocalSettings3.getPollSettings();
            } else {
                pollSettings = null;
            }
            this.LJIJI = pollSettings;
            if (pollSettings != null && pollSettings.length() != 0) {
                jSONObject2 = new JSONObject(this.LJIJI);
            } else {
                jSONObject2 = new JSONObject();
            }
            jSONObject2.put(userId, this.LIZJ);
            LuckyDogLocalSettings luckyDogLocalSettings4 = this.LJIIL;
            if (luckyDogLocalSettings4 != null) {
                luckyDogLocalSettings4.setPollSettings(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            }
            LuckyDogLocalSettings luckyDogLocalSettings5 = this.LJIIL;
            if (luckyDogLocalSettings5 != null) {
                pollSettings3 = luckyDogLocalSettings5.getPollSettings();
            }
            this.LJIJI = pollSettings3;
            pollingSettingsDataUtils.LJFF(userId, this.LIZJ);
            pollingSettingsDataUtils.LJI(userId);
            this.LJIJJ.set(true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.set1.commonsettings.im.LuckyDogPollingSettings", "storeCache$luckydog_api_release", "java/lang/Exception", ProfileManager.VERSION);
            LuckyDogLogger.e(this.LJIJJLI, "exception when store cache: " + e);
        }
    }

    @Override // X.C151S
    public final void LJIIL() throws JSONException {
        JSONObject jSONObject;
        String pollSettings;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        String pollSettingsDg;
        String pollSettingsDg2;
        String pollSettings2;
        String userId = LuckyDogApiConfigManager.INSTANCE.getUserId();
        try {
            LuckyDogLocalSettings luckyDogLocalSettings = this.LJIIL;
            if (luckyDogLocalSettings == null || (pollSettings2 = luckyDogLocalSettings.getPollSettings()) == null) {
                pollSettings2 = "";
            }
            jSONObject = new JSONObject(pollSettings2).optJSONObject(userId);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.set1.commonsettings.im.LuckyDogPollingSettings", "loadCache$luckydog_api_release", "java/lang/Exception", ProfileManager.VERSION);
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
        LuckyDogLocalSettings luckyDogLocalSettings2 = this.LJIIL;
        String pollSettings3 = null;
        if (luckyDogLocalSettings2 != null && (pollSettings = luckyDogLocalSettings2.getPollSettings()) != null && pollSettings.length() != 0) {
            try {
                LuckyDogLocalSettings luckyDogLocalSettings3 = this.LJIIL;
                if (luckyDogLocalSettings3 != null && (pollSettingsDg = luckyDogLocalSettings3.getPollSettingsDg()) != null && pollSettingsDg.length() != 0) {
                    LuckyDogLocalSettings luckyDogLocalSettings4 = this.LJIIL;
                    if (luckyDogLocalSettings4 != null) {
                        pollSettingsDg2 = luckyDogLocalSettings4.getPollSettingsDg();
                    } else {
                        pollSettingsDg2 = null;
                    }
                    jSONObject2 = new JSONObject(pollSettingsDg2);
                } else {
                    jSONObject2 = new JSONObject();
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ug.sd.luc.api.set1.commonsettings.im.LuckyDogPollingSettings", "updateDg", "java/lang/Exception", ProfileManager.VERSION);
                LuckyDogLogger.e(this.LJIJJLI, "load cache pollSettingsDg fail " + e2);
                jSONObject2 = new JSONObject();
            }
            JSONObject jSONObject5 = this.LIZJ;
            if (jSONObject5 == null || (jSONObject3 = jSONObject5.optJSONObject("data")) == null) {
                jSONObject3 = new JSONObject();
            }
            jSONObject3.put("dg", jSONObject2);
            JSONObject jSONObject6 = this.LIZJ;
            if (jSONObject6 != null) {
                jSONObject6.put("data", jSONObject3);
            }
            LuckyDogLocalSettings luckyDogLocalSettings5 = this.LJIIL;
            if (luckyDogLocalSettings5 != null) {
                pollSettings3 = luckyDogLocalSettings5.getPollSettings();
            }
            this.LJIJI = pollSettings3;
            String userId2 = LuckyDogApiConfigManager.INSTANCE.getUserId();
            try {
                String str2 = this.LJIJI;
                if (str2 != null && str2.length() != 0) {
                    jSONObject4 = new JSONObject(this.LJIJI);
                } else {
                    jSONObject4 = new JSONObject();
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.ug.sd.luc.api.set1.commonsettings.im.LuckyDogPollingSettings", "updateDg", "java/lang/Exception", ProfileManager.VERSION);
                LuckyDogLogger.e(this.LJIJJLI, "load cache originData fail " + e3);
                jSONObject4 = new JSONObject();
            }
            jSONObject4.put(userId2, this.LIZJ);
            LuckyDogLocalSettings luckyDogLocalSettings6 = this.LJIIL;
            if (luckyDogLocalSettings6 != null) {
                luckyDogLocalSettings6.setPollSettings(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4));
            }
        } else {
            LuckyDogLogger.i(this.LJIJJLI, "updateDg cache is null, return");
        }
        PollingSettingsDataUtils pollingSettingsDataUtils = PollingSettingsDataUtils.INSTANCE;
        pollingSettingsDataUtils.LJFF(userId, this.LIZJ);
        pollingSettingsDataUtils.LJI(userId);
    }

    @Override // X.C151S
    public final void LJIL(JSONObject jSONObject) {
        this.LIZJ = jSONObject;
    }

    @Override // X.C151S
    public final Call<C151X<JsonObject>> LJIJI(int i) {
        ILuckyDogCommonSettingRequestApi iLuckyDogCommonSettingRequestApi = this.LIZIZ;
        if (iLuckyDogCommonSettingRequestApi != null) {
            return iLuckyDogCommonSettingRequestApi.getPollingSettings(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Scene.SCENE_SERVICE, Integer.valueOf(i))));
        }
        return null;
    }

    @Override // X.C151S
    public final int LJII(JSONObject jSONObject) {
        Object objLIZLLL;
        Object objLIZLLL2 = null;
        if (jSONObject != null) {
            objLIZLLL2 = C471280ITj.LIZLLL("data.settings_meta.polling_settings_meta.version", jSONObject);
        }
        LuckyDogLocalSettings luckyDogLocalSettings = this.LJIIL;
        if (luckyDogLocalSettings != null && luckyDogLocalSettings.getPollSettings() != null && ((jSONObject != null && (objLIZLLL = C471280ITj.LIZLLL("data.meta.version", jSONObject)) != null) || (objLIZLLL = objLIZLLL2) != null)) {
            objLIZLLL2 = objLIZLLL;
        }
        String str = this.LJIJJLI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("settings version = ");
        sb.append(objLIZLLL2);
        LuckyDogLogger.i(str, StringBuilderCache.release(sb));
        if (objLIZLLL2 instanceof Integer) {
            return ((Number) objLIZLLL2).intValue();
        }
        return 0;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.util.livedata.ObserverLocal
    public final void onChange(String str) {
        String str2 = str;
        String str3 = this.LJIJJLI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onChange ");
        sb.append(str2);
        LuckyDogLogger.i(str3, StringBuilderCache.release(sb));
        if (str2 != null) {
            if (this.LJIIIZ.getAndSet(true)) {
                String str4 = this.LJIJJLI;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("current has a request, ignore ");
                sb2.append(str2);
                LuckyDogLogger.i(str4, StringBuilderCache.release(sb2));
                if (Intrinsics.areEqual(str2, "login") || Intrinsics.areEqual(str2, "bind")) {
                    LuckyDogLogger.i(this.LJIJJLI, "has a request, mark need compensate");
                    this.LJIIZILJ.set(true);
                    this.LJIJ = str2;
                    return;
                }
                return;
            }
            String str5 = this.LJIJJLI;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("scene ");
            sb3.append(str2);
            sb3.append(" cal onChange");
            LuckyDogLogger.i(str5, StringBuilderCache.release(sb3));
            ScheduledFuture<?> scheduledFuture = this.LJIIJJI;
            if (scheduledFuture != null && scheduledFuture.cancel(false)) {
                LuckyDogLogger.i(this.LJIJJLI, "cancel success");
                this.LJIIJ = 0;
            }
            this.LJIIJJI = null;
            C151W.LIZIZ(new ALambdaS79S2100000_41(str2, this, str2, 2));
        }
    }
}
