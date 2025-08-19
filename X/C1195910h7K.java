package X;

import Y.AObjectS164S0100000_26;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.search.utils.ISearchFeelGoodUtils;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h7K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1195910h7K extends BaseModule implements InterfaceC900300ZDl {
    public C1195920h7L d;
    public C0Z4H<C898510Z6o> e;
    public AbstractC887860YlZ<Object> f;

    @Override // X.InterfaceC900300ZDl
    public final void LJJJJI() {
        C1195920h7L c1195920h7L = this.d;
        if (c1195920h7L != null) {
            c1195920h7L.LJJJJI();
        }
    }

    @Override // X.InterfaceC900300ZDl
    public final void LLLLLL() {
        C1195920h7L c1195920h7L = this.d;
        if (c1195920h7L != null) {
            c1195920h7L.LLLLLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void setUserVisibleHint(boolean z) {
        boolean zPush = SceneContextTracker.push(this, "setUserVisibleHint", "business");
        super.setUserVisibleHint(z);
        SceneContextTracker.pop(zPush);
        C1195920h7L c1195920h7L = this.d;
        if (c1195920h7L != null) {
            boolean zPush2 = SceneContextTracker.push(c1195920h7L, "setUserVisibleHint", "business");
            c1195920h7L.setUserVisibleHint(z);
            SceneContextTracker.pop(zPush2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        String str;
        String strLIZLLL;
        C0Z4H<C898510Z6o> c0z4h;
        ?? next;
        Object next2;
        C0Z2H c0z2h;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        PageConfig pageConfig = moduleContext.LJ;
        AbstractC887860YlZ<Object> abstractC887860YlZ = null;
        if ((pageConfig instanceof C0Z2H) && (c0z2h = (C0Z2H) pageConfig) != null) {
            str = c0z2h.LIZLLL;
        } else {
            str = null;
        }
        C1195920h7L c1195920h7L = new C1195920h7L(str);
        this.d = c1195920h7L;
        Fragment fragment = moduleContext.LIZIZ;
        boolean zPush = SceneContextTracker.push(c1195920h7L, "onCreate", "business");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        c1195920h7L.a = fragment;
        ISearchFeelGoodUtils iSearchFeelGoodUtils = c1195920h7L.c;
        if (iSearchFeelGoodUtils == null || (strLIZLLL = iSearchFeelGoodUtils.LIZLLL(str)) == null) {
            strLIZLLL = "";
        }
        c1195920h7L.d = strLIZLLL;
        SceneContextTracker.pop(zPush);
        C874120YAt c874120YAt = moduleContext.LIZLLL;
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
        this.e = c0z4h;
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
        this.f = abstractC887860YlZ;
        C0Z4H<C898510Z6o> c0z4h2 = this.e;
        if (c0z4h2 != null) {
            c0z4h2.LJJIIZI(moduleContext.LIZIZ, new AObjectS164S0100000_26(this, 222));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onViewCreated(View view, Bundle bundle) {
        FrameLayout frameLayout;
        C874120YAt c874120YAt;
        ?? next;
        Intrinsics.checkNotNullParameter(view, "view");
        boolean zPush = SceneContextTracker.push(this, "onViewCreated", "business");
        super.onViewCreated(view, bundle);
        SceneContextTracker.pop(zPush);
        C0ZHL c0zhlB0 = B0();
        C0ZHW c0zhw = null;
        if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
            Iterator it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof C0ZHW) {
                        break;
                    }
                } else {
                    next = 0;
                    break;
                }
            }
            if (next instanceof C0ZHW) {
                c0zhw = next;
            }
            c0zhw = c0zhw;
        }
        C1195920h7L c1195920h7L = this.d;
        if (c1195920h7L != null) {
            if (c0zhw != null && (frameLayout = c0zhw.e) != null) {
                view = frameLayout;
            }
            boolean zPush2 = SceneContextTracker.push(c1195920h7L, "onViewCreated", "business");
            c1195920h7L.onViewCreated(view, bundle);
            SceneContextTracker.pop(zPush2);
        }
    }
}
