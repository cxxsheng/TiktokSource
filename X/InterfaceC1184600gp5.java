package X;

import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.Pair;

/* renamed from: X.0gp5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1184600gp5<T> {
    Pair<Task<?>, C1184690gpE> LIZ(RequestType requestType, Map<String, Object> map, C0Z0P c0z0p, Set<? extends C0Z4L> set, Map<Executor, ? extends Set<InterfaceC1184650gpA>> map2, Set<? extends InterfaceC1183870gnu> set2, SearchResultShowEvent searchResultShowEvent);

    void LJJJJJ(LifecycleOwner lifecycleOwner, Observer<C1184720gpH<T>> observer);

    void cancel();
}
