package X;

import com.ss.android.ugc.aweme.fund.redpacket.vh.RedPacketSpringDetailHeaderViewHolder;
import com.ss.android.ugc.aweme.fund.redpacket.vh.RedPacketSpringDetailUserViewHolder;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.AFLambdaS415S0000000_2;
import kotlin.jvm.internal.ALambdaS73S0010000_2;
import kotlin.jvm.internal.ALambdaS74S0010000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AKU, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AKU {
    public static void LIZ(boolean z, C1827450xXw registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        int i = RedPacketSpringDetailHeaderViewHolder.P;
        Pair pair = new Pair(AFLambdaS415S0000000_2.get$arr$(28), AFLambdaS405S0000000_46.get$arr$(BalanceExecutionNormalLow.ID));
        registry.LIZ(3, (Function2) pair.getFirst(), (Function1) pair.getSecond());
        int i2 = C1AKT.a;
        Pair pair2 = new Pair(new ALambdaS74S0010000_4(z, 1), AFLambdaS405S0000000_46.get$arr$(159));
        registry.LIZ(-1, (Function2) pair2.getFirst(), (Function1) pair2.getSecond());
        int i3 = C1AKS.a;
        Pair pair3 = new Pair(AFLambdaS415S0000000_2.get$arr$(27), AFLambdaS405S0000000_46.get$arr$(158));
        registry.LIZ(1, (Function2) pair3.getFirst(), (Function1) pair3.getSecond());
        int i4 = RedPacketSpringDetailUserViewHolder.p;
        Pair pair4 = new Pair(new ALambdaS73S0010000_2(z, 1), AFLambdaS405S0000000_46.get$arr$(161));
        registry.LIZ(2, (Function2) pair4.getFirst(), (Function1) pair4.getSecond());
    }
}
