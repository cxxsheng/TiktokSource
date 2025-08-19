package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerScene;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZpC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C915590ZpC {
    public static C183O LIZ(GameStickerScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(scene.name());
        if (!(c1627510sLSLJFF instanceof C183O)) {
            c1627510sLSLJFF = null;
        }
        C183O c183o = (C183O) c1627510sLSLJFF;
        if (c183o instanceof C1HOY) {
            return c183o;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(scene.name());
        sb.append(" getShared is null");
        ALogger.d("GameStickerContext", StringBuilderCache.release(sb));
        return null;
    }
}
