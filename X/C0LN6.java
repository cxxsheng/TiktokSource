package X;

import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.lang.ref.WeakReference;
import java.util.List;

/* renamed from: X.0LN6, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LN6 implements InterfaceC890620Yq1 {
    public static final C0LN6 LIZ = new C0LN6();
    public static WeakReference<AbstractFeedAdapter> LIZIZ = new WeakReference<>(null);
    public static WeakReference<C0LNT> LIZJ = new WeakReference<>(null);

    @Override // X.InterfaceC890620Yq1
    public final double[] LJJIJ() {
        double[] dArr;
        C0LNT c0lnt = LIZJ.get();
        if (c0lnt == null || (dArr = c0lnt.LIZ) == null) {
            dArr = new double[16];
            int i = 0;
            do {
                dArr[i] = -1.0d;
                i++;
            } while (i < 16);
        }
        return dArr;
    }

    @Override // X.InterfaceC890620Yq1
    public final int getCurrentIndex() {
        AbstractFeedAdapter abstractFeedAdapter = LIZIZ.get();
        if (abstractFeedAdapter != null) {
            return C20347114ck.LIZ(abstractFeedAdapter);
        }
        return -1;
    }

    @Override // X.InterfaceC890620Yq1
    public final List<Aweme> getItems() {
        AbstractFeedAdapter abstractFeedAdapter = LIZIZ.get();
        if (abstractFeedAdapter != null) {
            return abstractFeedAdapter.getItems();
        }
        return null;
    }

    @Override // X.InterfaceC890620Yq1
    public final void LIZ(List<? extends Aweme> list) {
        AbstractFeedAdapter abstractFeedAdapter = LIZIZ.get();
        if (abstractFeedAdapter != null) {
            abstractFeedAdapter.setData(list);
        }
    }
}
