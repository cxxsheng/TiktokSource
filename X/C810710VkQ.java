package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VkQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C810710VkQ {
    public static final long LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.ch.cha65", "safcastlon", "java/lang/NumberFormatException", ProfileManager.VERSION);
            return -1L;
        }
    }
}
