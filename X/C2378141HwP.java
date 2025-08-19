package X;

import com.bytedance.android.livesdk.performance.aapleasure.StrategyScene;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HwP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2378141HwP {
    public final String LIZ;

    public C2378141HwP(StrategyScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("live_resource_");
        sb.append(scene.getMask());
        sb.append("_mode_level");
        this.LIZ = StringBuilderCache.release(sb);
    }
}
