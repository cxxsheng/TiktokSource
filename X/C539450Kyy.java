package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kyy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C539450Kyy {
    public static final boolean LIZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (!C20456814uR.LIZIZ(message)) {
            return false;
        }
        String localExtValue = message.getLocalExtValue("a:once_group_msg_can_show");
        if (localExtValue != null && !Intrinsics.areEqual(localExtValue, "0")) {
            return false;
        }
        return true;
    }

    public static final Boolean LIZIZ(Message message) {
        String localExtValue = message.getLocalExtValue("a:once_view_local_done");
        if (localExtValue != null) {
            return Boolean.valueOf(Intrinsics.areEqual(localExtValue, ProfileManager.VERSION));
        }
        return null;
    }

    public static final boolean LIZLLL(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{92, 91, 104}).contains(Integer.valueOf(message.getMsgType()));
    }

    public static final boolean LIZJ(Message message) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (message.getExt().get("s:once_view_done") == null && !Intrinsics.areEqual(LIZIZ(message), Boolean.TRUE)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long lLIZIZ = ((C20433714qi) C1730050v0q.LIZ()).LIZIZ();
            if (lLIZIZ != null) {
                jLongValue = lLIZIZ.longValue();
            } else {
                jLongValue = 0;
            }
            if ((jCurrentTimeMillis + jLongValue) - message.getCreatedAt() <= 15552000000L) {
                return false;
            }
            return true;
        }
        return true;
    }
}
