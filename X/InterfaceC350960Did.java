package X;

import com.bytedance.jedi.model.traceable.ITracePoint;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Pair;

/* renamed from: X.0Did, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public interface InterfaceC350960Did<K, V> extends ITracePoint<Pair<? extends K, ? extends List<? extends V>>> {
    void LIZLLL(K k, List<? extends V> list);

    Observable<C0D8K<List<V>>> get(K k);

    Observable<List<Pair<K, List<V>>>> getAll();
}
