package X;

import com.bytedance.android.live.liveinteract.plantform.dynamicframe.model.LayerIndex;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.model.StageUpdateType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q22, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q22 {
    public final StageUpdateType LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final LayerIndex LJ;
    public final C0Q2T LJFF;
    public final long LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0Q22)) {
            return false;
        }
        C0Q22 c0q22 = (C0Q22) obj;
        return this.LIZ == c0q22.LIZ && Intrinsics.areEqual(this.LIZIZ, c0q22.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0q22.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0q22.LIZLLL) && this.LJ == c0q22.LJ && Intrinsics.areEqual(this.LJFF, c0q22.LJFF) && this.LJI == c0q22.LJI && this.LJII == c0q22.LJII && this.LJIIIIZZ == c0q22.LJIIIIZZ;
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31;
        C0Q2T c0q2t = this.LJFF;
        int iHashCode2 = c0q2t == null ? 0 : c0q2t.hashCode();
        long j = this.LJI;
        return ((((((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StageExtraObject(type=");
        sb.append(this.LIZ);
        sb.append(", itemId=");
        sb.append(this.LIZIZ);
        sb.append(", lynxSchema=");
        sb.append(this.LIZJ);
        sb.append(", lynxUrl=");
        sb.append(this.LIZLLL);
        sb.append(", layer=");
        sb.append(this.LJ);
        sb.append(", frame=");
        sb.append(this.LJFF);
        sb.append(", time=");
        sb.append(this.LJI);
        sb.append(", useSchema=");
        sb.append(this.LJII);
        sb.append(", needSendEvent=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0Q22(StageUpdateType type, String itemId, String lynxSchema, String lynxUrl, LayerIndex layer, C0Q2T c0q2t, long j, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(lynxSchema, "lynxSchema");
        Intrinsics.checkNotNullParameter(lynxUrl, "lynxUrl");
        Intrinsics.checkNotNullParameter(layer, "layer");
        this.LIZ = type;
        this.LIZIZ = itemId;
        this.LIZJ = lynxSchema;
        this.LIZLLL = lynxUrl;
        this.LJ = layer;
        this.LJFF = c0q2t;
        this.LJI = j;
        this.LJII = z;
        this.LJIIIIZZ = z2;
    }
}
