package X;

import com.bytedance.kmp.live.bean.live_tab.skylight.LiveTabPasterData;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EvN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C384340EvN {
    public final List<LiveTabPasterData> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C384340EvN) && Intrinsics.areEqual(this.LIZ, ((C384340EvN) obj).LIZ);
    }

    public final int hashCode() {
        List<LiveTabPasterData> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkyLightPasterUIState(pasterItems=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C384340EvN() {
        this(null);
    }

    public C384340EvN(List<LiveTabPasterData> list) {
        this.LIZ = list;
    }
}
