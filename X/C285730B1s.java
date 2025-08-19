package X;

import com.bytedance.android.livesdk.log.ILiveLogger;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B1s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C285730B1s {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(String eventName, Map map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        if (map == null) {
            map = MapsKt__MapsKt.emptyMap();
        }
        iLiveLoggerLIZLLL.sendLog(eventName, map, new Object[0]);
    }
}
