package X;

import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aBq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C929630aBq {
    public static void LIZ(int i, String errorMessag) {
        Intrinsics.checkNotNullParameter(errorMessag, "errorMessag");
        HashMap map = new HashMap();
        map.put("error_code", String.valueOf(i));
        map.put(PushMessageHelper.ERROR_MESSAGE, errorMessag);
        MiddlewareLiveLogger.inst().sendLog("livesdk_client_finish_load_failed", map, IRoom.class, new C274780Aj3());
    }
}
