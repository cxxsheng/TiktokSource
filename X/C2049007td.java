package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07td, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2049007td {
    public final Function1<Aweme, Boolean> LIZ;
    public final Function1<Aweme, Integer> LIZIZ;

    public C2049007td() {
        this((Function1) null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2049007td)) {
            return false;
        }
        C2049007td c2049007td = (C2049007td) obj;
        return Intrinsics.areEqual(this.LIZ, c2049007td.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2049007td.LIZIZ);
    }

    public final int hashCode() {
        Function1<Aweme, Boolean> function1 = this.LIZ;
        int iHashCode = (function1 == null ? 0 : function1.hashCode()) * 31;
        Function1<Aweme, Integer> function12 = this.LIZIZ;
        return iHashCode + (function12 != null ? function12.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ACTBottomTipsConfig(isNightMode=");
        sb.append(this.LIZ);
        sb.append(", tipsColor=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2049007td(Function1<? super Aweme, Boolean> function1, Function1<? super Aweme, Integer> function12) {
        this.LIZ = function1;
        this.LIZIZ = function12;
    }

    public /* synthetic */ C2049007td(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, int i) {
        this((Function1<? super Aweme, Boolean>) ((i & 1) != 0 ? AFLambdaS356S0000000_4.get$arr$(276) : aFLambdaS356S0000000_4), (Function1<? super Aweme, Integer>) null);
    }
}
