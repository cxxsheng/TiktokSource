package X;

import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;

/* renamed from: X.076i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18501076i {
    public static void LIZ(int i) {
        HashMap map = new HashMap();
        map.put(PushMessageHelper.ERROR_TYPE, String.valueOf(i));
        MiddlewareLiveLogger.inst().sendLog("livesdk_client_network_error", map, new Object[0]);
    }
}
