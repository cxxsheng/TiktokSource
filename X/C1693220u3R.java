package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.util.PaymentStatusUtils;
import com.ss.ugc.aweme.ContentChargeStruct;
import com.ss.ugc.aweme.PreviewConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.ranges.IntRange;

/* renamed from: X.0u3R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1693220u3R {
    public static final Map<String, Integer> LIZ = new LinkedHashMap();
    public static final Map<String, Integer> LIZIZ = new LinkedHashMap();

    public static boolean LIZ(Aweme aweme) {
        if (C1692470u2E.LJ(aweme) && C1693090u3E.LJ(aweme)) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(Aweme aweme) {
        ContentChargeStruct contentChargeStruct;
        if ((aweme == null || (contentChargeStruct = aweme.chargeInfo) == null || !contentChargeStruct.useDemotion) && C1693090u3E.LJIIIZ(aweme) && C1693090u3E.LJIIIIZZ(aweme)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void LIZJ(Aweme aweme, Integer num, String str) {
        int i;
        int i2;
        if (aweme != null && num != null) {
            num.intValue();
            if (num.intValue() < 0) {
                return;
            }
            int i3 = -1;
            if (PaymentStatusUtils.INSTANCE.isAwemeChargeContent(aweme)) {
                PreviewConfig previewConfigLIZIZ = C1693090u3E.LIZIZ(aweme);
                if (previewConfigLIZIZ != null) {
                    i2 = (int) previewConfigLIZIZ.startTime;
                } else {
                    i2 = -1;
                }
                PreviewConfig previewConfigLIZIZ2 = C1693090u3E.LIZIZ(aweme);
                if (previewConfigLIZIZ2 != null) {
                    i3 = (int) previewConfigLIZIZ2.endTime;
                }
                if (str != null) {
                    if (new IntRange(i2, i3).contains(num.intValue())) {
                        LIZ.put(str, num);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("recordPayedProgress for IAP aid=");
                        sb.append(str);
                        sb.append(", progress=");
                        sb.append(num);
                        ALog.i("PreviewPlayHelper", StringBuilderCache.release(sb));
                        return;
                    }
                    LIZ.put(str, Integer.valueOf(i3));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("recordPayedProgress for IAP aid=");
                    sb2.append(str);
                    sb2.append(", progress=");
                    sb2.append(i3);
                    ALog.i("PreviewPlayHelper", StringBuilderCache.release(sb2));
                    return;
                }
                return;
            }
            if (!C1692470u2E.LJ(aweme)) {
                return;
            }
            PreviewConfig previewConfigLIZ = C1693090u3E.LIZ(aweme);
            if (previewConfigLIZ != null) {
                i = (int) previewConfigLIZ.startTime;
            } else {
                i = -1;
            }
            PreviewConfig previewConfigLIZ2 = C1693090u3E.LIZ(aweme);
            if (previewConfigLIZ2 != null) {
                i3 = (int) previewConfigLIZ2.endTime;
            }
            if (str == null) {
                return;
            }
            if (new IntRange(i, i3).contains(num.intValue())) {
                LIZIZ.put(str, num);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("recordPayedProgress for IAA aid=");
                sb3.append(str);
                sb3.append(", progress=");
                sb3.append(num);
                ALog.i("PreviewPlayHelper", StringBuilderCache.release(sb3));
                return;
            }
            LIZIZ.put(str, Integer.valueOf(i3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("recordPayedProgress for IAA aid=");
            sb4.append(str);
            sb4.append(", progress=");
            sb4.append(i3);
            ALog.i("PreviewPlayHelper", StringBuilderCache.release(sb4));
        }
    }
}
