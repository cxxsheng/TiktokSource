package X;

import android.content.SharedPreferences;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.gamemanager.StarkGameManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IXr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C472400IXr {
    public static boolean LIZ = true;

    public static void LIZ(boolean z) {
        if (z != LIZ) {
            StarkGameManager.LIZ.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onFocusChanged isFocus=");
            sb.append(z);
            BdpLogger.d("StarkClean", StringBuilderCache.release(sb));
            if (z) {
                BdpLogger.d("StarkClean", "reload mGamesInfo");
                StarkGameManager.LIZIZ.getClass();
                C480950Imo.LIZJ();
            }
            SharedPreferences sharedPreferences = C472390IXq.LIZ;
            if (z) {
                BdpLogger.d("StarkFileLinksDatabase", "reload StarkFileLinksDataCenter");
                Iterator it = ((HashMap) C472390IXq.LIZJ).entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    String filesStr = C472390IXq.LIZIZ().optString((String) entry.getKey(), "");
                    Intrinsics.checkNotNullExpressionValue(filesStr, "filesStr");
                    ArrayList arrayListLIZJ = C472390IXq.LIZJ(filesStr);
                    if (arrayListLIZJ == null) {
                        it.remove();
                    } else {
                        ((HashMap) C472390IXq.LIZJ).put(entry.getKey(), arrayListLIZJ);
                    }
                }
            }
            LIZ = z;
        }
    }
}
