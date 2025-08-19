package X;

import java.util.List;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* renamed from: X.0LT3, reason: invalid class name */
/* loaded from: classes6.dex */
public interface C0LT3 extends CoroutineScope {
    MutableStateFlow Nh0();

    boolean hasMore();

    boolean isLoading();

    void loadMore();

    List<C556930Lm4> wc();
}
