package com.bytedance.android.live.core.setting;

import X.C1637570sbg;
import X.C914890Zo4;
import X.C936970aNg;
import X.C937090aNs;
import X.C937760aOx;
import X.C937820aP3;
import X.C937900aPB;
import X.C937920aPD;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC937930aPE;
import Y.ACallableS117S0200000_22;
import Y.ACallableS409S0100000_22;
import Y.AConsumerS109S0100000_22;
import Y.AConsumerS184S0000000_22;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.setting.v2.update.SettingIncStrategy;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.init.LiveInitAssistant;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class TTLiveSettingUtil {
    public static Disposable settingLiteRequestDisposable;

    public static /* synthetic */ void lambda$updateSettingsV2FromFrontier$4(Boolean bool) {
    }

    public static void setLocalTest(boolean z) {
    }

    public static Map<String, String> getSettingExtraParams() {
        String str;
        String str2;
        if (LiveFlavorUtils.isDouyin) {
            return C937900aPB.LIZIZ();
        }
        HashMap map = new HashMap(C937900aPB.LIZIZ());
        boolean zLIZ = PadConfigUtils.LIZ();
        if (zLIZ) {
            str = "true";
        } else {
            str = "false";
        }
        map.put("is_pad", str);
        if (zLIZ) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        map.put("is_android_pad", str2);
        return map;
    }

    public static /* synthetic */ void lambda$requestLite$7(Throwable th) {
        if (th != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("request lite error: ");
            sb.append(th.getMessage());
            C937920aPD.LIZ(StringBuilderCache.release(sb));
            return;
        }
        C937920aPD.LIZ("request lite error: unknown");
    }

    public static /* synthetic */ void lambda$updateSettingsV2FromFrontier$5(Throwable th) {
        C936970aNg.LIZ("updateSettingsV2FromFrontier failed", th);
        C937820aP3.LIZ(1, "incr", "frontier", 0L, 0, 0, "update数据");
    }

    public static /* synthetic */ void lambda$updateSettingsV2$2(Throwable th) {
        C936970aNg.LIZ("update_annie_failed", th);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update数据");
        sb.append(th.getCause());
        C937820aP3.LIZ(1, "incr", "clod", 0L, 0, 0, StringBuilderCache.release(sb));
    }

    public static void requestLite(Map<String, String> map) {
        Disposable disposable = settingLiteRequestDisposable;
        if (disposable != null) {
            disposable.dispose();
            settingLiteRequestDisposable = null;
        }
        Observable<C941030aUE<JsonObject>> observable = ((ISettingApi) LiveClient.get().getService(ISettingApi.class)).settingLite(C937900aPB.LIZIZ(), map);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        settingLiteRequestDisposable = observable.compose(new C945080aal()).subscribe(new AConsumerS184S0000000_22(3), new AConsumerS184S0000000_22(4));
    }

    public static void updateSettingsV2FromFrontier(JsonObject jsonObject) {
        Observable.fromCallable(new ACallableS409S0100000_22(jsonObject, 3)).subscribeOn(Schedulers.io()).subscribe(new AConsumerS184S0000000_22(0), new AConsumerS184S0000000_22(1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void lambda$requestLite$6(C941030aUE c941030aUE) {
        boolean zInLivingRoom;
        if (c941030aUE.statusCode == 0) {
            JsonObject jsonObject = (JsonObject) c941030aUE.data;
            String logId = c941030aUE.logId;
            Intrinsics.checkNotNullParameter(logId, "logId");
            if (jsonObject != null) {
                if (jsonObject.has("_setting_extra")) {
                    try {
                        JsonElement jsonElement = jsonObject.get("_setting_extra");
                        if (jsonElement != null) {
                            JsonObject asJsonObject = jsonElement.getAsJsonObject();
                            if (!TextUtils.isEmpty(logId)) {
                                asJsonObject.addProperty("log_id", logId);
                            }
                        }
                    } catch (IllegalStateException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.co.set.pus35", "pre27", "java/lang/IllegalStateException", ProfileManager.VERSION);
                    }
                }
                ILiveRoomService iLiveRoomService = (ILiveRoomService) ServiceManager.getService(ILiveRoomService.class);
                if (iLiveRoomService != null) {
                    zInLivingRoom = iLiveRoomService.inLivingRoom();
                } else {
                    zInLivingRoom = false;
                }
                if (!new SSettingKey<Boolean>() { // from class: X.0Oo5
                    {
                        Boolean bool = Boolean.FALSE;
                    }
                }.getValue().booleanValue() && zInLivingRoom) {
                    PushSettingUpdater.LIZ = jsonObject;
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("direct update setting lite, in living room: ");
                sb.append(zInLivingRoom);
                C937920aPD.LIZ(StringBuilderCache.release(sb));
                updateSettingsV2FromFrontier(jsonObject);
            }
        }
    }

    public static Boolean lambda$updateSettingsV2FromFrontier$3(JsonObject jsonObject) {
        JsonObject asJsonObject;
        JsonElement jsonElement = jsonObject.get("_setting_extra");
        if (jsonElement != null && jsonElement.isJsonObject() && (asJsonObject = jsonElement.getAsJsonObject()) != null && asJsonObject.has("setting_update_mode") && TextUtils.equals("incr", asJsonObject.get("setting_update_mode").getAsString())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update setting v2 from frontier, setting extra: ");
            sb.append(jsonElement);
            C937920aPD.LIZ(StringBuilderCache.release(sb));
            JsonObject asJsonObject2 = jsonElement.getAsJsonObject();
            C937760aOx c937760aOx = SettingIncStrategy.LIZ;
            boolean zLIZIZ = SettingIncStrategy.LIZIZ(SettingIncStrategy.IncScene.FRONTIER, jsonObject, asJsonObject2);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("update setting v2, result: ");
            sb2.append(zLIZIZ);
            sb2.append(" thread = ");
            sb2.append(ThreadMethodProxy.currentThread().getId());
            C937920aPD.LIZ(StringBuilderCache.release(sb2));
            if (zLIZIZ) {
                C937900aPB.LIZJ(asJsonObject2);
                PushSettingUpdater.LIZ(asJsonObject2, "lite");
            }
            return Boolean.valueOf(zLIZIZ);
        }
        return Boolean.FALSE;
    }

    public static /* synthetic */ void lambda$updateSettingsV2$1(Context context, JsonObject jsonObject) {
        ((InterfaceC937930aPE) Annie.LJIIIZ(InterfaceC937930aPE.class, "webcast")).LLIIIL(context, jsonObject);
    }

    public static JsonObject lambda$updateSettingsV2$0(JsonObject jsonObject, JsonObject jsonObject2) {
        C937920aPD.LIZ("update setting v2 from cold launch");
        C937760aOx c937760aOx = SettingIncStrategy.LIZ;
        boolean zLIZIZ = SettingIncStrategy.LIZIZ(SettingIncStrategy.IncScene.COLD_LAUNCH, jsonObject, jsonObject2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update setting v2, result: ");
        sb.append(zLIZIZ);
        sb.append(" thread = ");
        sb.append(ThreadMethodProxy.currentThread().getId());
        C937920aPD.LIZ(StringBuilderCache.release(sb));
        C937900aPB.LIZJ(jsonObject2);
        PushSettingUpdater.LIZ(jsonObject2, "cold_launch");
        C937920aPD.LIZ("update annie setting");
        C914890Zo4.LIZIZ();
        return (JsonObject) GsonProtectorUtils.fromJson(GsonHelper.get(), GsonProtectorUtils.toJson(GsonHelper.get(), SettingIncStrategy.LIZ.LIZ.LIZ.LJFF()), JsonObject.class);
    }

    public static void updateSettings(Context context, JsonObject jsonObject) {
        if (context != null && jsonObject != null) {
            JsonElement jsonElement = jsonObject.get("setting_degrade_flag");
            if (jsonElement != null) {
                try {
                    if (jsonElement.isJsonPrimitive()) {
                        if (jsonElement.getAsInt() == 1) {
                            return;
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.co.set.ttl6", "uset1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            JsonElement jsonElement2 = jsonObject.get("_setting_extra");
            if (jsonElement2 != null && jsonElement2.isJsonObject()) {
                if (!TextUtils.isEmpty("update setting v2")) {
                    C937090aNs.LIZJ("SettingGuard", "update setting v2");
                }
                C937900aPB.LIZIZ = System.currentTimeMillis();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("set setting sdk version: ");
                sb.append("v2");
                C937920aPD.LIZ(StringBuilderCache.release(sb));
                updateSettingsV2(context, jsonObject, jsonElement2.getAsJsonObject());
                return;
            }
            return;
        }
        C936970aNg.LIZ("updateSettings; context or setting is empty", null);
    }

    public static void copySetingToOuter(SharedPreferences.Editor editor, JsonObject jsonObject) {
        if (editor != null && jsonObject != null) {
            if (jsonObject.get("live_fresco_config_key") != null) {
                editor.putString("live_fresco_config_key", jsonObject.get("live_fresco_config_key").toString());
            } else {
                editor.remove("live_fresco_config_key");
            }
            if (jsonObject.get("live_fresco_webp_frame_align_opt") != null) {
                editor.putInt("live_fresco_webp_frame_align_opt", jsonObject.get("live_fresco_webp_frame_align_opt").getAsInt());
            } else {
                editor.remove("live_fresco_webp_frame_align_opt");
            }
            if (jsonObject.get("live_sdk_init_duration_opt_v2") != null) {
                editor.putString("live_sdk_init_duration_opt_v2", jsonObject.get("live_sdk_init_duration_opt_v2").toString());
            } else {
                editor.remove("live_sdk_init_duration_opt_v2");
            }
            if (jsonObject.get("live_equal_talk_room_top_margin_ratio") != null) {
                editor.putFloat("live_equal_talk_room_top_margin_ratio", jsonObject.get("live_equal_talk_room_top_margin_ratio").getAsFloat());
            } else {
                editor.remove("live_equal_talk_room_top_margin_ratio");
            }
            if (jsonObject.get("webcast_monitor_config") != null) {
                editor.putString("webcast_monitor_config", jsonObject.get("webcast_monitor_config").toString());
            } else {
                editor.remove("webcast_monitor_config");
            }
            if (jsonObject.get("live_webview_use_monitor") != null) {
                editor.putBoolean("live_webview_use_monitor", jsonObject.get("live_webview_use_monitor").getAsBoolean());
            } else {
                editor.remove("live_webview_use_monitor");
            }
            if (jsonObject.get("tt_live_webview_monitor_config_slardar_android") != null) {
                editor.putString("tt_live_webview_monitor_config_slardar_android", jsonObject.get("tt_live_webview_monitor_config_slardar_android").toString());
            } else {
                editor.remove("tt_live_webview_monitor_config_slardar_android");
            }
            if (jsonObject.get("cj_schema_risk_info_hosts") != null) {
                editor.putString("cj_schema_risk_info_hosts", jsonObject.get("cj_schema_risk_info_hosts").toString());
            } else {
                editor.remove("cj_schema_risk_info_hosts");
            }
            if (jsonObject.get("live_performance_setting") != null) {
                editor.putString("live_performance_setting", jsonObject.get("live_performance_setting").toString());
            } else {
                editor.remove("live_performance_setting");
            }
            if (jsonObject.get("live_performance_resource_config") != null) {
                editor.putString("live_performance_resource_config", jsonObject.get("live_performance_resource_config").toString());
            } else {
                editor.remove("live_performance_resource_config");
            }
            if (jsonObject.get("ttlive_pad_setting_mock") != null) {
                editor.putInt("ttlive_pad_setting_mock", jsonObject.get("ttlive_pad_setting_mock").getAsInt());
            } else {
                editor.remove("ttlive_pad_setting_mock");
            }
            if (jsonObject.get("ttlive_pad_opt_disable_control") != null) {
                editor.putBoolean("ttlive_pad_opt_disable_control", jsonObject.get("ttlive_pad_opt_disable_control").getAsBoolean());
            } else {
                editor.remove("ttlive_pad_opt_disable_control");
            }
            if (jsonObject.get("live_gift_panel_style") != null) {
                editor.putInt("live_gift_panel_style", jsonObject.get("live_gift_panel_style").getAsInt());
            } else {
                editor.remove("live_gift_panel_style");
            }
            if (jsonObject.get("enable_record_download_info") != null) {
                editor.putBoolean("enable_record_download_info", jsonObject.get("enable_record_download_info").getAsBoolean());
            } else {
                editor.remove("enable_record_download_info");
            }
            if (jsonObject.get("live_enable_pull_stream_so_plugin") != null) {
                editor.putBoolean("live_enable_pull_stream_so_plugin", jsonObject.get("live_enable_pull_stream_so_plugin").getAsBoolean());
            } else {
                editor.remove("live_enable_pull_stream_so_plugin");
            }
            if (jsonObject.get("live_enable_download_bmf_so_plugin") != null) {
                editor.putBoolean("live_enable_download_bmf_so_plugin", jsonObject.get("live_enable_download_bmf_so_plugin").getAsBoolean());
            } else {
                editor.remove("live_enable_download_bmf_so_plugin");
            }
            if (jsonObject.get("live_skin_pull_times_every_day") != null) {
                editor.putInt("live_skin_pull_times_every_day", jsonObject.get("live_skin_pull_times_every_day").getAsInt());
            } else {
                editor.remove("live_skin_pull_times_every_day");
            }
            if (jsonObject.get("live_ai_config") != null) {
                editor.putString("live_ai_config", jsonObject.get("live_ai_config").toString());
            } else {
                editor.remove("live_ai_config");
            }
            if (jsonObject.get("live_feature_config") != null) {
                editor.putString("live_feature_config", jsonObject.get("live_feature_config").toString());
            } else {
                editor.remove("live_feature_config");
            }
            if (jsonObject.get("live_enable_setting_monitor") != null) {
                editor.putBoolean("live_enable_setting_monitor", jsonObject.get("live_enable_setting_monitor").getAsBoolean());
            } else {
                editor.remove("live_enable_setting_monitor");
            }
            if (jsonObject.get("live_logsdk_config") != null) {
                editor.putString("live_logsdk_config", jsonObject.get("live_logsdk_config").toString());
            } else {
                editor.remove("live_logsdk_config");
            }
            if (jsonObject.get("live_log_sdk_spm_black_list") != null) {
                editor.putString("live_log_sdk_spm_black_list", jsonObject.get("live_log_sdk_spm_black_list").toString());
            } else {
                editor.remove("live_log_sdk_spm_black_list");
            }
            if (jsonObject.get("live_io_pre_start") != null) {
                editor.putBoolean("live_io_pre_start", jsonObject.get("live_io_pre_start").getAsBoolean());
            } else {
                editor.remove("live_io_pre_start");
            }
            if (jsonObject.get("live_enable_host_reflect_opt") != null) {
                editor.putBoolean("live_enable_host_reflect_opt", jsonObject.get("live_enable_host_reflect_opt").getAsBoolean());
            } else {
                editor.remove("live_enable_host_reflect_opt");
            }
            if (jsonObject.get("live_audio_and_video_privacy_config") != null) {
                editor.putString("live_audio_and_video_privacy_config", jsonObject.get("live_audio_and_video_privacy_config").toString());
            } else {
                editor.remove("live_audio_and_video_privacy_config");
            }
            if (jsonObject.get("live_stream_strategy_sdk_enable") != null) {
                editor.putInt("live_stream_strategy_sdk_enable", jsonObject.get("live_stream_strategy_sdk_enable").getAsInt());
            } else {
                editor.remove("live_stream_strategy_sdk_enable");
            }
            if (jsonObject.get("live_lite_enable_plugin_env_load") != null) {
                editor.putBoolean("live_lite_enable_plugin_env_load", jsonObject.get("live_lite_enable_plugin_env_load").getAsBoolean());
            } else {
                editor.remove("live_lite_enable_plugin_env_load");
            }
        }
    }

    public static void updateSettingsV2(Context context, JsonObject jsonObject, JsonObject jsonObject2) {
        LiveInitAssistant liveInitAssistant = LiveInitAssistant.INSTANCE;
        if (!liveInitAssistant.isInitFinish()) {
            liveInitAssistant.markInfo("update_setting_in_init", "true");
        }
        if (new SettingKey<Boolean>() { // from class: X.080x
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            Observable.fromCallable(new ACallableS117S0200000_22(jsonObject, jsonObject2, 2)).subscribeOn(Schedulers.io()).subscribe(new AConsumerS109S0100000_22(context, 7), new AConsumerS184S0000000_22(5));
        } else {
            Observable.fromCallable(new ACallableS117S0200000_22(jsonObject, jsonObject2, 1)).subscribeOn(Schedulers.io()).subscribe(new AConsumerS109S0100000_22(context, 6), new AConsumerS184S0000000_22(2));
        }
    }
}
