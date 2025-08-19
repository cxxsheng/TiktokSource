package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.brush.data.BrushSize;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mKE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1396110mKE {
    public final int LIZ;
    public final Effect LIZIZ;
    public boolean LIZJ;
    public final BrushSize LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1396110mKE)) {
            return false;
        }
        C1396110mKE c1396110mKE = (C1396110mKE) obj;
        return this.LIZ == c1396110mKE.LIZ && Intrinsics.areEqual(this.LIZIZ, c1396110mKE.LIZIZ) && this.LIZJ == c1396110mKE.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1396110mKE.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        BrushSize brushSize = this.LIZLLL;
        return iHashCode + (brushSize == null ? 0 : brushSize.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BrushPencilData(position=");
        sb.append(this.LIZ);
        sb.append(", effect=");
        sb.append(this.LIZIZ);
        sb.append(", select=");
        sb.append(this.LIZJ);
        sb.append(", brushExt=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1396110mKE(int i, Effect effect, BrushSize brushSize) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        this.LIZ = i;
        this.LIZIZ = effect;
        this.LIZJ = false;
        this.LIZLLL = brushSize;
    }
}
