package X;

import com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I2A, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I2A<R extends BaseVideoQualityParams> {
    public final C1I2B<R> LIZ;
    public final List<C1I29<R>> LIZIZ;

    public final R LIZ() {
        C1I2B<R> c1i2bInvoke = this.LIZ;
        Iterator<C1I29<R>> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            c1i2bInvoke = it.next().LIZ.invoke(c1i2bInvoke);
        }
        return (R) c1i2bInvoke.execute();
    }

    public C1I2A(C1I2B<R> defaultStrategy) {
        Intrinsics.checkNotNullParameter(defaultStrategy, "defaultStrategy");
        this.LIZ = defaultStrategy;
        this.LIZIZ = new ArrayList();
    }

    public final void LIZIZ(Function1<? super C1I2B<R>, ? extends C1I2B<R>> creator) {
        Intrinsics.checkNotNullParameter(creator, "creator");
        ((ArrayList) this.LIZIZ).add(new C1I29(creator));
    }
}
