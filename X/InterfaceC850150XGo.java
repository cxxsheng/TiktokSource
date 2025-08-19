package X;

import com.bytedance.ies.ezlist.paging.EzPagingEvent;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* renamed from: X.0XGo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public interface InterfaceC850150XGo<Key, Value> {
    boolean LIZ(boolean z);

    C0XK7 LIZJ();

    void destroy();

    MutableSharedFlow<EzPagingEvent<Value>> getFlow();

    C0XH2<Key> o();

    boolean p(boolean z, int i);

    void q();

    C0XH2 r();

    boolean retry();

    void s(C0XH2<Key> c0xh2);

    boolean t(boolean z, int i);

    void u(boolean z);
}
