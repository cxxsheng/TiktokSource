package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Je4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C501010Je4 {
    public final Function1<Aweme, String> LIZ;
    public final Function1<Aweme, Integer> LIZIZ;
    public final Function1<VideoItemParams, Unit> LIZJ;

    /* JADX WARN: Illegal instructions before constructor call */
    public C501010Je4() {
        Function1 function1 = null;
        this(function1, function1, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C501010Je4)) {
            return false;
        }
        C501010Je4 c501010Je4 = (C501010Je4) obj;
        return Intrinsics.areEqual(this.LIZ, c501010Je4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c501010Je4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c501010Je4.LIZJ);
    }

    public final int hashCode() {
        Function1<Aweme, String> function1 = this.LIZ;
        int iHashCode = (function1 == null ? 0 : function1.hashCode()) * 31;
        Function1<Aweme, Integer> function12 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (function12 == null ? 0 : function12.hashCode())) * 31;
        Function1<VideoItemParams, Unit> function13 = this.LIZJ;
        return iHashCode2 + (function13 != null ? function13.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ACTMainTitleConfig(titleText=");
        sb.append(this.LIZ);
        sb.append(", textColor=");
        sb.append(this.LIZIZ);
        sb.append(", onClick=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C501010Je4(Function1<? super Aweme, String> function1, Function1<? super Aweme, Integer> function12, Function1<? super VideoItemParams, Unit> function13) {
        this.LIZ = function1;
        this.LIZIZ = function12;
        this.LIZJ = function13;
    }

    public /* synthetic */ C501010Je4(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, int i) {
        this((Function1<? super Aweme, String>) ((i & 1) != 0 ? AFLambdaS365S0000000_12.get$arr$(267) : aFLambdaS365S0000000_12), (Function1<? super Aweme, Integer>) ((i & 2) != 0 ? AFLambdaS353S0000000_1.get$arr$(222) : aFLambdaS353S0000000_1), (Function1<? super VideoItemParams, Unit>) null);
    }
}
