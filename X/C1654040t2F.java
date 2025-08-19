package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0t2F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1654040t2F {
    @JvmStatic
    public static boolean LIZ(Aweme aweme) {
        String aid;
        Boolean bool;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            HashMap<String, Boolean> map = C1654030t2E.h;
            if (map.containsKey(aid) && (bool = map.get(aid)) != null) {
                return bool.booleanValue();
            }
            return false;
        }
        return false;
    }

    @JvmStatic
    public static void LIZIZ(Aweme aweme, boolean z) {
        String aid;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            C1654030t2E.h.put(aid, Boolean.valueOf(z));
        }
    }
}
