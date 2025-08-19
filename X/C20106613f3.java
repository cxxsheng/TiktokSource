package X;

import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;

/* renamed from: X.13f3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20106613f3<T> implements Observer {
    public static final C20106613f3<T> a = new C20106613f3<>();

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        FeedPlayProgressParam feedPlayProgressParam = (FeedPlayProgressParam) obj;
        C20106413f1.LIZ.getClass();
        InterfaceC20107513fC interfaceC20107513fCLIZ = C20106413f1.LIZ();
        if (interfaceC20107513fCLIZ != null) {
            interfaceC20107513fCLIZ.LIZIZ(feedPlayProgressParam.getListFragmentPanel().getCurrentAweme(), feedPlayProgressParam.LJFF());
        }
    }
}
