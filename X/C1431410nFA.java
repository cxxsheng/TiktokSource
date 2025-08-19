package X;

import com.bytedance.android.live.effect.api.LiveEffectScene;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nFA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1431410nFA {
    public static AbstractC1432810nHQ LIZ(LiveEffectScene scene, Class clazz) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(scene.name());
        sb.append(clazz.getName());
        return (AbstractC1432810nHQ) C183P.LJ(clazz, StringBuilderCache.release(sb));
    }

    public static AbstractC1432810nHQ LIZIZ(LiveEffectScene scene, String panel, Class clazz) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(scene.name());
        sb.append(panel);
        sb.append(clazz.getName());
        return (AbstractC1432810nHQ) C183P.LJ(clazz, StringBuilderCache.release(sb));
    }
}
