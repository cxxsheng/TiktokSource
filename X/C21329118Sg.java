package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import okio.BufferedSource;

/* renamed from: X.18Sg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21329118Sg {
    public static long LIZ(BufferedSource bufferedSource) {
        String utf8LineStrict = bufferedSource.readUtf8LineStrict();
        Intrinsics.checkNotNullParameter(utf8LineStrict, "<this>");
        try {
            return Long.parseLong(utf8LineStrict);
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.sse.ser37", "tlonordef", "java/lang/NumberFormatException", ProfileManager.VERSION);
            return -1L;
        }
    }
}
