package X;

import android.content.Context;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Je5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C501020Je5 {
    public final Function1<Aweme, CharSequence> LIZ;
    public final Function1<Aweme, Integer> LIZIZ;
    public final Function1<VideoItemParams, Unit> LIZJ;
    public final Function2<Aweme, Context, View> LIZLLL;

    /* JADX WARN: Illegal instructions before constructor call */
    public C501020Je5() {
        Function1 function1 = null;
        this(function1, function1, function1, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C501020Je5)) {
            return false;
        }
        C501020Je5 c501020Je5 = (C501020Je5) obj;
        return Intrinsics.areEqual(this.LIZ, c501020Je5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c501020Je5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c501020Je5.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c501020Je5.LIZLLL);
    }

    public final int hashCode() {
        Function1<Aweme, CharSequence> function1 = this.LIZ;
        int iHashCode = (function1 == null ? 0 : function1.hashCode()) * 31;
        Function1<Aweme, Integer> function12 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (function12 == null ? 0 : function12.hashCode())) * 31;
        Function1<VideoItemParams, Unit> function13 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (function13 == null ? 0 : function13.hashCode())) * 31;
        Function2<Aweme, Context, View> function2 = this.LIZLLL;
        return iHashCode3 + (function2 != null ? function2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ACTSubTitleConfig(titleText=");
        sb.append(this.LIZ);
        sb.append(", textColor=");
        sb.append(this.LIZIZ);
        sb.append(", onClick=");
        sb.append(this.LIZJ);
        sb.append(", getRightContainerView=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C501020Je5(Function1<? super Aweme, ? extends CharSequence> function1, Function1<? super Aweme, Integer> function12, Function1<? super VideoItemParams, Unit> function13, Function2<? super Aweme, ? super Context, ? extends View> function2) {
        this.LIZ = function1;
        this.LIZIZ = function12;
        this.LIZJ = function13;
        this.LIZLLL = function2;
    }

    public /* synthetic */ C501020Je5(AFLambdaS365S0000000_12 aFLambdaS365S0000000_12, AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Function1 function1, int i) {
        this((Function1<? super Aweme, ? extends CharSequence>) ((i & 1) != 0 ? AFLambdaS365S0000000_12.get$arr$(268) : aFLambdaS365S0000000_12), (Function1<? super Aweme, Integer>) ((i & 2) != 0 ? AFLambdaS353S0000000_1.get$arr$(223) : aFLambdaS353S0000000_1), (Function1<? super VideoItemParams, Unit>) ((i & 4) != 0 ? null : function1), (Function2<? super Aweme, ? super Context, ? extends View>) null);
    }
}
