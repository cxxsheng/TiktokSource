package X;

import android.graphics.RectF;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16zF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20996216zF {
    public final String LIZ;
    public final boolean LIZIZ;
    public final RectF LIZJ;
    public final RectF LIZLLL;
    public final int LJ;
    public final Function0<Unit> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20996216zF)) {
            return false;
        }
        C20996216zF c20996216zF = (C20996216zF) obj;
        return Intrinsics.areEqual(this.LIZ, c20996216zF.LIZ) && this.LIZIZ == c20996216zF.LIZIZ && Intrinsics.areEqual(this.LIZJ, c20996216zF.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20996216zF.LIZLLL) && this.LJ == c20996216zF.LJ && Intrinsics.areEqual(this.LJFF, c20996216zF.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ) * 31;
        Function0<Unit> function0 = this.LJFF;
        return iHashCode + (function0 == null ? 0 : function0.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RenderState(zOrder=");
        sb.append(this.LJ);
        sb.append(", layerRectF=");
        sb.append(this.LIZLLL);
        sb.append(", screenRectF=");
        sb.append(this.LIZJ);
        sb.append(", visible=");
        sb.append(this.LIZIZ);
        sb.append(", linkerID='");
        sb.append(this.LIZ);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C20996216zF(String str, RectF rectF, RectF rectF2) {
        this(str, true, rectF, rectF2, 0, null);
    }

    public C20996216zF(String linkerID, boolean z, RectF screenRectF, RectF layerRectF, int i, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(linkerID, "linkerID");
        Intrinsics.checkNotNullParameter(screenRectF, "screenRectF");
        Intrinsics.checkNotNullParameter(layerRectF, "layerRectF");
        this.LIZ = linkerID;
        this.LIZIZ = z;
        this.LIZJ = screenRectF;
        this.LIZLLL = layerRectF;
        this.LJ = i;
        this.LJFF = function0;
    }
}
