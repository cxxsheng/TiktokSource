package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.brush.data.BrushSize;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mKF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1396120mKF {
    public final String LIZ;
    public final String LIZIZ;
    public final Effect LIZJ;
    public BrushSize LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1396120mKF)) {
            return false;
        }
        C1396120mKF c1396120mKF = (C1396120mKF) obj;
        return Intrinsics.areEqual(this.LIZ, c1396120mKF.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1396120mKF.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1396120mKF.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1396120mKF.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Effect effect = this.LIZJ;
        int iHashCode2 = (iHashCode + (effect == null ? 0 : effect.hashCode())) * 31;
        BrushSize brushSize = this.LIZLLL;
        return iHashCode2 + (brushSize != null ? brushSize.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BrushPaintData(name=");
        sb.append(this.LIZ);
        sb.append(", path=");
        sb.append(this.LIZIZ);
        sb.append(", effect=");
        sb.append(this.LIZJ);
        sb.append(", sizeConfig=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1396120mKF(String name, String path, Effect effect, BrushSize brushSize) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZ = name;
        this.LIZIZ = path;
        this.LIZJ = effect;
        this.LIZLLL = brushSize;
    }
}
