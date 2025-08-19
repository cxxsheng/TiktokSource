package X;

import com.ss.android.ugc.aweme.im.selectpanel.Loader;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y0V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1845160y0V<R> {
    public final LinkedHashMap<AbstractC1845140y0T<R>, List<R>> LIZ;
    public final List<R> LIZIZ;
    public final AbstractC1845140y0T<R> LIZJ;

    public C1845160y0V(LinkedHashMap resultMap, List list, Loader loader) {
        Intrinsics.checkNotNullParameter(resultMap, "resultMap");
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(loader, "loader");
        this.LIZ = resultMap;
        this.LIZIZ = list;
        this.LIZJ = loader;
    }
}
