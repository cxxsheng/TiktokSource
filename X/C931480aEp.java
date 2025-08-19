package X;

import com.bytedance.android.livesdkapi.service.XTabRoomCacheService;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.draft.model.DataTransferHelperKt;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

@ABKey("live_common_feed_model_redistribute_fix")
/* renamed from: X.0aEp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C931480aEp {
    public static final Map<String, String> LIZ = (Map) ABManager.getInstance().getValueSafely(true, "live_common_feed_model_redistribute_fix", 31744, HashMap.class, new HashMap());

    public static long LIZ(String eventPage) {
        String str;
        Intrinsics.checkNotNullParameter(eventPage, "eventPage");
        Map<String, String> map = LIZ;
        if (map != null && (str = map.get(eventPage)) != null) {
            long jLJFF = DataTransferHelperKt.LJFF(str);
            if (jLJFF > 0) {
                XTabRoomCacheService.INSTANCE.getClass();
                XTabRoomCacheService.LJIIJJI = true;
            }
            return jLJFF;
        }
        return 0L;
    }
}
