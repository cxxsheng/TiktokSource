package X;

import com.bytedance.android.livesdk.performance.aapleasure.Level;
import com.bytedance.android.livesdk.performance.aapleasure.StrategyScene;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HwM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2378111HwM {
    public final StrategyScene LIZ;
    public final String LIZIZ;
    public C2378121HwN LIZJ;
    public Level LIZLLL;
    public long LJ;

    public C2378111HwM(StrategyScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("live_resource_");
        sb.append(scene.getMask());
        sb.append("_mode_level");
        this.LIZIZ = StringBuilderCache.release(sb);
        this.LIZLLL = Level.Normal;
        this.LJ = System.currentTimeMillis();
    }
}
