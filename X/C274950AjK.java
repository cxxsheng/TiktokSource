package X;

import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0AjK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C274950AjK {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf("*bottom_bar");

    @JvmStatic
    public static final void LIZIZ(InterfaceC275220Ajl interfaceC275220Ajl) {
        Map<String, String> map;
        String str;
        InterfaceC275220Ajl realAction;
        ILivePlatformPlayer iLivePlatformPlayerRoomPlayerContext;
        ILivePlayerClient iLivePlayerClientPlayer;
        IPlayerLogger iPlayerLoggerLogger;
        InterfaceC903910ZRi interfaceC903910ZRiAppLog;
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        if (filter != null && (map = filter.getMap()) != null && (str = map.get("action_type")) != null && str.length() > 0 && interfaceC275220Ajl != null && (realAction = interfaceC275220Ajl.getRealAction()) != null && (iLivePlatformPlayerRoomPlayerContext = realAction.roomPlayerContext()) != null && (iLivePlayerClientPlayer = iLivePlatformPlayerRoomPlayerContext.player()) != null && (iPlayerLoggerLogger = iLivePlayerClientPlayer.logger()) != null && (interfaceC903910ZRiAppLog = iPlayerLoggerLogger.appLog()) != null) {
            interfaceC903910ZRiAppLog.LJIIIZ("action_type", str);
        }
    }

    @JvmStatic
    public static final boolean LIZ(String str, String str2) {
        if (str != null && str2 != null) {
            for (String str3 : LIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append('_');
                sb.append(str2);
                if (Intrinsics.areEqual(str3, StringBuilderCache.release(sb)) || (StringsKt__StringsJVMKt.endsWith$default(str3, "*", false, 2, null) && StringsKt__StringsJVMKt.startsWith$default(str3, str, false, 2, null))) {
                    return true;
                }
                if (StringsKt__StringsJVMKt.startsWith$default(str3, "*", false, 2, null) && StringsKt__StringsJVMKt.endsWith$default(str3, str2, false, 2, null)) {
                    return true;
                }
            }
        }
        return false;
    }
}
