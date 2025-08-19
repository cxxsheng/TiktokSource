package X;

import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qqC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1569690qqC {
    public final boolean LIZ;
    public final int LIZIZ;
    public final Function0<ViewGroup> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1569690qqC)) {
            return false;
        }
        C1569690qqC c1569690qqC = (C1569690qqC) obj;
        return this.LIZ == c1569690qqC.LIZ && this.LIZIZ == c1569690qqC.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1569690qqC.LIZJ);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31;
        Function0<ViewGroup> function0 = this.LIZJ;
        return i + (function0 == null ? 0 : function0.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DelegateExtraModel(hideCommentTab=");
        sb.append(this.LIZ);
        sb.append(", isCommonEntrance=");
        sb.append(this.LIZIZ);
        sb.append(", xScreenMannorContainerFun=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1569690qqC() {
        this(0, false, null);
    }

    public C1569690qqC(int i, boolean z, Function0 function0) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = function0;
    }
}
