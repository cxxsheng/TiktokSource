package X;

import com.bytedance.common.ultra.danmaku.monitor.IDanmakuLog;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuALogAB;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XAt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C848640XAt implements IDanmakuLog {
    public static final C848640XAt LIZ = new C848640XAt();

    @Override // com.bytedance.common.ultra.danmaku.monitor.IDanmakuLog
    public final void v(String tag, String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.bytedance.common.ultra.danmaku.monitor.IDanmakuLog
    public final void d(String tag, String msg, boolean z, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (z && 3 > ((Number) DanmakuALogAB.LIZ.getValue()).intValue()) {
            CrashlyticsWrapper.log(3, tag, msg);
        }
    }

    @Override // com.bytedance.common.ultra.danmaku.monitor.IDanmakuLog
    public final void e(String tag, String msg, boolean z, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (z && 6 > ((Number) DanmakuALogAB.LIZ.getValue()).intValue()) {
            CrashlyticsWrapper.log(6, tag, msg);
        }
    }

    @Override // com.bytedance.common.ultra.danmaku.monitor.IDanmakuLog
    public final void i(String tag, String msg, boolean z, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (z && 4 > ((Number) DanmakuALogAB.LIZ.getValue()).intValue()) {
            CrashlyticsWrapper.log(4, tag, msg);
        }
    }

    @Override // com.bytedance.common.ultra.danmaku.monitor.IDanmakuLog
    public final void w(String tag, String msg, boolean z, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (z && 5 > ((Number) DanmakuALogAB.LIZ.getValue()).intValue()) {
            CrashlyticsWrapper.log(5, tag, msg);
        }
    }
}
