package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bxD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C997440bxD {
    public static final HashMap<String, C997670bxa> LIZ = new HashMap<>();

    public static C997670bxa LIZ(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return LIZ.get(sessionId);
    }

    public static boolean LIZIZ(Aweme aweme, String str) {
        if (aweme == null || str == null || str.length() == 0) {
            return false;
        }
        return LIZJ(aweme.lifeGuessLikeSessionId, str);
    }

    public static boolean LIZJ(String str, String enterFrom) {
        String str2;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (str == null || str.length() == 0) {
            return false;
        }
        HashMap<String, C997670bxa> map = LIZ;
        if (!map.containsKey(str)) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isInState enterFrom: ");
        C997670bxa c997670bxa = map.get(str);
        String str3 = null;
        if (c997670bxa != null) {
            str2 = c997670bxa.LIZIZ;
        } else {
            str2 = null;
        }
        sb.append(str2);
        sb.append(" : ");
        sb.append(enterFrom);
        StringBuilderCache.release(sb);
        C997670bxa c997670bxa2 = map.get(str);
        if (c997670bxa2 != null) {
            str3 = c997670bxa2.LIZIZ;
        }
        return Intrinsics.areEqual(str3, enterFrom);
    }
}
