package X;

import com.bytedance.android.live.effect.api.LiveEffectScene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nAD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1428340nAD {
    public static final boolean LIZ(LiveEffectScene liveEffectScene) {
        Intrinsics.checkNotNullParameter(liveEffectScene, "<this>");
        if (liveEffectScene != LiveEffectScene.GiftMenuPreview && liveEffectScene != LiveEffectScene.GiftMenuLive) {
            return false;
        }
        return true;
    }

    public static final boolean LIZIZ(LiveEffectScene liveEffectScene) {
        Intrinsics.checkNotNullParameter(liveEffectScene, "<this>");
        if (liveEffectScene != LiveEffectScene.Live && liveEffectScene != LiveEffectScene.GiftMenuLive) {
            return false;
        }
        return true;
    }
}
