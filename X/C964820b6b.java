package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b6b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964820b6b {
    public final int LIZ;
    public final boolean LIZIZ;
    public final Function1<View, Unit> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964820b6b)) {
            return false;
        }
        C964820b6b c964820b6b = (C964820b6b) obj;
        return this.LIZ == c964820b6b.LIZ && this.LIZIZ == c964820b6b.LIZIZ && Intrinsics.areEqual(this.LIZJ, c964820b6b.LIZJ);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        Function1<View, Unit> function1 = this.LIZJ;
        return i + (function1 == null ? 0 : function1.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Layout(layoutId=");
        sb.append(this.LIZ);
        sb.append(", hasAvatarEffect=");
        sb.append(this.LIZIZ);
        sb.append(", onInit=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C964820b6b(int i) {
        this(i, null, true);
    }

    public C964820b6b(int i, Function1 function1, boolean z) {
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = function1;
    }
}
