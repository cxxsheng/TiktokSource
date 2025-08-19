package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12sp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19937212sp {
    public SmartSceneConfig LIZ = null;
    public boolean LIZIZ = false;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19937212sp)) {
            return false;
        }
        C19937212sp c19937212sp = (C19937212sp) obj;
        return Intrinsics.areEqual(this.LIZ, c19937212sp.LIZ) && this.LIZIZ == c19937212sp.LIZIZ;
    }

    public final int hashCode() {
        SmartSceneConfig smartSceneConfig = this.LIZ;
        return ((smartSceneConfig == null ? 0 : smartSceneConfig.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SceneConfigCacheItem(config=");
        sb.append(this.LIZ);
        sb.append(", hasInit=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
