package X;

import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.11SC, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11SC {
    public static final /* synthetic */ int LIZ = 0;

    public static double LIZ(int i) {
        return Math.sqrt(i * 1.0d) * 10;
    }

    public static int LIZIZ(double d) {
        if (C11S2.LIZ == null) {
            C11S2.LIZ = C1921420zzV.LIZ.getValue();
        }
        Boolean bool = C11S2.LIZ;
        Intrinsics.checkNotNull(bool);
        boolean zBooleanValue = bool.booleanValue();
        int iRandom = 0;
        if (zBooleanValue) {
            if (C11S2.LIZJ == null) {
                C11S2.LIZJ = new SettingKey<C11SE>() { // from class: X.11SD
                    {
                        new C11SE();
                        new C11SE();
                    }
                }.getValue();
            }
            Intrinsics.checkNotNull(C11S2.LIZJ);
            if (d > r1.LIZ()) {
                if (C11S2.LIZJ == null) {
                    C11S2.LIZJ = new SettingKey<C11SE>() { // from class: X.11SD
                        {
                            new C11SE();
                            new C11SE();
                        }
                    }.getValue();
                }
                C11SE c11se = C11S2.LIZJ;
                Intrinsics.checkNotNull(c11se);
                int iLIZIZ = c11se.LIZIZ();
                if (iLIZIZ != 0) {
                    if (iLIZIZ != 1) {
                        if (iLIZIZ != 2) {
                            if (iLIZIZ == 3) {
                                iRandom = RangesKt___RangesKt.random(new IntRange(3, 5), Random.Default);
                            }
                        } else {
                            iRandom = RangesKt___RangesKt.random(new IntRange(2, 4), Random.Default);
                        }
                    } else {
                        iRandom = RangesKt___RangesKt.random(new IntRange(1, 3), Random.Default);
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("下载起点进度: ");
                sb.append(iRandom);
                GameCPLogger.LIZJ("VirtualProgress", StringBuilderCache.release(sb));
            }
        }
        return iRandom;
    }
}
