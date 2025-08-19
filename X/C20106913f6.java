package X;

import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;

/* renamed from: X.13f6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20106913f6<T> implements Observer {
    public static final C20106913f6<T> a = new C20106913f6<>();

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        FeedPlayBaseParam feedPlayBaseParam = (FeedPlayBaseParam) obj;
        C20106413f1.LIZ.getClass();
        InterfaceC20107513fC interfaceC20107513fCLIZ = C20106413f1.LIZ();
        if (interfaceC20107513fCLIZ != null) {
            feedPlayBaseParam.getId();
            interfaceC20107513fCLIZ.onPlayCompleted();
        }
    }
}
