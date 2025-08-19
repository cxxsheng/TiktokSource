package X;

import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PVV, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PVV {
    public final MusicPanel LIZ;
    public final C0PV8 LIZIZ;
    public final List<C652880PcR> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0PVV)) {
            return false;
        }
        C0PVV c0pvv = (C0PVV) obj;
        return Intrinsics.areEqual(this.LIZ, c0pvv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0pvv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0pvv.LIZJ);
    }

    public final int hashCode() {
        MusicPanel musicPanel = this.LIZ;
        int iHashCode = (musicPanel == null ? 0 : musicPanel.hashCode()) * 31;
        C0PV8 c0pv8 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c0pv8 == null ? 0 : c0pv8.hashCode())) * 31;
        List<C652880PcR> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KtvCoreDataModel(musicPanel=");
        sb.append(this.LIZ);
        sb.append(", seiModel=");
        sb.append(this.LIZIZ);
        sb.append(", currentLyricsLines=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0PVV(MusicPanel musicPanel, C0PV8 c0pv8, List<C652880PcR> list) {
        this.LIZ = musicPanel;
        this.LIZIZ = c0pv8;
        this.LIZJ = list;
    }
}
