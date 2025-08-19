package X;

import com.ss.android.ugc.aweme.im.selectpanel.Loader;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y0R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1845120y0R<LOADER extends Loader<T, R>, T, R> {
    public abstract LOADER LIZJ();

    public final void LIZLLL(int i) {
        ((C1845130y0S) this).LIZ.LJI = i;
    }

    public final void LIZ(Function1 filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        LIZJ().LIZLLL = filter;
    }

    public final void LIZIZ(Function1 filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        LIZJ().LIZIZ = filter;
    }

    public final void LJ(Function1 collator) {
        Intrinsics.checkNotNullParameter(collator, "collator");
        LIZJ().LJ = collator;
    }

    public final void LJFF(Function1 collator) {
        Intrinsics.checkNotNullParameter(collator, "collator");
        LIZJ().LIZJ = collator;
    }
}
