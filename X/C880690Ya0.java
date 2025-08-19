package X;

import Y.AObjectS159S0100000_21;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ug.Log;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.discover.absettings.OptimizeAutoExperiment;
import com.ss.android.ugc.aweme.discover.absettings.SearchMixAutoPlayMobFixExperiment;
import com.ss.android.ugc.aweme.discover.helper.MusicPlayHelper;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.viewmodel.SearchRecyclerViewModel;
import com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.framework.tabfeed.TabFeedManager;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0Ya0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C880690Ya0 extends BaseModule implements InterfaceC887430Yks, InterfaceC880530YZk {
    public C880680YZz d;

    @Override // X.InterfaceC887430Yks
    public final void LLIIIILZ() {
    }

    @Override // X.InterfaceC887430Yks
    public final void refresh() {
    }

    @Override // X.InterfaceC887430Yks
    public final C0Y11 LJJJ() {
        C880680YZz c880680YZz = this.d;
        if (c880680YZz == null) {
            return null;
        }
        return c880680YZz;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        super.onDetach();
        EventBusWrapper.unregister(this);
    }

    @Override // X.InterfaceC880530YZk
    public final void pauseVideo() {
        C880680YZz c880680YZz = this.d;
        if (c880680YZz != null) {
            c880680YZz.LIZJ();
        }
    }

    @Override // X.InterfaceC880530YZk
    public final void resumeVideo() {
        C880680YZz c880680YZz = this.d;
        if (c880680YZz != null) {
            c880680YZz.LIZLLL();
        }
    }

    @Override // X.InterfaceC887430Yks
    public final InterfaceC872300Y3t LIZ() {
        C880680YZz c880680YZz = this.d;
        if (c880680YZz != null) {
            return c880680YZz.d;
        }
        return null;
    }

    @Override // X.InterfaceC887430Yks
    public final a0 getScrollStateManager() {
        C880680YZz c880680YZz = this.d;
        if (c880680YZz != null) {
            return c880680YZz.e;
        }
        return null;
    }

    @Override // X.InterfaceC880530YZk
    public final void pauseMusic() {
        MusicPlayHelper musicPlayHelper;
        C880680YZz c880680YZz = this.d;
        if (c880680YZz != null && (musicPlayHelper = c880680YZz.n) != null) {
            musicPlayHelper.sl1();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onPause() {
        boolean zPush = SceneContextTracker.push(this, "onPause", "business");
        super.onPause();
        SceneContextTracker.pop(zPush);
        C880680YZz c880680YZz = this.d;
        if (c880680YZz != null) {
            c880680YZz.LIZJ();
        }
        C880680YZz c880680YZz2 = this.d;
        if (c880680YZz2 != null) {
            c880680YZz2.LJ(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onStop() {
        boolean zPush = SceneContextTracker.push(this, "onStop", "business");
        super.onStop();
        SceneContextTracker.pop(zPush);
        SearchMediaCenter.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onDestroy() {
        C880680YZz c880680YZz;
        boolean zPush = SceneContextTracker.push(this, "onDestroy", "business");
        super.onDestroy();
        SceneContextTracker.pop(zPush);
        if (OptimizeAutoExperiment.LIZ() && (c880680YZz = this.d) != null) {
            List<Object> listLIZIZ = c880680YZz.k.LIZIZ();
            if (!CollectionUtils.isEmpty(listLIZIZ)) {
                for (Object obj : listLIZIZ) {
                    if (obj instanceof C0YJ2) {
                        ((C0YJ2) obj).onPause();
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onResume() {
        Fragment fragment;
        boolean zPush = SceneContextTracker.push(this, "onResume", "business");
        super.onResume();
        SceneContextTracker.pop(zPush);
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onResume2222 ， ");
            sb.append(fragment.getUserVisibleHint());
            sb.append(" ,    ");
            sb.append(!C1678910tgM.LIZ());
            Log.d("gongcong111", StringBuilderCache.release(sb));
            if (fragment.getUserVisibleHint()) {
                Log.d("gongcong111", "onResume");
                C880680YZz c880680YZz = this.d;
                if (c880680YZz != null) {
                    c880680YZz.LIZLLL();
                }
            }
            C880680YZz c880680YZz2 = this.d;
            if (c880680YZz2 != null) {
                c880680YZz2.LJ(true);
            }
        }
    }

    @Override // X.InterfaceC887430Yks
    public final void j0(boolean z) {
        C880680YZz c880680YZz = this.d;
        if (c880680YZz != null) {
            c880680YZz.LJFF();
        }
    }

    @Subscribe
    public void onPauseSearchResultPageEvent(C880930YaO c880930YaO) {
        boolean zPush = SceneContextTracker.push(this, "onPause", "business");
        onPause();
        SceneContextTracker.pop(zPush);
    }

    @Override // X.InterfaceC887430Yks
    public void onScrollVideoEvent(C21629419e5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C880680YZz c880680YZz = this.d;
        if (c880680YZz != null) {
            c880680YZz.onScrollVideoEvent(event);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        EventBusWrapper.register(this);
    }

    @Subscribe
    public final void onStaggerVideoAutoPlay(C873320Y7r event) {
        MusicPlayHelper musicPlayHelper;
        Intrinsics.checkNotNullParameter(event, "event");
        C880680YZz c880680YZz = this.d;
        if (c880680YZz != null && (musicPlayHelper = c880680YZz.n) != null) {
            musicPlayHelper.sl1();
        }
    }

    @Subscribe
    public final void onVideoEvent(C21629419e5 event) {
        String strLJFF;
        C880680YZz c880680YZz;
        Intrinsics.checkNotNullParameter(event, "event");
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null) {
            strLJFF = C897930Z4i.LJFF(c0zhlB0);
        } else {
            strLJFF = null;
        }
        if (Intrinsics.areEqual(strLJFF, "poi")) {
            return;
        }
        C880680YZz c880680YZz2 = this.d;
        if (c880680YZz2 != null) {
            c880680YZz2.onVideoEvent(event);
        }
        if (!SearchMixAutoPlayMobFixExperiment.LIZ() && (c880680YZz = this.d) != null) {
            c880680YZz.onScrollVideoEvent(event);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void setUserVisibleHint(boolean z) {
        MusicPlayHelper musicPlayHelper;
        boolean zPush = SceneContextTracker.push(this, "setUserVisibleHint", "business");
        super.setUserVisibleHint(z);
        SceneContextTracker.pop(zPush);
        if (z) {
            boolean zPush2 = SceneContextTracker.push(this, "onResume", "business");
            onResume();
            SceneContextTracker.pop(zPush2);
            return;
        }
        boolean zPush3 = SceneContextTracker.push(this, "onPause", "business");
        onPause();
        SceneContextTracker.pop(zPush3);
        C880680YZz c880680YZz = this.d;
        if (c880680YZz == null || (musicPlayHelper = c880680YZz.n) == null || !musicPlayHelper.jl1()) {
            return;
        }
        c880680YZz.n.sl1();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object next;
        Object next2;
        RecyclerViewAbstract recyclerViewAbstractE;
        InterfaceC884120YfX interfaceC884120YfXLJJLIIIJJIZ;
        C0YR8 c0yr8LLJJIJIIJIL;
        InterfaceC887870Yla interfaceC887870Yla;
        View viewLJJIJL;
        TabFeedModel tabFeedModelW40;
        View viewLJJIJL2;
        FragmentActivity fragmentActivity;
        PageConfig pageConfig;
        String str;
        C0Z2H c0z2h;
        Object next3;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        if (C1170560gSR.LIZ(moduleContext.LIZ)) {
            return;
        }
        List<String> list = C027S.LIZ;
        String strLJFF = C897930Z4i.LJFF(moduleContext);
        if (strLJFF != null && strLJFF.length() != 0 && C027S.LIZJ.contains(strLJFF)) {
            Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
            while (true) {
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
            Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (next2 instanceof C0Z4H) {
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
            C0Z4H c0z4h = (C0Z4H) next2;
            if (interfaceC891850Ys0 != null) {
                recyclerViewAbstractE = interfaceC891850Ys0.e();
                interfaceC884120YfXLJJLIIIJJIZ = interfaceC891850Ys0.LJJLIIIJJIZ();
                c0yr8LLJJIJIIJIL = interfaceC891850Ys0.LLJJIJIIJIL();
            } else {
                recyclerViewAbstractE = null;
                interfaceC884120YfXLJJLIIIJJIZ = null;
                c0yr8LLJJIJIIJIL = null;
            }
            C874120YAt c874120YAt = moduleContext.LIZLLL;
            if (c874120YAt != null) {
                Iterator<T> it3 = c874120YAt.LIZIZ().iterator();
                while (true) {
                    if (it3.hasNext()) {
                        next3 = it3.next();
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
            C0Z2H c0z2h2 = (C0Z2H) moduleContext.LJ;
            Fragment fragment = moduleContext.LIZIZ;
            if (interfaceC891850Ys0 != null) {
                viewLJJIJL = interfaceC891850Ys0.LJJIJL();
            } else {
                viewLJJIJL = null;
            }
            C0ZHL c0zhlB0 = B0();
            if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null) {
                TabFeedManager tabFeedManagerLIZ = C1163990gHq.LIZ(fragmentActivity);
                C0ZHL c0zhlB02 = B0();
                if (c0zhlB02 != null) {
                    pageConfig = c0zhlB02.LJ;
                } else {
                    pageConfig = null;
                }
                if (!(pageConfig instanceof C0Z2H) || (c0z2h = (C0Z2H) pageConfig) == null || (str = c0z2h.LIZLLL) == null) {
                    str = "";
                }
                tabFeedModelW40 = tabFeedManagerLIZ.w40(str);
            } else {
                tabFeedModelW40 = null;
            }
            this.d = new C880680YZz(c0z2h2, fragment, viewLJJIJL, recyclerViewAbstractE, interfaceC884120YfXLJJLIIIJJIZ, tabFeedModelW40, interfaceC887870Yla, c0yr8LLJJIJIIJIL, C897930Z4i.LJFF(moduleContext));
            a0 scrollStateManager = getScrollStateManager();
            InterfaceC872300Y3t interfaceC872300Y3tLIZ = LIZ();
            C0Y11 c0y11LJJJ = LJJJ();
            if (interfaceC891850Ys0 != null) {
                viewLJJIJL2 = interfaceC891850Ys0.LJJIJL();
            } else {
                viewLJJIJL2 = null;
            }
            if (scrollStateManager != null && interfaceC872300Y3tLIZ != null && viewLJJIJL2 != null && interfaceC884120YfXLJJLIIIJJIZ != null) {
                interfaceC884120YfXLJJLIIIJJIZ.LJFF(new ViewOnAttachStateChangeListenerC1220090hkK((ViewGroup) viewLJJIJL2, interfaceC872300Y3tLIZ, c0y11LJJJ, scrollStateManager));
            }
            SearchRecyclerViewModel searchRecyclerViewModelLIZ = C0YZV.LIZ(moduleContext.LIZJ);
            if (searchRecyclerViewModelLIZ != null && (viewLJJIJL2 instanceof ViewGroup) && viewLJJIJL2 != null) {
                searchRecyclerViewModelLIZ.c = new WeakReference<>(viewLJJIJL2);
            }
            if (c0z4h != null) {
                c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 252));
            }
        }
    }
}
