package X;

import android.widget.TextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.view.AlienCardTemplateInteractionView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tai, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1675410tai {
    public final Function1<Aweme, Integer> LIZ;
    public final Function1<Aweme, Integer> LIZIZ;
    public final Function1<Aweme, String> LIZJ;
    public final Function1<Aweme, Object> LIZLLL;
    public final Function2<VideoItemParams, AlienCardTemplateInteractionView, Boolean> LJ;
    public final Function1<TextView, Unit> LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    public C1675410tai() {
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1675410tai)) {
            return false;
        }
        C1675410tai c1675410tai = (C1675410tai) obj;
        return Intrinsics.areEqual(this.LIZ, c1675410tai.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1675410tai.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1675410tai.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1675410tai.LIZLLL) && Intrinsics.areEqual(this.LJ, c1675410tai.LJ) && Intrinsics.areEqual(this.LJFF, c1675410tai.LJFF);
    }

    public final int hashCode() {
        Function1<Aweme, Integer> function1 = this.LIZ;
        int iHashCode = (function1 == null ? 0 : function1.hashCode()) * 31;
        Function1<Aweme, Integer> function12 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (function12 == null ? 0 : function12.hashCode())) * 31;
        Function1<Aweme, String> function13 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (function13 == null ? 0 : function13.hashCode())) * 31;
        Function1<Aweme, Object> function14 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (function14 == null ? 0 : function14.hashCode())) * 31;
        Function2<VideoItemParams, AlienCardTemplateInteractionView, Boolean> function2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (function2 == null ? 0 : function2.hashCode())) * 31;
        Function1<TextView, Unit> function15 = this.LJFF;
        return iHashCode5 + (function15 != null ? function15.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ACTDislikeConfig(buttonColor=");
        sb.append(this.LIZ);
        sb.append(", textColor=");
        sb.append(this.LIZIZ);
        sb.append(", text=");
        sb.append(this.LIZJ);
        sb.append(", iconUrl=");
        sb.append(this.LIZLLL);
        sb.append(", onClick=");
        sb.append(this.LJ);
        sb.append(", onSetCustomStyle=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1675410tai(Function1 function1, Function1 function12, Function1 function13, Function2 function2, int i) {
        AFLambdaS391S0000000_33 aFLambdaS391S0000000_33;
        Function2 function22 = function2;
        AFLambdaS391S0000000_33 aFLambdaS391S0000000_332 = function13;
        AFLambdaS353S0000000_1 aFLambdaS353S0000000_1 = function12;
        AFLambdaS356S0000000_4 aFLambdaS356S0000000_4 = (i & 1) != 0 ? AFLambdaS356S0000000_4.get$arr$(277) : function1;
        aFLambdaS353S0000000_1 = (i & 2) != 0 ? AFLambdaS353S0000000_1.get$arr$(221) : aFLambdaS353S0000000_1;
        aFLambdaS391S0000000_332 = (i & 4) != 0 ? AFLambdaS391S0000000_33.get$arr$(119) : aFLambdaS391S0000000_332;
        if ((i & 8) != 0) {
            aFLambdaS391S0000000_33 = AFLambdaS391S0000000_33.get$arr$(120);
        } else {
            aFLambdaS391S0000000_33 = null;
        }
        this(aFLambdaS356S0000000_4, aFLambdaS353S0000000_1, aFLambdaS391S0000000_332, aFLambdaS391S0000000_33, (i & 16) != 0 ? null : function22, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1675410tai(Function1<? super Aweme, Integer> function1, Function1<? super Aweme, Integer> function12, Function1<? super Aweme, String> function13, Function1<? super Aweme, ? extends Object> function14, Function2<? super VideoItemParams, ? super AlienCardTemplateInteractionView, Boolean> function2, Function1<? super TextView, Unit> function15) {
        this.LIZ = function1;
        this.LIZIZ = function12;
        this.LIZJ = function13;
        this.LIZLLL = function14;
        this.LJ = function2;
        this.LJFF = function15;
    }
}
