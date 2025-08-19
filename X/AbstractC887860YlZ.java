package X;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YlZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractC887860YlZ<LIST_DATA> extends AbstractC887890Ylc<LIST_DATA, FeedModel> {
    public CachalotFeedViewModule d;

    public AbstractC887860YlZ() {
        new ArrayList();
    }

    @Override // X.InterfaceC887880Ylb
    /* renamed from: I0, reason: merged with bridge method [inline-methods] */
    public final C898510Z6o h() {
        CachalotFeedViewModule cachalotFeedViewModule = this.d;
        if (cachalotFeedViewModule != null) {
            return cachalotFeedViewModule.K0();
        }
        return null;
    }

    @Override // X.AbstractC887890Ylc, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC891850Ys0) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof InterfaceC891850Ys0) {
            obj = next;
        }
        InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) obj;
        Intrinsics.checkNotNull(interfaceC891850Ys0, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule");
        this.d = (CachalotFeedViewModule) interfaceC891850Ys0;
    }
}
