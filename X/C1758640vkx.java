package X;

import android.animation.AnimatorSet;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vkx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758640vkx {
    public AnimatorSet LIZ;
    public final String LIZIZ;
    public final View LIZJ;
    public final Function0<Unit> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1758640vkx)) {
            return false;
        }
        C1758640vkx c1758640vkx = (C1758640vkx) obj;
        return Intrinsics.areEqual(this.LIZIZ, c1758640vkx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1758640vkx.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1758640vkx.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZIZ;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        View view = this.LIZJ;
        int iHashCode2 = (iHashCode + (view != null ? view.hashCode() : 0)) * 31;
        Function0<Unit> function0 = this.LIZLLL;
        return iHashCode2 + (function0 != null ? function0.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RemovePendingInfo(nodeKey=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1758640vkx(View view, String str, Function0 function0) {
        this.LIZIZ = str;
        this.LIZJ = view;
        this.LIZLLL = function0;
    }
}
