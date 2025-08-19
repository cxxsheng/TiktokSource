package X;

import com.bytedance.jedi.model.traceable.ITracePoint;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Pair;

/* renamed from: X.0DiX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public interface InterfaceC350900DiX<K, V, RESP> extends ITracePoint<Pair<? extends K, ? extends V>> {
    List LIZJ();

    Observable<RESP> request();
}
