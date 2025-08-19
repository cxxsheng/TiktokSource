package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0qPz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1553440qPz {
    public static boolean LIZ;

    public static void LIZLLL() {
        if (!LIZ) {
            return;
        }
        LIZIZ("ContainerStandardApi");
    }

    public static void LIZ(String str) {
        if (!LIZ) {
            return;
        }
        LIZIZ(str);
    }

    public static void LIZJ(String str) {
        if (!LIZ) {
            return;
        }
        LIZIZ(str);
    }

    public static void LIZIZ(String str) {
        if (!TextUtils.isEmpty(str) && !str.startsWith("hybrid_multi_monitor_")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hybrid_multi_monitor_");
            sb.append(str);
            StringBuilderCache.release(sb);
        }
    }
}
