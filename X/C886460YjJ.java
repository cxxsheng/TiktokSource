package X;

import Y.AObjectS77S0200000_21;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YjJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C886460YjJ extends BaseModule {
    public C0Z4H<C898510Z6o> d;
    public boolean e;
    public AbstractC887860YlZ<Object> f;
    public String g = "";

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Object next2;
        String str;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next == null || (next instanceof C0Z4H)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C0Z4H)) {
            next = null;
        }
        this.d = (C0Z4H) next;
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 == null || (next2 instanceof AbstractC887860YlZ)) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (next2 instanceof AbstractC887860YlZ) {
            obj = next2;
        }
        this.f = (AbstractC887860YlZ) obj;
        if (Intrinsics.areEqual(C897930Z4i.LJFF(moduleContext), "general_search")) {
            str = "aweme_general";
        } else if (Intrinsics.areEqual(C897930Z4i.LJFF(moduleContext), "poi")) {
            if (C1168140gOX.LJIILIIL(moduleContext.LIZ)) {
                str = "aweme_lifeservice_mall";
            } else {
                str = "aweme_poi";
            }
        } else {
            str = "";
        }
        this.g = str;
        C0Z4H<C898510Z6o> c0z4h = this.d;
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS77S0200000_21(this, moduleContext, 0));
        }
    }
}
