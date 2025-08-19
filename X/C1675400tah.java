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
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tah, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1675400tah {
    public final Function1<Aweme, Integer> LIZ;
    public final Function1<Aweme, Integer> LIZIZ;
    public final Function1<Aweme, String> LIZJ;
    public final Function1<Aweme, Object> LIZLLL;
    public final Function2<VideoItemParams, AlienCardTemplateInteractionView, Boolean> LJ;
    public final Function1<TextView, Unit> LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    public C1675400tah() {
        this((Function1) null, (Function1) (0 == true ? 1 : 0), (Function1) (0 == true ? 1 : 0), (Function1) (0 == true ? 1 : 0), (Function2) (0 == true ? 1 : 0), 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1675400tah)) {
            return false;
        }
        C1675400tah c1675400tah = (C1675400tah) obj;
        return Intrinsics.areEqual(this.LIZ, c1675400tah.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1675400tah.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1675400tah.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1675400tah.LIZLLL) && Intrinsics.areEqual(this.LJ, c1675400tah.LJ) && Intrinsics.areEqual(this.LJFF, c1675400tah.LJFF);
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
        sb.append("ACTActionConfig(buttonColor=");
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

    /* JADX WARN: Multi-variable type inference failed */
    public C1675400tah(Function1<? super Aweme, Integer> function1, Function1<? super Aweme, Integer> function12, Function1<? super Aweme, String> function13, Function1<? super Aweme, ? extends Object> function14, Function2<? super VideoItemParams, ? super AlienCardTemplateInteractionView, Boolean> function2, Function1<? super TextView, Unit> function15) {
        this.LIZ = function1;
        this.LIZIZ = function12;
        this.LIZJ = function13;
        this.LIZLLL = function14;
        this.LJ = function2;
        this.LJFF = function15;
    }

    public /* synthetic */ C1675400tah(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, AFLambdaS353S0000000_1 aFLambdaS353S0000000_12, AFLambdaS391S0000000_33 aFLambdaS391S0000000_33, AFLambdaS391S0000000_33 aFLambdaS391S0000000_332, Function2 function2, int i) {
        this((Function1<? super Aweme, Integer>) ((i & 1) != 0 ? AFLambdaS353S0000000_1.get$arr$(219) : aFLambdaS353S0000000_1), (Function1<? super Aweme, Integer>) ((i & 2) != 0 ? AFLambdaS353S0000000_1.get$arr$(220) : aFLambdaS353S0000000_12), (Function1<? super Aweme, String>) ((i & 4) != 0 ? AFLambdaS391S0000000_33.get$arr$(117) : aFLambdaS391S0000000_33), (Function1<? super Aweme, ? extends Object>) ((i & 8) != 0 ? AFLambdaS391S0000000_33.get$arr$(118) : aFLambdaS391S0000000_332), (Function2<? super VideoItemParams, ? super AlienCardTemplateInteractionView, Boolean>) ((i & 16) != 0 ? null : function2), (Function1<? super TextView, Unit>) null);
    }
}
