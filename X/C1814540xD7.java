package X;

import com.bytedance.android.xferrari.livecore.log.ILiveCoreLogger;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xD7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1814540xD7 implements ILiveCoreLogger {
    @Override // com.bytedance.android.xferrari.livecore.log.ILiveCoreLogger
    public final boolean isDebugModel() {
        XQContextImpl.LJIIIIZZ().isDebugMode();
        return false;
    }

    @Override // com.bytedance.android.xferrari.livecore.log.ILiveCoreLogger
    public final void debug(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        C1814500xD3 c1814500xD3 = C1814500xD3.LIZIZ;
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        String strLIZIZ = C1817510xHu.LIZIZ();
        c1814500xD3.getClass();
        c1814500xD3.LIZ.LJ(strLIZIZ, tag, message);
    }

    @Override // com.bytedance.android.xferrari.livecore.log.ILiveCoreLogger
    public final void info(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        C1822560xQ3.LIZLLL(C1814500xD3.LIZIZ, null, tag, message, 1);
    }

    @Override // com.bytedance.android.xferrari.livecore.log.ILiveCoreLogger
    public final void error(String tag, String message, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        C1814500xD3 c1814500xD3 = C1814500xD3.LIZIZ;
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        c1814500xD3.LIZ(C1817510xHu.LIZIZ(), tag, message, th);
    }

    @Override // com.bytedance.android.xferrari.livecore.log.ILiveCoreLogger
    public final void write(ILiveCoreLogger.Level level, String tag, String message, Throwable th) {
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        if (C1814550xD8.LIZ[level.ordinal()] == 1) {
            error(tag, message, th);
        } else {
            debug(tag, message);
        }
    }
}
