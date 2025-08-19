package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Je9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C501060Je9 {
    public final Function2<View, SearchCardParams, Unit> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C501060Je9) && Intrinsics.areEqual(this.LIZ, ((C501060Je9) obj).LIZ);
    }

    public final int hashCode() {
        Function2<View, SearchCardParams, Unit> function2 = this.LIZ;
        if (function2 == null) {
            return 0;
        }
        return function2.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ViewConfig(onViewClick=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C501060Je9() {
        this(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C501060Je9(Function2<? super View, ? super SearchCardParams, Unit> function2) {
        this.LIZ = function2;
    }
}
