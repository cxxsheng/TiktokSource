package X;

import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuPriority;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuPriorityConf;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuPriorityType;
import java.util.HashMap;

/* renamed from: X.0XA1, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XA1 {
    public static final boolean LIZIZ(long j) {
        return (j & 8) > 0;
    }

    public static final boolean LIZJ(long j) {
        return (j & 2) > 0;
    }

    public static final boolean LIZ(long j) {
        if (LIZJ(j) || (j & 4) > 0) {
            return true;
        }
        return false;
    }

    public static final int LIZLLL(long j) {
        int iLJ = LJ(j);
        DanmakuPriority[] danmakuPriorityArr = DanmakuPriorityConf.LIZ;
        Integer num = (Integer) ((HashMap) DanmakuPriorityConf.LIZIZ.getValue()).get(Integer.valueOf(iLJ));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static final int LJ(long j) {
        if (j == 0) {
            return DanmakuPriorityType.Normal.getValue();
        }
        if ((32 & j) > 0) {
            return DanmakuPriorityType.Bottom.getValue();
        }
        if ((1 & j) > 0) {
            return DanmakuPriorityType.Self.getValue();
        }
        if ((4 & j) > 0) {
            return DanmakuPriorityType.Commercial.getValue();
        }
        if ((64 & j) > 0) {
            return DanmakuPriorityType.Ad.getValue();
        }
        if (LIZJ(j)) {
            return DanmakuPriorityType.Official.getValue();
        }
        if (LIZIZ(j)) {
            return DanmakuPriorityType.Author.getValue();
        }
        return DanmakuPriorityType.Normal.getValue();
    }
}
