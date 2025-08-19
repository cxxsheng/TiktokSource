package X;

import android.graphics.Rect;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ToK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C762170ToK {
    public final Pair<Integer, Integer> LIZ;
    public final Pair<Integer, Integer> LIZIZ;
    public final Rect LIZJ;

    /* JADX WARN: Illegal instructions before constructor call */
    public C762170ToK() {
        Pair pair = null;
        this(pair, pair, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C762170ToK)) {
            return false;
        }
        C762170ToK c762170ToK = (C762170ToK) obj;
        return Intrinsics.areEqual(this.LIZ, c762170ToK.LIZ) && Intrinsics.areEqual(this.LIZIZ, c762170ToK.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c762170ToK.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Rect rect = this.LIZJ;
        return iHashCode + (rect == null ? 0 : rect.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RenderSize(resourceSize=");
        sb.append(this.LIZ);
        sb.append(", surfaceSize=");
        sb.append(this.LIZIZ);
        sb.append(", targetRenderRect=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C762170ToK(Rect rect, Pair resourceSize, Pair surfaceSize) {
        Intrinsics.checkNotNullParameter(resourceSize, "resourceSize");
        Intrinsics.checkNotNullParameter(surfaceSize, "surfaceSize");
        this.LIZ = resourceSize;
        this.LIZIZ = surfaceSize;
        this.LIZJ = rect;
    }

    public /* synthetic */ C762170ToK(Pair pair, Pair pair2, int i) {
        this((Rect) null, (i & 1) != 0 ? TuplesKt.to(0, 0) : pair, (i & 2) != 0 ? TuplesKt.to(0, 0) : pair2);
    }
}
