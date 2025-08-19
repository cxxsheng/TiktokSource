package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.im.core.model.Message;
import com.im.infra.utils.IMExtKt;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0K4T, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0K4T {
    public static final ConcurrentHashMap<Long, String> LIZ = new ConcurrentHashMap<>();

    public static boolean LIZIZ(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        long jLIZ = LIZ(msg);
        if (jLIZ < 0) {
            LIZ.remove(Long.valueOf(msg.getMsgId()));
            return false;
        }
        if (jLIZ <= 0) {
            return false;
        }
        return true;
    }

    public static long LIZ(Message msg) {
        String str;
        Intrinsics.checkNotNullParameter(msg, "msg");
        String str2 = LIZ.get(Long.valueOf(msg.getMsgId()));
        Long lSafeToLong = null;
        if (str2 != null) {
            lSafeToLong = IMExtKt.safeToLong(str2);
        }
        if ((lSafeToLong == null || lSafeToLong.longValue() < 0) && ((str = msg.getLocalExt().get("s:text_recall_timestamp")) == null || (lSafeToLong = IMExtKt.safeToLong(str)) == null)) {
            lSafeToLong = 0L;
        }
        return SettingsManager.getInstance().getLongValue("im_text_recall_rewrite_time_settings", Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) - (System.currentTimeMillis() - lSafeToLong.longValue());
    }
}
