package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14HO, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14HO {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('/');
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    public static String LIZLLL(String str, String str2) {
        String channelPath = GeckoUtils.getChannelPath(C1532150pre.LJ.LIZ(), str);
        if (FileUtils.LIZ(channelPath)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(channelPath);
            sb.append('/');
            sb.append(str2);
            return StringBuilderCache.release(sb);
        }
        return null;
    }

    public static Map LIZIZ(String channel, String fileName) {
        String strLIZLLL;
        String strLIZLLL2;
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        String strLIZLLL3 = LIZLLL(channel, LIZ(fileName, "bg.png"));
        if (strLIZLLL3 == null || (strLIZLLL = LIZLLL(channel, LIZ(fileName, "left.png"))) == null || (strLIZLLL2 = LIZLLL(channel, LIZ(fileName, "right.png"))) == null) {
            return null;
        }
        return MapsKt__MapsKt.mapOf(TuplesKt.to("bg", strLIZLLL3), TuplesKt.to("left", strLIZLLL), TuplesKt.to("right", strLIZLLL2));
    }

    public static Map LIZJ(String channel, String bgFilePath, String leftFilePath, String rightFilePath) {
        String strLIZLLL;
        String strLIZLLL2;
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(bgFilePath, "bgFilePath");
        Intrinsics.checkNotNullParameter(leftFilePath, "leftFilePath");
        Intrinsics.checkNotNullParameter(rightFilePath, "rightFilePath");
        String strLIZLLL3 = LIZLLL(channel, bgFilePath);
        if (strLIZLLL3 == null || (strLIZLLL = LIZLLL(channel, leftFilePath)) == null || (strLIZLLL2 = LIZLLL(channel, rightFilePath)) == null) {
            return null;
        }
        return MapsKt__MapsKt.mapOf(TuplesKt.to("bg", strLIZLLL3), TuplesKt.to("left", strLIZLLL), TuplesKt.to("right", strLIZLLL2));
    }
}
