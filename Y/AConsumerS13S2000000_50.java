package Y;

import X.C2323651Fqi;
import io.reactivex.functions.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class AConsumerS13S2000000_50 implements Consumer {
    public final int $t;
    public String s0;
    public String s1;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
        }
    }

    public static final void accept$0(AConsumerS13S2000000_50 aConsumerS13S2000000_50, Object obj) {
        Long l = (Long) obj;
        C2323651Fqi c2323651Fqi = C2323651Fqi.LIZLLL;
        Intrinsics.checkNotNull(l);
        c2323651Fqi.LJIIIIZZ(l.longValue(), aConsumerS13S2000000_50.s0, aConsumerS13S2000000_50.s1);
    }

    public static final void accept$1(AConsumerS13S2000000_50 aConsumerS13S2000000_50, Object obj) {
        Long l = (Long) obj;
        C2323651Fqi c2323651Fqi = C2323651Fqi.LIZLLL;
        Intrinsics.checkNotNull(l);
        c2323651Fqi.LJIIIIZZ(l.longValue(), aConsumerS13S2000000_50.s0, aConsumerS13S2000000_50.s1);
    }

    public static final void accept$2(AConsumerS13S2000000_50 aConsumerS13S2000000_50, Object obj) {
        Long l = (Long) obj;
        C2323651Fqi c2323651Fqi = C2323651Fqi.LIZLLL;
        Intrinsics.checkNotNull(l);
        c2323651Fqi.LJIIIIZZ(l.longValue(), aConsumerS13S2000000_50.s0, aConsumerS13S2000000_50.s1);
    }

    public AConsumerS13S2000000_50(String str, String str2, int i) {
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
    }
}
