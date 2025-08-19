package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.live.sdk.message.data.IMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a0z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C922900a0z {
    public static Integer LIZ(IMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            return Integer.valueOf(message.getClass().getField("msgType").getInt(message));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.liv4.sh.liv574", "gmety", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
