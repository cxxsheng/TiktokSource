package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HzC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C463150HzC {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        LIZ(3, tag, msg);
    }

    public static void LIZ(int i, String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        if (i != 6) {
                            C463080Hz5.LIZLLL(tag, msg);
                            return;
                        } else {
                            C463080Hz5.LIZIZ(tag, msg);
                            return;
                        }
                    }
                    C463080Hz5.LJ(tag, msg);
                    return;
                }
                C463080Hz5.LIZLLL(tag, msg);
                return;
            }
            C463080Hz5.LIZ(tag, msg);
            return;
        }
        if (!C463080Hz5.LIZIZ) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tag);
        sb.append("\t>>>\t");
        sb.append(msg);
        ALog.v("UserEngagement", StringBuilderCache.release(sb));
    }
}
