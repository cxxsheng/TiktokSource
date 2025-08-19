package X;

import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.BulletEnv;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UsG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C790090UsG {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String tag, Function0 message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        LIZIZ(3, tag, message);
    }

    public static void LIZIZ(int i, String str, Function0 function0) {
        if (i == 3) {
            if (BulletEnv.Companion.getInstance().LIZ) {
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                String str2 = (String) function0.invoke();
                hybridLogger.getClass();
                HybridLogger.LIZIZ(str, str2, null, null);
                return;
            }
            return;
        }
        if (i != 4 && i != 5) {
            return;
        }
        HybridLogger.INSTANCE.i(str, (String) function0.invoke(), null, null);
    }
}
