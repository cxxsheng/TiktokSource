package Y;

import X.C1715600udX;
import X.C1715670ude;
import java.util.Collection;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class ACallableS17S0100100_34 implements Callable {
    public final int $t;
    public long j1;
    public Object l0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS17S0100100_34 aCallableS17S0100100_34) {
        super/*com.ss.android.ugc.aweme.im.business.chat.feature.push.notification.BaseOfflineNotificationManager*/.LIZ(aCallableS17S0100100_34.j1);
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS17S0100100_34 aCallableS17S0100100_34) {
        Collection<C1715670ude> collectionValues = ((C1715600udX) aCallableS17S0100100_34.l0).LIZIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        long j = aCallableS17S0100100_34.j1;
        for (C1715670ude c1715670ude : collectionValues) {
            if (c1715670ude.LJ == 0) {
                c1715670ude.LJ = j;
            }
        }
        return Unit.INSTANCE;
    }

    public ACallableS17S0100100_34(Object obj, long j, int i) {
        this.$t = i;
        this.l0 = obj;
        this.j1 = j;
    }
}
