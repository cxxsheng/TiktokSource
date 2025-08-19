package X;

import android.app.Application;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.performance.EnableInitAVLazyOuter;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS67S1000000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QNU, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QNU {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);

    @JvmStatic
    public static final void LIZIZ() {
        if (EnableInitAVLazyOuter.LIZ() && !LIZ.get()) {
            Application application = C2317371Fga.LIZ;
            C1G59.LJIILIIL(C0RK8.LIZIZ, "AVEnv liteInit");
            return;
        }
        C0RK8 c0rk8 = C0RK8.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnableInitAVLazy tryLiteInit return:enable:");
        sb.append(EnableInitAVLazyOuter.LIZ());
        sb.append(", isInited:");
        sb.append(LIZ.get());
        ToolsLogUtil.i(c0rk8, StringBuilderCache.release(sb));
    }

    public static void LIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (EnableInitAVLazyOuter.LIZ()) {
            if (!LIZ.get()) {
                C0RK8 c0rk8 = C0RK8.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("EnableInitAVLazy not init scene:");
                sb.append(scene);
                ToolsLogUtil.i(c0rk8, StringBuilderCache.release(sb));
                CreativeMonitorExperiment.LJII("init_av_lazy_warning", new ALambdaS67S1000000_16(scene, 7));
                C2317371Fga.LJ();
                return;
            }
            C0RK8 c0rk82 = C0RK8.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("EnableInitAVLazy inited scene:");
            sb2.append(scene);
            ToolsLogUtil.i(c0rk82, StringBuilderCache.release(sb2));
        }
    }
}
