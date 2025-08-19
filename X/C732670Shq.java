package X;

import android.graphics.RectF;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Shq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C732670Shq {
    public final Function1<View, Pair<Integer, Integer>> LIZ;
    public final Function0<RectF> LIZIZ;

    public C732670Shq() {
        this(3, (Function1) null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C732670Shq)) {
            return false;
        }
        C732670Shq c732670Shq = (C732670Shq) obj;
        return Intrinsics.areEqual(this.LIZ, c732670Shq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c732670Shq.LIZIZ);
    }

    public final int hashCode() {
        Function1<View, Pair<Integer, Integer>> function1 = this.LIZ;
        int iHashCode = (function1 == null ? 0 : function1.hashCode()) * 31;
        Function0<RectF> function0 = this.LIZIZ;
        return iHashCode + (function0 != null ? function0.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoordinateConfig(containerOffset=");
        sb.append(this.LIZ);
        sb.append(", canvasRect=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C732670Shq(int i, Function1 function1) {
        this((Function1<? super View, Pair<Integer, Integer>>) ((i & 1) != 0 ? null : function1), (Function0<? extends RectF>) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C732670Shq(Function1<? super View, Pair<Integer, Integer>> function1, Function0<? extends RectF> function0) {
        this.LIZ = function1;
        this.LIZIZ = function0;
    }
}
