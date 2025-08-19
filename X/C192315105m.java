package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.105m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192315105m {
    public static final SimpleDateFormat LIZ = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    public static final void LIZJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        RelationLog.i("logRecUserBizModule", msg);
    }

    public static final void LIZLLL(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.i("RecommendUserLargeCard", msg);
    }

    public static final String LIZ(long j) {
        try {
            String str = LIZ.format(new Date(j));
            Intrinsics.checkNotNull(str);
            return str;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com.rec160", "forrel1tides1", "java/lang/Throwable", ProfileManager.VERSION);
            return "";
        }
    }

    public static final void LIZIZ(int i, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendUserLog, type=");
        sb.append(i);
        ALog.i(StringBuilderCache.release(sb), msg);
    }
}
