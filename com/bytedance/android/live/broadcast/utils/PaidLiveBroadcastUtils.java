package com.bytedance.android.live.broadcast.utils;

import X.InterfaceC1485280oe3;
import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.LIVE_PAID_LIVE_TEMP_WATCH_CONFIG;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes25.dex */
public final class PaidLiveBroadcastUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(31));

    @JvmStatic
    public static final boolean LIZIZ() {
        Boolean bool = (Boolean) LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(bool, "<get-enableTryTimeSelect>(...)");
        return bool.booleanValue();
    }

    public static boolean LIZ(List list) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                List<RoomCreateInfo.ConfigItem> list2 = ((RoomCreateInfo.GroupConfig) it.next()).b;
                if (list2 != null) {
                    for (RoomCreateInfo.ConfigItem configItem : list2) {
                        if (Intrinsics.areEqual(configItem.a, "PAID_LIVE")) {
                            return true;
                        }
                        List<RoomCreateInfo.GroupConfig> list3 = configItem.n;
                        if (list3 != null && !list3.isEmpty() && LIZ(configItem.n)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static int LIZJ(Context context) {
        String idString;
        Integer intOrNull;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUser currentUser;
        long jLIZIZ = LIVE_PAID_LIVE_TEMP_WATCH_CONFIG.INSTANCE.getValue().LIZIZ();
        if (!LIZIZ()) {
            return (int) jLIZIZ;
        }
        if (context == null) {
            return (int) jLIZIZ;
        }
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "js_kv_methods_20191113", 0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("live_show_trytime_last_select");
        sb.append('_');
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && (currentUser = interfaceC1485280oe3User.getCurrentUser()) != null) {
            idString = currentUser.getIdString();
        } else {
            idString = null;
        }
        sb.append(idString);
        String string = sharedPreferences.getString(StringBuilderCache.release(sb), null);
        if (string != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(string)) != null) {
            return intOrNull.intValue();
        }
        return (int) jLIZIZ;
    }

    @JvmStatic
    public static final boolean LIZLLL(Pair<? extends LiveMode, ? extends List<RoomCreateInfo.ConfigItem>> pair) {
        List<RoomCreateInfo.ConfigItem> second;
        if (pair == null || (second = pair.getSecond()) == null || !(!second.isEmpty()) || (pair.getFirst() != LiveMode.AUDIO && pair.getFirst() != LiveMode.SCREEN_RECORD)) {
            return true;
        }
        List<RoomCreateInfo.ConfigItem> second2 = pair.getSecond();
        if (second2 != null) {
            for (RoomCreateInfo.ConfigItem configItem : second2) {
                if (Intrinsics.areEqual(configItem.a, "PAID_LIVE")) {
                    return true;
                }
                List<RoomCreateInfo.GroupConfig> list = configItem.n;
                if (list != null && !list.isEmpty() && LIZ(configItem.n)) {
                    return true;
                }
            }
        }
        return false;
    }
}
