package X;

import com.ss.android.common.applog.AppLog;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0mxv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1420720mxv {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZ() {
        String str;
        if (C1641000shD.LIZ()) {
            str = "https://aweme.snssdk.com";
        } else {
            str = "https://hotsoon.snssdk.com";
        }
        Map<String, String> mapM2 = ((InterfaceC1418440muF) C658270Pl8.LIZ(InterfaceC1418440muF.class)).M2(str);
        if (mapM2 == null) {
            mapM2 = new LinkedHashMap<>();
        }
        Map mutableMap = MapsKt__MapsKt.toMutableMap(mapM2);
        String sessionId = ((InterfaceC1418610muW) C658270Pl8.LIZ(InterfaceC1418610muW.class)).getSessionId();
        if (sessionId != null && !StringsKt__StringsKt.isBlank(sessionId)) {
            mutableMap.put("sessionid", sessionId);
        }
        return mutableMap;
    }

    public static Map LIZIZ() {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("iid", AppLog.getInstallId()), TuplesKt.to("did", AppLog.getServerDeviceId()), TuplesKt.to("channel", ((InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class)).getChannel()));
    }
}
