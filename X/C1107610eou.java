package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0eou, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1107610eou {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);

    public static JsonObject LIZJ(Map map) {
        if (map != null && !map.isEmpty()) {
            return GsonProtectorUtils.toJsonTree(new Gson(), map).getAsJsonObject();
        }
        return null;
    }

    public static void LJIIIIZZ(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("pendant_id", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("coin_disappear_pop_up_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.campaign.coin.CoinMobClickHelper", "com.ss.android.ugc.campaign.coin.CoinMobClickHelper", "mobDisappearPopupShowEvent", "(Ljava/lang/String;)V", "0");
    }

    public static void LIZ(JsonObject jsonObject, EventMapBuilder builder) {
        String string;
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (jsonObject == null) {
            return;
        }
        try {
            Set<String> setKeySet = jsonObject.keySet();
            if (setKeySet != null && !setKeySet.isEmpty()) {
                for (String str : setKeySet) {
                    JsonElement jsonElement = jsonObject.get(str);
                    if (jsonElement != null) {
                        string = jsonElement.toString();
                    } else {
                        string = null;
                    }
                    builder.appendParam(str, string);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.coi4", "agolfeatp", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZIZ(JsonObject jsonObject, EventMapBuilder eventMapBuilder) {
        String string;
        if (jsonObject == null) {
            return;
        }
        try {
            Set<String> setKeySet = jsonObject.keySet();
            if (setKeySet != null && !setKeySet.isEmpty()) {
                for (String str : setKeySet) {
                    try {
                        eventMapBuilder.appendParam(str, jsonObject.get(str).getAsString());
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.coi4", "aletp", "java/lang/Throwable", ProfileManager.VERSION);
                        JsonElement jsonElement = jsonObject.get(str);
                        if (jsonElement != null) {
                            string = jsonElement.toString();
                        } else {
                            string = null;
                        }
                        eventMapBuilder.appendParam(str, string);
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.coi4", "aletp", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LJII(String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("pendant_id", str);
        eventMapBuilderNewBuilder.appendParam("button", str2);
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC786540UmX.class));
        if (obj == null) {
            CampaignLogger.INSTANCE.e("CampaignServiceManager", O.C("inject not found: ", Reflection.getOrCreateKotlinClass(InterfaceC786540UmX.class).getQualifiedName()));
        }
        JsonObject jsonObject = null;
        if (!(obj instanceof InterfaceC786540UmX)) {
            obj = null;
        }
        InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
        if (interfaceC1103330ei0 != null) {
            jsonObject = (JsonObject) interfaceC1103330ei0.getValue();
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LIZ(jsonObject, eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("coin_disappear_pop_up_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.campaign.coin.CoinMobClickHelper", "com.ss.android.ugc.campaign.coin.CoinMobClickHelper", "mobDisappearPopupClickEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJIIIZ(String str, String str2) {
        C1107600eot c1107600eot;
        String strLJI;
        ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
        Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(C0UKK.class));
        if (obj == null) {
            CampaignLogger.INSTANCE.e("CampaignServiceManager", O.C("inject not found: ", Reflection.getOrCreateKotlinClass(C0UKK.class).getQualifiedName()));
        }
        JsonObject jsonObject = null;
        if (!(obj instanceof C0UKK)) {
            obj = null;
        }
        InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
        if (interfaceC1103330ei0 != null) {
            c1107600eot = (C1107600eot) interfaceC1103330ei0.getValue();
        } else {
            c1107600eot = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("task_id", str);
        if (c1107600eot != null) {
            strLJI = c1107600eot.LJI();
        } else {
            strLJI = null;
        }
        eventMapBuilderNewBuilder.appendParam("pendant_id", strLJI);
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, str2);
        Object obj2 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC786540UmX.class));
        if (obj2 == null) {
            CampaignLogger.INSTANCE.e("CampaignServiceManager", O.C("inject not found: ", Reflection.getOrCreateKotlinClass(InterfaceC786540UmX.class).getQualifiedName()));
        }
        if (!(obj2 instanceof InterfaceC786540UmX)) {
            obj2 = null;
        }
        InterfaceC1103330ei0 interfaceC1103330ei02 = (InterfaceC1103330ei0) obj2;
        if (interfaceC1103330ei02 != null) {
            jsonObject = (JsonObject) interfaceC1103330ei02.getValue();
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LIZ(jsonObject, eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("coin_share_task_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.campaign.coin.CoinMobClickHelper", "com.ss.android.ugc.campaign.coin.CoinMobClickHelper", "mobShareTaskShowIncentiveElement", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZLLL(JsonObject jsonObject, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_login", num);
        eventMapBuilderNewBuilder.appendParam("pendant_id", str);
        eventMapBuilderNewBuilder.appendParam("status", str2);
        eventMapBuilderNewBuilder.appendParam("bar_body_status", str3);
        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_CONTENT, str4);
        eventMapBuilderNewBuilder.appendParam("page", str5);
        eventMapBuilderNewBuilder.appendParam("countdown_type", "circle_countdown");
        eventMapBuilderNewBuilder.appendParam("activity_name", str6);
        eventMapBuilderNewBuilder.appendParam("task_id", str7);
        eventMapBuilderNewBuilder.appendParam("timer_status", str8);
        eventMapBuilderNewBuilder.appendParam("coin_business_type", String.valueOf(i));
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC786540UmX.class));
        if (obj == null) {
            CampaignLogger.INSTANCE.e("CampaignServiceManager", O.C("inject not found: ", Reflection.getOrCreateKotlinClass(InterfaceC786540UmX.class).getQualifiedName()));
        }
        JsonObject jsonObject2 = null;
        if (!(obj instanceof InterfaceC786540UmX)) {
            obj = null;
        }
        InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
        if (interfaceC1103330ei0 != null) {
            jsonObject2 = (JsonObject) interfaceC1103330ei0.getValue();
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LIZ(jsonObject2, eventMapBuilderNewBuilder);
        LIZIZ(jsonObject, eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("read_progress_bar_bubble_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.campaign.coin.CoinMobClickHelper", "com.ss.android.ugc.campaign.coin.CoinMobClickHelper", "mobBubbleClickEvent", "(Lcom/google/gson/JsonObject;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "0");
    }

    public static void LJ(JsonObject jsonObject, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_login", num);
        eventMapBuilderNewBuilder.appendParam("pendant_id", str);
        eventMapBuilderNewBuilder.appendParam("status", str2);
        eventMapBuilderNewBuilder.appendParam("bar_body_status", str3);
        eventMapBuilderNewBuilder.appendParam("page", str5);
        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_CONTENT, str4);
        eventMapBuilderNewBuilder.appendParam("countdown_type", "circle_countdown");
        eventMapBuilderNewBuilder.appendParam("activity_name", str6);
        eventMapBuilderNewBuilder.appendParam("task_id", str7);
        eventMapBuilderNewBuilder.appendParam("timer_status", str8);
        eventMapBuilderNewBuilder.appendParam("coin_business_type", String.valueOf(i));
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC786540UmX.class));
        if (obj == null) {
            CampaignLogger.INSTANCE.e("CampaignServiceManager", O.C("inject not found: ", Reflection.getOrCreateKotlinClass(InterfaceC786540UmX.class).getQualifiedName()));
        }
        JsonObject jsonObject2 = null;
        if (!(obj instanceof InterfaceC786540UmX)) {
            obj = null;
        }
        InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
        if (interfaceC1103330ei0 != null) {
            jsonObject2 = (JsonObject) interfaceC1103330ei0.getValue();
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LIZ(jsonObject2, eventMapBuilderNewBuilder);
        LIZIZ(jsonObject, eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("read_progress_bar_bubble_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.campaign.coin.CoinMobClickHelper", "com.ss.android.ugc.campaign.coin.CoinMobClickHelper", "mobBubbleShowEvent", "(Lcom/google/gson/JsonObject;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "0");
    }

    public static void LJIIJ(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, CoinPendantConf coinPendantConf) {
        JsonObject jsonObject;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_login", num);
        eventMapBuilderNewBuilder.appendParam("pendant_id", str);
        eventMapBuilderNewBuilder.appendParam("status", str2);
        eventMapBuilderNewBuilder.appendParam("body_status", str3);
        eventMapBuilderNewBuilder.appendParam("page", str4);
        eventMapBuilderNewBuilder.appendParam("activity_name", str5);
        eventMapBuilderNewBuilder.appendParam("task_id", str6);
        eventMapBuilderNewBuilder.appendParam("timer_status", str7);
        eventMapBuilderNewBuilder.appendParam("video_info", str8);
        eventMapBuilderNewBuilder.appendParam("widget_style", str9);
        eventMapBuilderNewBuilder.appendParam("countdown_type", "circle_countdown");
        eventMapBuilderNewBuilder.appendParam("timer_style", str10);
        eventMapBuilderNewBuilder.appendParam("is_close_user_reopen", Boolean.valueOf(LIZ.getAndSet(false)));
        eventMapBuilderNewBuilder.appendParam("show_side", str11);
        eventMapBuilderNewBuilder.appendParam("is_drag_up", str12);
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC786540UmX.class));
        if (obj == null) {
            CampaignLogger.INSTANCE.e("CampaignServiceManager", O.C("inject not found: ", Reflection.getOrCreateKotlinClass(InterfaceC786540UmX.class).getQualifiedName()));
        }
        Map<String, Object> logExtra = null;
        if (!(obj instanceof InterfaceC786540UmX)) {
            obj = null;
        }
        InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
        if (interfaceC1103330ei0 != null) {
            jsonObject = (JsonObject) interfaceC1103330ei0.getValue();
        } else {
            jsonObject = null;
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LIZ(jsonObject, eventMapBuilderNewBuilder);
        if (coinPendantConf != null) {
            logExtra = coinPendantConf.getLogExtra();
        }
        JsonObject jsonObjectLIZJ = LIZJ(logExtra);
        if (jsonObjectLIZJ != null) {
            LIZIZ(jsonObjectLIZJ, eventMapBuilderNewBuilder);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("read_progress_bar_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.campaign.coin.CoinMobClickHelper", "com.ss.android.ugc.campaign.coin.CoinMobClickHelper", "mobShowEvent", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/campaign/api/coin/bean/CoinPendantConf;)V", "0");
    }

    public static void LJFF(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i, CoinPendantConf coinPendantConf, Boolean bool, JsonObject jsonObject) {
        boolean zBooleanValue;
        JsonObject jsonObject2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_login", num);
        eventMapBuilderNewBuilder.appendParam("pendant_id", str);
        eventMapBuilderNewBuilder.appendParam("status", str2);
        eventMapBuilderNewBuilder.appendParam("body_status", str3);
        eventMapBuilderNewBuilder.appendParam("bubble", str4);
        eventMapBuilderNewBuilder.appendParam("page", str5);
        eventMapBuilderNewBuilder.appendParam("activity_name", str6);
        eventMapBuilderNewBuilder.appendParam("task_id", str7);
        eventMapBuilderNewBuilder.appendParam("timer_status", str8);
        eventMapBuilderNewBuilder.appendParam("widget_style", str9);
        eventMapBuilderNewBuilder.appendParam("countdown_type", "circle_countdown");
        eventMapBuilderNewBuilder.appendParam("timer_style", str10);
        eventMapBuilderNewBuilder.appendParam("show_side", str11);
        eventMapBuilderNewBuilder.appendParam("click_hand", str12);
        eventMapBuilderNewBuilder.appendParam("coin_business_type", String.valueOf(i));
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        eventMapBuilderNewBuilder.appendParam("is_placeholder_show", Boolean.valueOf(zBooleanValue));
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC786540UmX.class));
        if (obj == null) {
            CampaignLogger.INSTANCE.e("CampaignServiceManager", O.C("inject not found: ", Reflection.getOrCreateKotlinClass(InterfaceC786540UmX.class).getQualifiedName()));
        }
        Map<String, Object> logExtra = null;
        if (!(obj instanceof InterfaceC786540UmX)) {
            obj = null;
        }
        InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
        if (interfaceC1103330ei0 != null) {
            jsonObject2 = (JsonObject) interfaceC1103330ei0.getValue();
        } else {
            jsonObject2 = null;
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LIZ(jsonObject2, eventMapBuilderNewBuilder);
        if (coinPendantConf != null) {
            logExtra = coinPendantConf.getLogExtra();
        }
        JsonObject jsonObjectLIZJ = LIZJ(logExtra);
        if (jsonObjectLIZJ != null) {
            LIZIZ(jsonObjectLIZJ, eventMapBuilderNewBuilder);
        }
        LIZIZ(jsonObject, eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("read_progress_bar_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.campaign.coin.CoinMobClickHelper", "com.ss.android.ugc.campaign.coin.CoinMobClickHelper", "mobClickEvent", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILcom/ss/android/ugc/campaign/api/coin/bean/CoinPendantConf;Ljava/lang/Boolean;Lcom/google/gson/JsonObject;)V", "0");
    }
}
