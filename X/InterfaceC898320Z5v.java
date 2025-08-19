package X;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0Z5v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public interface InterfaceC898320Z5v {
    void H(RequestType requestType, ResponseType responseType, C898510Z6o c898510Z6o);

    void LJJJJLL(SearchResultParam searchResultParam);

    void LJJLIIIIJ(RequestType requestType, ResponseType responseType, C898510Z6o c898510Z6o);

    void LLIIIZ(RequestType requestType, ResponseType responseType, C898510Z6o c898510Z6o);

    void LLILZLL(RequestType requestType, ResponseType responseType, C898510Z6o c898510Z6o);

    void LLJILLL(RequestType requestType, ResponseType responseType, C898510Z6o c898510Z6o);

    void LLJJ(RequestType requestType, ResponseType responseType, C898510Z6o c898510Z6o);

    C898510Z6o LLJZ(RequestType requestType, ResponseType responseType, C898510Z6o c898510Z6o, Function0<Unit> function0, Function1<? super String, Unit> function1);

    void LLLI(RequestType requestType, ResponseType responseType, C898510Z6o c898510Z6o);

    void W(RequestType requestType, ResponseType responseType, C898510Z6o c898510Z6o);

    void onComplete();

    void onFailed(Throwable th);
}
