package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Bx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21286618Bx {
    public static C21286518Bw LIZ(String uriStr) throws IOException {
        Intrinsics.checkNotNullParameter(uriStr, "uriStr");
        try {
            return new C21286518Bw(uriStr);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sal1.bdfoundation.SLUri$Companion", "createUri", "java/lang/Throwable", ProfileManager.VERSION);
            C950880ak7.LIZIZ(th);
            return null;
        }
    }
}
