package com.bytedance.android.live.broadcastgame.api.interactgame;

import X.C12M5;
import X.C21080117Um;
import X.C2501709kS;
import X.C289910BHu;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxCompatKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes25.dex */
public final class InteractGameLocalStatusUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ() {
        LIZJ("play_id", String.valueOf(0L));
        LIZJ("game_token", String.valueOf(0L));
        LIZJ("game_id", String.valueOf(0L));
        LIZJ("start_id", "0");
        LIZJ(Constants.APP_ID, "0");
        LIZJ("xplay_game_id", "0");
        LIZJ("live_scene", "0");
        LIZJ("xplay_room_id", "0");
        LIZJ("in_game_cast", String.valueOf(false));
    }

    public static void LIZIZ(long j) {
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        long jLongValue4;
        String str;
        Long longOrNull;
        Long longOrNull2;
        Long longOrNull3;
        Long longOrNull4;
        PluginProperty<ConcurrentHashMap<String, String>> pluginProperty = LivePluginProperties.LIVE_INTERACTIVE_GAME_STATUS;
        ConcurrentHashMap<String, String> concurrentHashMapLIZ = pluginProperty.LIZ();
        if (concurrentHashMapLIZ != null) {
            String str2 = concurrentHashMapLIZ.get("game_id");
            if (str2 != null && (longOrNull4 = StringsKt__StringNumberConversionsKt.toLongOrNull(str2)) != null) {
                jLongValue = longOrNull4.longValue();
            } else {
                jLongValue = 0;
            }
            String str3 = concurrentHashMapLIZ.get("room_id");
            if (str3 != null && (longOrNull3 = StringsKt__StringNumberConversionsKt.toLongOrNull(str3)) != null) {
                jLongValue2 = longOrNull3.longValue();
            } else {
                jLongValue2 = 0;
            }
            String str4 = concurrentHashMapLIZ.get("play_id");
            if (str4 != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(str4)) != null) {
                jLongValue3 = longOrNull2.longValue();
            } else {
                jLongValue3 = 0;
            }
            String str5 = concurrentHashMapLIZ.get("game_token");
            if (str5 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str5)) != null) {
                jLongValue4 = longOrNull.longValue();
            } else {
                jLongValue4 = 0;
            }
            ALogger.i("InteractGameLocalStatusUtils", pluginProperty.LIZ().toString());
            if (jLongValue != 0 && jLongValue2 != 0 && jLongValue3 != 0 && jLongValue2 == j) {
                Observable<C12M5<C2501709kS>> observableObserveOn = ((IInteractGameService) ServiceManager.LJIIJ(IInteractGameService.class)).notifyServerGameStop(jLongValue, j, jLongValue3, "", true, 2, jLongValue4).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
                Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
                C21080117Um c21080117UmLIZLLL = RxUtil.LIZLLL(3);
                Intrinsics.checkNotNullExpressionValue(c21080117UmLIZLLL, "rxRetryHelper(...)");
                RxCompatKt.LIZJ(observableObserveOn, c21080117UmLIZLLL).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(96), 229), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(97), 229));
                ALogger.i("InteractGameLocalStatusUtils", "send game stop to server");
                LIZJ("play_id", String.valueOf(0L));
                LIZJ("game_token", String.valueOf(0L));
                ConcurrentHashMap<String, String> concurrentHashMapLIZ2 = pluginProperty.LIZ();
                if (concurrentHashMapLIZ2 != null) {
                    str = concurrentHashMapLIZ2.get("in_game_cast");
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, "true")) {
                    UtilityKotlinExtentionsKt.LJIIZILJ(5000L, false, true, AFLambdaS312S0000000_15.get$arr$(37));
                    LIZJ("in_game_cast", String.valueOf(false));
                }
            }
        }
    }

    public static void LIZJ(String str, String str2) {
        PluginProperty<ConcurrentHashMap<String, String>> pluginProperty = LivePluginProperties.LIVE_INTERACTIVE_GAME_STATUS;
        ConcurrentHashMap<String, String> concurrentHashMapLIZ = pluginProperty.LIZ();
        if (concurrentHashMapLIZ != null) {
            concurrentHashMapLIZ.put(str, str2);
            C289910BHu.LJ(pluginProperty, concurrentHashMapLIZ);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("保存缓存 key is ");
        sb.append(str);
        sb.append(", value is ");
        sb.append(str2);
        sb.append(", properties is ");
        sb.append(pluginProperty.LIZ());
        ALogger.i("InteractGameLocalStatusUtils", StringBuilderCache.release(sb));
    }
}
