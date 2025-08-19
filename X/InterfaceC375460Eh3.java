package X;

import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* renamed from: X.0Eh3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public interface InterfaceC375460Eh3 extends CoroutineScope {
    StateFlow<C0FDV> Lh1();

    MutableStateFlow WX();

    boolean hasMore();

    boolean isLoading();

    void loadMore();

    void ni0();

    void onDestroy();

    void search(String str);
}
