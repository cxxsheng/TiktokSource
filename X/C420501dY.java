package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.scene.store.SceneStoreConfig;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01dY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C420501dY {
    public final String LIZ;
    public SceneStoreConfig LIZIZ;
    public final Map<String, C420501dY> LIZJ;

    public C420501dY() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C420501dY)) {
            return false;
        }
        C420501dY c420501dY = (C420501dY) obj;
        return Intrinsics.areEqual(this.LIZ, c420501dY.LIZ) && Intrinsics.areEqual(this.LIZIZ, c420501dY.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c420501dY.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        SceneStoreConfig sceneStoreConfig = this.LIZIZ;
        return ((iHashCode + (sceneStoreConfig == null ? 0 : sceneStoreConfig.hashCode())) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoreConfigNode(sceneKey=");
        sb.append(this.LIZ);
        sb.append(", config=");
        sb.append(this.LIZIZ);
        sb.append(", nextNodes=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C420501dY(String sceneKey) {
        HashMap map = new HashMap();
        Intrinsics.checkNotNullParameter(sceneKey, "sceneKey");
        this.LIZ = sceneKey;
        this.LIZIZ = null;
        this.LIZJ = map;
    }
}
