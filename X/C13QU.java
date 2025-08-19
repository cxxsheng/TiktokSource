package X;

import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import com.ss.android.ugc.playerkit.cache.CacheManagerV2;
import com.ss.android.ugc.playerkit.cache.DebugWrapper;
import com.ss.android.ugc.playerkit.cache.ICacheManager;
import kotlin.jvm.JvmStatic;

/* renamed from: X.13QU, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13QU {
    public static final /* synthetic */ C13QU LIZ = new C13QU();

    @JvmStatic
    public static ICacheManager LIZ() {
        if (PlayerLog.LIZ) {
            return new DebugWrapper();
        }
        return CacheManagerV2.LIZIZ;
    }
}
