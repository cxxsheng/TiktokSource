package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.experiment.EnvDetectWindow;
import com.ss.ugc.aweme.DanmakuControlStruct;
import java.text.DecimalFormat;

/* renamed from: X.0WbL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C830560WbL {
    public static String LIZ(Aweme aweme) {
        long j;
        DanmakuControlStruct danmakuControlStruct;
        if (aweme != null && (danmakuControlStruct = aweme.danmakuControl) != null) {
            j = danmakuControlStruct.danmakuCnt;
        } else {
            j = 0;
        }
        long jMax = Math.max(0L, j);
        DecimalFormat decimalFormat = new DecimalFormat("0.0");
        if (jMax < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(jMax);
            sb.append((char) 26465);
            return StringBuilderCache.release(sb);
        }
        if (jMax < 100000000) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(decimalFormat.format((jMax * 1.0d) / 10000));
            sb2.append("万条");
            return StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(decimalFormat.format((jMax * 1.0d) / EnvDetectWindow.WINDOW_MASK));
        sb3.append("亿条");
        return StringBuilderCache.release(sb3);
    }
}
