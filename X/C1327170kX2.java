package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compliance.api.model.TimingCloseType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kX2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1327170kX2 {
    public static final String LIZ(C1318380kIr c1318380kIr) {
        Intrinsics.checkNotNullParameter(c1318380kIr, "<this>");
        if (!c1318380kIr.LIZJ) {
            return "不开启";
        }
        if (c1318380kIr.LIZLLL == TimingCloseType.PLAY_OVER) {
            return "播完当前";
        }
        long j = c1318380kIr.LIZIZ;
        if (j <= 0) {
            return "不开启";
        }
        int i = (int) j;
        if (i / 3600 > 0) {
            return C568660MBx.LIZJ(i);
        }
        return C568660MBx.LIZ(i);
    }

    public static final String LIZIZ(C1318380kIr c1318380kIr) {
        Intrinsics.checkNotNullParameter(c1318380kIr, "<this>");
        TimingCloseType timingCloseType = c1318380kIr.LIZLLL;
        if (timingCloseType == TimingCloseType.NOT_OPEN) {
            return "";
        }
        if (timingCloseType == TimingCloseType.PLAY_OVER) {
            return "播完当前视频后停止播放";
        }
        long j = c1318380kIr.LIZ;
        if (j <= 0) {
            return "";
        }
        int i = (int) (j / 3600);
        long j2 = 60;
        int i2 = (int) ((j / j2) % j2);
        if (timingCloseType == TimingCloseType.STABLE_TIME) {
            if (i == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i2);
                sb.append(" 分钟后视频停止播放");
                return StringBuilderCache.release(sb);
            }
            if (i2 == 0) {
                if (i == 1) {
                    return "60 分钟后视频停止播放";
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(i);
                sb2.append(" 小时后视频停止播放");
                return StringBuilderCache.release(sb2);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(i);
            sb3.append(" 小时 ");
            sb3.append(i2);
            sb3.append(" 分钟后视频停止播放");
            return StringBuilderCache.release(sb3);
        }
        if (i == 0) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(i2);
            sb4.append(" 分钟后视频停止播放");
            return StringBuilderCache.release(sb4);
        }
        if (i2 == 0) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(i);
            sb5.append(" 小时后视频停止播放");
            return StringBuilderCache.release(sb5);
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(i);
        sb6.append(" 小时 ");
        sb6.append(i2);
        sb6.append(" 分钟后视频停止播放");
        return StringBuilderCache.release(sb6);
    }
}
