package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Z9K, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z9K {
    @JvmStatic
    public static final int LIZ(String str) {
        if (str == null) {
            return -1;
        }
        switch (str.hashCode()) {
            case -1617189999:
                if (!str.equals("vision_general")) {
                    return -1;
                }
                return 101;
            case -1569524131:
                if (!str.equals("vision_question")) {
                    return -1;
                }
                return 102;
            case -85567126:
                if (!str.equals("experience")) {
                    return -1;
                }
                return 8;
            case -80148248:
                if (!str.equals("general")) {
                    return -1;
                }
                return 0;
            case 111178:
                if (!str.equals("poi")) {
                    return -1;
                }
                return 3;
            case 3322092:
                if (!str.equals("live")) {
                    return -1;
                }
                return 7;
            case 3599307:
                if (!str.equals("user")) {
                    return -1;
                }
                return 2;
            case 98539350:
                if (!str.equals("goods")) {
                    return -1;
                }
                return 6;
            case 104263205:
                if (!str.equals("music")) {
                    return -1;
                }
                return 4;
            case 112202875:
                if (!str.equals(UGCMonitor.TYPE_VIDEO)) {
                    return -1;
                }
                return 1;
            case 697547724:
                if (!str.equals("hashtag")) {
                    return -1;
                }
                return 5;
            default:
                return -1;
        }
    }
}
