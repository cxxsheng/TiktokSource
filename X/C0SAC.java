package X;

import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SAC, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SAC {
    public final JediUnitEvent LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0SAC) && Intrinsics.areEqual(this.LIZ, ((C0SAC) obj).LIZ);
    }

    public final int hashCode() {
        JediUnitEvent jediUnitEvent = this.LIZ;
        if (jediUnitEvent == null) {
            return 0;
        }
        return jediUnitEvent.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniStickerPanelStates(refreshCustomStickerEvent=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0SAC() {
        this(null);
    }

    public C0SAC(JediUnitEvent jediUnitEvent) {
        this.LIZ = jediUnitEvent;
    }
}
