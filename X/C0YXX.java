package X;

import Y.AObjectS159S0100000_21;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YXX, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YXX extends BaseModule {
    public C0Z4H<C898510Z6o> d;
    public AbstractC887860YlZ<Object> e;
    public C861320Xjr f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        C0Z4H<C898510Z6o> c0z4h;
        ?? next;
        Object next2;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        C874120YAt c874120YAt = moduleContext.LIZLLL;
        AbstractC887860YlZ<Object> abstractC887860YlZ = null;
        if (c874120YAt != null) {
            Iterator it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next2 = it.next();
                    if (next2 == null || (next2 instanceof C0Z4H)) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            if (!(next2 instanceof C0Z4H)) {
                next2 = null;
            }
            c0z4h = (C0Z4H) next2;
        } else {
            c0z4h = null;
        }
        this.d = c0z4h;
        C874120YAt c874120YAt2 = moduleContext.LIZLLL;
        if (c874120YAt2 != null) {
            Iterator it2 = c874120YAt2.LIZIZ().iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (next == 0 || (next instanceof AbstractC887860YlZ)) {
                        break;
                    }
                } else {
                    next = 0;
                    break;
                }
            }
            if (next instanceof AbstractC887860YlZ) {
                abstractC887860YlZ = next;
            }
            abstractC887860YlZ = abstractC887860YlZ;
        }
        this.e = abstractC887860YlZ;
        C0Z4H<C898510Z6o> c0z4h2 = this.d;
        if (c0z4h2 != null) {
            c0z4h2.LJJJJJ(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 376));
        }
        this.f = (C861320Xjr) ViewModelProviders.of(moduleContext.LIZJ).get(C861320Xjr.class);
    }
}
