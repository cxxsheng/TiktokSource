package X;

import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.034B, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C034B extends C564810Lym<Aweme> {
    public final Lazy LIZJ;

    public C034B() {
        this(null);
    }

    public C034B(Object obj) {
        super(AFLambdaS353S0000000_1.get$arr$(442));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(905));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C564810Lym
    public final void LIZIZ(List<Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = new ArrayList();
        for (Aweme aweme : list) {
            Object value = this.LIZJ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            Aweme awemeLLIIIZ = ((IAwemeService) value).LLIIIZ(aweme);
            if (awemeLLIIIZ != null) {
                aweme = awemeLLIIIZ;
            }
            arrayList.add(aweme);
        }
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (list.get(i) != next) {
                list.set(i, next);
            }
            i = i2;
        }
    }
}
