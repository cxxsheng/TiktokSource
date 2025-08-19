package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytedance.ies.videoclip.logapi.IALog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PMr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C647900PMr implements IALog {
    public static final C647900PMr LIZ = new C647900PMr();

    public static String LIZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(str);
        sb.append("]:");
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.bytedance.ies.videoclip.logapi.IALog
    public final void logWithLevel(int i, String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        ALogger.e("SoloKtv", LIZ(tag, msg));
                        return;
                    }
                    return;
                }
                ALogger.w("SoloKtv", LIZ(tag, msg));
                return;
            }
            ALogger.i("SoloKtv", LIZ(tag, msg));
            return;
        }
        ALogger.i("SoloKtv", LIZ(tag, msg));
    }
}
