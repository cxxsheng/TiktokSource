package X;

import android.content.Context;
import com.bytedance.ies.motion.IMotionDetector;
import com.bytedance.ies.motion.MotionConfig;
import com.bytedance.ies.motion.core.MotionDetector;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HQg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2361711HQg {
    public static final C2361711HQg LIZ = new C2361711HQg();

    public static IMotionDetector LIZ(MotionConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (!config.isDisable()) {
            C2361851HQu.LIZLLL.getClass();
            if (C2361851HQu.LIZIZ.LIZ(config.getIdentity())) {
                return new MotionDetector(config);
            }
        }
        C2361801HQp c2361801HQp = C2361801HQp.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("detector ");
        sb.append(config.getIdentity());
        sb.append(" is disable");
        String strRelease = StringBuilderCache.release(sb);
        c2361801HQp.getClass();
        C2361801HQp.LIZ(strRelease, 3);
        return new IMotionDetector() { // from class: X.1HQo
            @Override // com.bytedance.ies.motion.IMotionDetector
            public final void LIZJ(C1HR4 listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
            }

            @Override // com.bytedance.ies.motion.IMotionDetector
            public final void LIZLLL(C2361691HQe c2361691HQe) {
            }

            @Override // com.bytedance.ies.motion.IMotionDetector
            public final void stop() {
                C2361801HQp.LIZIZ.getClass();
                C2361801HQp.LIZ("stop empty", 2);
            }

            @Override // com.bytedance.ies.motion.IMotionDetector
            public final void LIZ(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                C2361801HQp.LIZIZ.getClass();
                C2361801HQp.LIZ("start empty", 2);
            }

            @Override // com.bytedance.ies.motion.IMotionDetector
            public final void startWithLifeCycle(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                C2361801HQp.LIZIZ.getClass();
                C2361801HQp.LIZ("startWithLifeCycle", 2);
            }
        };
    }
}
