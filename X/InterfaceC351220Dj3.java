package X;

import com.bytedance.jedi.model.traceable.ITracePoint;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Pair;

/* renamed from: X.0Dj3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public interface InterfaceC351220Dj3<K, V> {
    ITracePoint<Pair<K, V>> LIZJ();

    Observable LJ(InterfaceC351220Dj3... interfaceC351220Dj3Arr);

    Observable<List<Pair<K, V>>> LJFF();

    Observable<C0D8K<V>> request(K k);
}
