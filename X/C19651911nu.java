package X;

import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;

/* renamed from: X.11nu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19651911nu {
    public static boolean LIZ;

    public static boolean LIZIZ() {
        boolean z;
        List listLIZ = LIZ();
        if (listLIZ != null && !listLIZ.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public static List LIZ() {
        List<String> listLIZLLL;
        C19651511nq value = C19651811nt.LIZ.getValue();
        if (value != null) {
            listLIZLLL = value.LIZLLL();
        } else {
            listLIZLLL = null;
        }
        if (!LIZ) {
            LIZ = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("lazyRenderList = ");
            sb.append(listLIZLLL);
            GameCPLogger.LIZJ("GameDetailLynxLazy", StringBuilderCache.release(sb));
        }
        return listLIZLLL;
    }
}
