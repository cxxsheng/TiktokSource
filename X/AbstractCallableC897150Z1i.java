package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;

/* renamed from: X.0Z1i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractCallableC897150Z1i implements InterfaceC897260Z1t, Callable {
    public boolean a;
    public SearchResultParam b;

    public abstract Object LIZJ();

    @Override // X.InterfaceC897260Z1t
    public final void cancel() {
        this.a = true;
        SearchResultParam searchResultParam = this.b;
        if (searchResultParam != null) {
            int i = searchResultParam.fragmentCode;
            if (i != 0) {
                C1182980gmT c1182980gmT = C1182980gmT.LIZ;
                SearchResultShowEvent searchResultShowEventLJIIIZ = C1182980gmT.LJIIIZ(new C1183050gma(i));
                searchResultShowEventLJIIIZ.LJIJ();
                searchResultShowEventLJIIIZ.LJIILIIL("CancelableRequest#cancel");
                searchResultShowEventLJIIIZ.LJI();
            }
            C1184960gpf c1184960gpfLIZIZ = C1184950gpe.LIZIZ(this.b);
            c1184960gpfLIZIZ.LIZLLL();
            c1184960gpfLIZIZ.LIZ();
        }
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws Exception {
        if (!this.a) {
            try {
                Object objLIZJ = LIZJ();
                if (!this.a) {
                    int i = this.b.fragmentCode;
                    if (i != 0) {
                        C1182980gmT c1182980gmT = C1182980gmT.LIZ;
                        SearchResultShowEvent searchResultShowEventLJIIIZ = C1182980gmT.LJIIIZ(new C1183050gma(i));
                        searchResultShowEventLJIIIZ.LJJJ();
                        searchResultShowEventLJIIIZ.LJIJ();
                    }
                    return objLIZJ;
                }
                throw new CancellationException();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.pre.can11", "cal", "java/lang/Exception", ProfileManager.VERSION);
                C1182980gmT c1182980gmT2 = C1182980gmT.LIZ;
                SearchResultShowEvent searchResultShowEventLJIIIIZZ = C1182980gmT.LJIIIIZZ(this.b);
                searchResultShowEventLJIIIIZZ.LJIJ();
                searchResultShowEventLJIIIIZZ.LJIILLIIL(e);
                searchResultShowEventLJIIIIZZ.LJI();
                throw e;
            }
        }
        throw new CancellationException();
    }
}
