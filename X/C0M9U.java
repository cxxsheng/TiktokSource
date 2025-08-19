package X;

import io.reactivex.Single;
import java.util.List;
import kotlin.Pair;

/* renamed from: X.0M9U, reason: invalid class name */
/* loaded from: classes6.dex */
public interface C0M9U<DATA, EXTRA> {
    Single<Pair<List<DATA>, EXTRA>> LIZ();

    boolean hasNext();

    Single<List<DATA>> next();
}
