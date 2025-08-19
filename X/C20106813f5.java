package X;

import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;

/* renamed from: X.13f5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20106813f5<T> implements Observer {
    public static final C20106813f5<T> a = new C20106813f5<>();

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        C20106413f1 c20106413f1 = C20106413f1.LIZ;
        ((FeedPlayBaseParam) obj).getId();
        c20106413f1.getClass();
        InterfaceC20107513fC interfaceC20107513fCLIZ = C20106413f1.LIZ();
        if (interfaceC20107513fCLIZ != null) {
            interfaceC20107513fCLIZ.onPause();
        }
    }
}
