package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.closefriends.service.MomentContinuePlayService;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.034R, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C034R {
    public static String LIZ(FragmentActivity fragmentActivity, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(fragmentActivity.hashCode());
        sb.append('-');
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static void LIZJ(long j, FragmentActivity activity, String str) {
        Map<String, Long> map;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (MomentContinuePlayService.LIZ == null) {
            MomentContinuePlayService.LIZ = new LinkedHashMap();
        }
        if (str != null && j >= 0 && (map = MomentContinuePlayService.LIZ) != null) {
            map.put(LIZ(activity, str), Long.valueOf(j));
        }
    }

    public static long LIZIZ(FragmentActivity activity, String str, String str2) {
        Map<String, Long> map;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (str == null || (map = MomentContinuePlayService.LIZ) == null || !Intrinsics.areEqual(str2, "close_friends_moment")) {
            return -1L;
        }
        Long l = (Long) ((LinkedHashMap) map).get(LIZ(activity, str));
        if (l != null) {
            long jLongValue = l.longValue();
            if (jLongValue != -1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getForcePlayStartPosition key = ");
                sb.append(LIZ(activity, str));
                sb.append(", position = ");
                sb.append(jLongValue);
                ALog.i("MomentContinuePlay", StringBuilderCache.release(sb));
            }
            return jLongValue;
        }
        return -1L;
    }
}
