package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Je3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C501000Je3 {
    public final Function1<IMContact, String> LIZ;
    public final Function1<IMContact, Integer> LIZIZ;
    public final Function1<IMContact, Integer> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C501000Je3)) {
            return false;
        }
        C501000Je3 c501000Je3 = (C501000Je3) obj;
        return Intrinsics.areEqual(this.LIZ, c501000Je3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c501000Je3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c501000Je3.LIZJ);
    }

    public final int hashCode() {
        Function1<IMContact, String> function1 = this.LIZ;
        int iHashCode = (function1 == null ? 0 : function1.hashCode()) * 31;
        Function1<IMContact, Integer> function12 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (function12 == null ? 0 : function12.hashCode())) * 31;
        Function1<IMContact, Integer> function13 = this.LIZJ;
        return iHashCode2 + (function13 != null ? function13.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonButtonCellConfig(textSupplier=");
        sb.append(this.LIZ);
        sb.append(", colorSupplier=");
        sb.append(this.LIZIZ);
        sb.append(", backgroudSupplier=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C501000Je3() {
        this(null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C501000Je3(Function1<? super IMContact, String> function1, Function1<? super IMContact, Integer> function12, Function1<? super IMContact, Integer> function13) {
        this.LIZ = function1;
        this.LIZIZ = function12;
        this.LIZJ = function13;
    }
}
