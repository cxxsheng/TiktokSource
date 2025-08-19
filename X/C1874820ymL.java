package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import java.lang.reflect.Method;

/* renamed from: X.0ymL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1874820ymL {
    public static final Method LIZ;

    static {
        try {
            LIZ = ImageDecodeOptionsBuilder.class.getDeclaredMethod("setPreDecodeFrameCount", Integer.TYPE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.v.ima.ByteDanceFrescoUtils", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
