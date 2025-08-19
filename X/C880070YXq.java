package X;

import Y.AObjectS159S0100000_21;
import android.text.TextUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0YXq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C880070YXq extends BaseModule {
    public C880080YXr d;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        super.onDetach();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        EventBusWrapper.register(this);
    }

    public static void I0(C898510Z6o c898510Z6o) {
        IAwemeService iAwemeServiceLJIJI;
        CopyOnWriteArrayList<BusinessDataItem> businessData = c898510Z6o.getBusinessData();
        if (businessData != null) {
            Iterator<BusinessDataItem> it = businessData.iterator();
            while (it.hasNext()) {
                Object data = it.next().getData();
                if ((data instanceof SearchMixFeed) && (iAwemeServiceLJIJI = AwemeService.LJIJI()) != null) {
                    iAwemeServiceLJIJI.LLIIIZ(((BaseFlowFeed) data).getAweme());
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        C0YR8 c0yr8LLJJIJIIJIL;
        InterfaceC887870Yla interfaceC887870Yla;
        Object next2;
        Object next3;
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
        if (!(next instanceof InterfaceC891850Ys0)) {
            next = null;
        }
        InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) next;
        if (interfaceC891850Ys0 != null) {
            c0yr8LLJJIJIIJIL = interfaceC891850Ys0.LLJJIJIIJIL();
        } else {
            c0yr8LLJJIJIIJIL = null;
        }
        C874120YAt c874120YAt = moduleContext.LIZLLL;
        if (c874120YAt != null) {
            Iterator<T> it2 = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it2.hasNext()) {
                    next3 = it2.next();
                    if (next3 instanceof InterfaceC887870Yla) {
                        break;
                    }
                } else {
                    next3 = null;
                    break;
                }
            }
            if (!(next3 instanceof InterfaceC887870Yla)) {
                next3 = null;
            }
            interfaceC887870Yla = (InterfaceC887870Yla) next3;
        } else {
            interfaceC887870Yla = null;
        }
        this.d = new C880080YXr(interfaceC887870Yla, c0yr8LLJJIJIIJIL);
        Iterator<T> it3 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it3.hasNext()) {
                next2 = it3.next();
                if (next2 instanceof C0Z4H) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (next2 instanceof C0Z4H) {
            obj = next2;
        }
        C0Z4H c0z4h = (C0Z4H) obj;
        if (c0z4h != null) {
            c0z4h.LJJJJJ(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 0));
        }
    }

    @Subscribe
    public final void onVideoEvent(C21629419e5 event) {
        C880080YXr c880080YXr;
        String str;
        Aweme awemeById;
        List<Object> listLIZIZ;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 13 && (c880080YXr = this.d) != null) {
            Object obj = event.LIZIZ;
            if (obj instanceof String) {
                str = (String) obj;
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str) && c880080YXr.LIZ != null && (awemeById = AwemeService.LJIJI().getAwemeById(str)) != null) {
                for (Object obj2 : c880080YXr.LIZ.LJJIIZ()) {
                    if (obj2 instanceof SearchMixFeed) {
                        if (obj2 != null) {
                            SearchMixFeed searchMixFeed = (SearchMixFeed) obj2;
                            if (searchMixFeed.getDynamicPatch() != null && !CollectionUtils.isEmpty(searchMixFeed.getDynamicPatch().getAwemeList())) {
                                for (Aweme aweme : searchMixFeed.getDynamicPatch().getAwemeList()) {
                                    if (str.equals(aweme.getAid()) && awemeById.getStatistics() != null) {
                                        aweme.setUserDigg(awemeById.getUserDigg());
                                        aweme.setStatistics(awemeById.getStatistics());
                                    }
                                }
                            }
                        }
                        BaseFlowFeed baseFlowFeed = (BaseFlowFeed) obj2;
                        if (baseFlowFeed.getAweme() != null && str.equals(baseFlowFeed.getAweme().getAid())) {
                            baseFlowFeed.getAweme().setUserDigg(awemeById.getUserDigg());
                            baseFlowFeed.getAweme().setStatistics(awemeById.getStatistics());
                        }
                    } else if ((obj2 instanceof DynamicCardData) && obj2 != null) {
                        DynamicCardData dynamicCardData = (DynamicCardData) obj2;
                        if (dynamicCardData.getDynamicPatch() != null && !CollectionUtils.isEmpty(dynamicCardData.getDynamicPatch().getAwemeList())) {
                            for (Aweme aweme2 : dynamicCardData.getDynamicPatch().getAwemeList()) {
                                if (str.equals(aweme2.getAid()) && awemeById.getStatistics() != null) {
                                    aweme2.setUserDigg(awemeById.getUserDigg());
                                    aweme2.setStatistics(awemeById.getStatistics());
                                }
                            }
                        }
                    }
                }
                C0YR8 c0yr8 = c880080YXr.LIZIZ;
                if (c0yr8 != null && (listLIZIZ = c0yr8.LIZIZ()) != null) {
                    for (int i = 0; i < listLIZIZ.size(); i++) {
                        Object obj3 = listLIZIZ.get(i);
                        if (obj3 instanceof AbstractC874350YBq) {
                            ((AbstractC874350YBq) obj3).w2();
                        } else if (obj3 instanceof InterfaceC887930Ylg) {
                            ((InterfaceC887930Ylg) obj3).l0();
                        } else if (obj3 instanceof C0YVT) {
                            C0YVT c0yvt = (C0YVT) obj3;
                            if (c0yvt.LLIIIZ() != null) {
                                c0yvt.LLIIIZ().l0();
                            }
                        }
                    }
                }
            }
        }
    }
}
