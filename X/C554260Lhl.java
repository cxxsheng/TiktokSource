package X;

import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.0Lhl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C554260Lhl {
    public static final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"jianying_anchor_new", "dreamina_anchor_new", "retouch_anchor_new"});
    public static final Set<String> LIZIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"com.lemon.lv", "com.bytedance.dreamina", "com.xt.retouch"});

    public static String LIZ(String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -731943687) {
                if (iHashCode != 3836) {
                    if (iHashCode == 1333268606 && str.equals("video_cut")) {
                        return "com.lemon.lv";
                    }
                    return null;
                }
                if (str.equals("xt")) {
                    return "com.xt.retouch";
                }
                return null;
            }
            if (str.equals("dreamina")) {
                return "com.bytedance.dreamina";
            }
            return null;
        }
        return null;
    }
}
