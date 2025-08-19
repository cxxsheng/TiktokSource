package Y;

import X.C2304911F3u;
import X.C2304941F3x;
import X.C2329471G0g;
import X.C2394941IiP;
import X.C937420aOP;
import com.bytedance.android.livehostapi.business.IHostProfile;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.logger.internal.HunterLoggerManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class AObjectS527S0100000_50 implements Function0 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static final Object invoke$3(AObjectS527S0100000_50 aObjectS527S0100000_50) {
        ((HunterLoggerManager) aObjectS527S0100000_50.l0).getClass();
        return HunterLoggerManager.LIZJ("hunter");
    }

    public static final Object invoke$0(AObjectS527S0100000_50 aObjectS527S0100000_50) {
        C2394941IiP c2394941IiP = (C2394941IiP) aObjectS527S0100000_50.l0;
        if (c2394941IiP.LJIIIIZZ == null) {
            C2329471G0g c2329471G0g = new C2329471G0g();
            c2394941IiP.LJIIIIZZ = c2329471G0g;
            C937420aOP.LIZ(IHostProfile.class, c2329471G0g);
        }
        return c2394941IiP.LJIIIIZZ;
    }

    public static final Object invoke$1(AObjectS527S0100000_50 aObjectS527S0100000_50) {
        C2304941F3x this$0 = (C2304941F3x) aObjectS527S0100000_50.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unexpected end of input: yet to parse ");
        sb.append(this$0.LIZIZ());
        return StringBuilderCache.release(sb);
    }

    public static final Object invoke$2(AObjectS527S0100000_50 aObjectS527S0100000_50) {
        C2304911F3u this$0 = (C2304911F3u) aObjectS527S0100000_50.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unexpected end of input: yet to parse '");
        sb.append(this$0.LIZ);
        sb.append('\'');
        return StringBuilderCache.release(sb);
    }

    public AObjectS527S0100000_50(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
