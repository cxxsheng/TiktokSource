package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S0c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C718470S0c {
    public final String LIZ;
    public final String LIZIZ = null;
    public final boolean LIZJ;
    public final Function1<? super View, Unit> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C718470S0c)) {
            return false;
        }
        C718470S0c c718470S0c = (C718470S0c) obj;
        return Intrinsics.areEqual(this.LIZ, c718470S0c.LIZ) && Intrinsics.areEqual(this.LIZIZ, c718470S0c.LIZIZ) && this.LIZJ == c718470S0c.LIZJ && Intrinsics.areEqual(this.LIZLLL, c718470S0c.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        Function1<? super View, Unit> function1 = this.LIZLLL;
        return iHashCode2 + (function1 != null ? function1.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CreativeStyleActionSheetItemConfig(title=");
        sb.append(this.LIZ);
        sb.append(", subTitle=");
        sb.append(this.LIZIZ);
        sb.append(", isHighLight=");
        sb.append(this.LIZJ);
        sb.append(", onClick=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C718470S0c(String str, boolean z, Function1 function1) {
        this.LIZ = str;
        this.LIZJ = z;
        this.LIZLLL = function1;
    }
}
