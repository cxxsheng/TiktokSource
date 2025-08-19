package X;

import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.blender.base.core.render.BlenderBaseLynxViewType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AAG, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AAG {
    public final BlenderBaseLynxViewType LIZ;
    public final AnnieXLynxModel LIZIZ;
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1AAG)) {
            return false;
        }
        C1AAG c1aag = (C1AAG) obj;
        return this.LIZ == c1aag.LIZ && Intrinsics.areEqual(this.LIZIZ, c1aag.LIZIZ) && this.LIZJ == c1aag.LIZJ;
    }

    public final int hashCode() {
        BlenderBaseLynxViewType blenderBaseLynxViewType = this.LIZ;
        int iHashCode = (blenderBaseLynxViewType == null ? 0 : blenderBaseLynxViewType.hashCode()) * 31;
        AnnieXLynxModel annieXLynxModel = this.LIZIZ;
        return ((iHashCode + (annieXLynxModel != null ? annieXLynxModel.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseLynxViewInfoModel(type=");
        sb.append(this.LIZ);
        sb.append(", lynxViewModel=");
        sb.append(this.LIZIZ);
        sb.append(", hasLoaded=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1AAG(BlenderBaseLynxViewType blenderBaseLynxViewType, AnnieXLynxModel annieXLynxModel, boolean z) {
        this.LIZ = blenderBaseLynxViewType;
        this.LIZIZ = annieXLynxModel;
        this.LIZJ = z;
    }
}
