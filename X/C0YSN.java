package X;

import Y.AObjectS159S0100000_21;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.feed.service.INearbyService;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.framework.tabfeed.TabFeedManager;
import com.ss.android.ugc.aweme.helper.SearchNavDividerHelper;
import com.ss.android.ugc.aweme.search.model.GlobalDoodleViewModel;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YSN, reason: invalid class name */
/* loaded from: classes15.dex */
public class C0YSN extends BaseModule implements C0YSO {
    public C0Z4H<C898510Z6o> d;
    public final INearbyService e;
    public SearchNavDividerHelper f;
    public GlobalDoodleConfig g;

    @Override // X.C0YSO
    public final GlobalDoodleConfig LJLJL() {
        return this.g;
    }

    public C0YSN() {
        INearbyService iNearbyServiceLIZIZ = NearbyServiceImpl.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(iNearbyServiceLIZIZ, "getService(...)");
        this.e = iNearbyServiceLIZIZ;
    }

    public void I0() {
        FragmentActivity fragmentActivity;
        FragmentActivity fragmentActivity2;
        PageConfig pageConfig;
        String str;
        String str2;
        C0Z2H c0z2h;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null) {
            C0ZHL c0zhlB02 = B0();
            PageConfig pageConfig2 = null;
            if (c0zhlB02 != null) {
                fragmentActivity2 = c0zhlB02.LIZJ;
            } else {
                fragmentActivity2 = null;
            }
            if ((fragmentActivity2 instanceof FragmentActivity) && fragmentActivity2 != null) {
                C0ZHL c0zhlB03 = B0();
                if (c0zhlB03 != null) {
                    pageConfig = c0zhlB03.LJ;
                } else {
                    pageConfig = null;
                }
                boolean z = pageConfig instanceof C0Z2H;
                TabFeedManager tabFeedManagerLIZ = C1163990gHq.LIZ(fragmentActivity2);
                C0ZHL c0zhlB04 = B0();
                if (c0zhlB04 != null) {
                    pageConfig2 = c0zhlB04.LJ;
                }
                if (!(pageConfig2 instanceof C0Z2H) || (c0z2h = (C0Z2H) pageConfig2) == null || (str = c0z2h.LIZLLL) == null) {
                    str = "";
                }
                TabFeedModel tabFeedModelW40 = tabFeedManagerLIZ.w40(str);
                if (tabFeedModelW40 != null && (str2 = tabFeedModelW40.tabName) != null) {
                    ((GlobalDoodleViewModel) ViewModelProviders.of(fragmentActivity).get(str2, GlobalDoodleViewModel.class)).Yk1().setValue(this.g);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        C0Z4H<C898510Z6o> c0z4h;
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        C874120YAt c874120YAt = moduleContext.LIZLLL;
        if (c874120YAt != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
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
            Iterator<T> it2 = c874120YAt2.LIZIZ().iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (next == null || (next instanceof AbstractC887860YlZ)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            boolean z = next instanceof AbstractC887860YlZ;
        }
        C0Z4H<C898510Z6o> c0z4h2 = this.d;
        if (c0z4h2 != null) {
            c0z4h2.LJJIIZI(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 402));
        }
        this.f = (SearchNavDividerHelper) ViewModelProviders.of(moduleContext.LIZJ).get(SearchNavDividerHelper.class);
    }
}
