package X;

import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Plj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C658640Plj {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(String str, String dressId) {
        Intrinsics.checkNotNullParameter(dressId, "dressId");
        HashMap map = new HashMap();
        Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
        if (num != null && num.intValue() == 2) {
            if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
                map.put("user_type", "anchor");
            } else {
                map.put("user_type", "guest");
            }
        } else {
            map.put("user_type", "user");
        }
        map.put("to_user_id", str);
        map.put("decorate_type", "voice_wave");
        map.put("decorate_id", dressId);
        MiddlewareLiveLogger.inst().sendLog("livesdk_guest_head_decorate_show", map, IRoom.class);
    }
}
