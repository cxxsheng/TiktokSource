package X;

import Y.AObjectS159S0100000_21;
import android.content.Context;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.commercialize.model.SearchData;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.feed.model.AdQpons;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.gold.newgold.SearchNewGoldTaskViewModel;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0Ycg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C882350Ycg extends BaseModule {
    public C882360Ych d;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onResume() {
        boolean zPush = SceneContextTracker.push(this, "onResume", "business");
        super.onResume();
        SceneContextTracker.pop(zPush);
    }

    public final void I0() {
        C0Z14 c0z14LIZ;
        SearchResultParam searchResultParam;
        String str;
        Object next;
        ViewGroup viewGroupU;
        C882360Ych c882360Ych;
        SearchNewGoldTaskViewModel searchNewGoldTaskViewModel;
        C0Z2H c0z2h;
        InterfaceC897950Z4k interfaceC897950Z4k;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (c0z14LIZ = C0YSH.LIZ(c0zhlB0.LIZIZ)) != null && (searchResultParam = c0z14LIZ.a) != null) {
            ActivityResultCaller activityResultCaller = c0zhlB0.LIZIZ;
            Object obj = null;
            if ((activityResultCaller instanceof InterfaceC897950Z4k) && (interfaceC897950Z4k = (InterfaceC897950Z4k) activityResultCaller) != null) {
                interfaceC897950Z4k.getPageIndex();
            }
            Context context = c0zhlB0.LIZ;
            Fragment fragment = c0zhlB0.LIZIZ;
            FragmentActivity fragmentActivity = c0zhlB0.LIZJ;
            PageConfig pageConfig = c0zhlB0.LJ;
            if ((pageConfig instanceof C0Z2H) && (c0z2h = (C0Z2H) pageConfig) != null) {
                str = c0z2h.LIZLLL;
            } else {
                str = null;
            }
            this.d = new C882360Ych(context, fragment, fragmentActivity, searchResultParam, str);
            Iterator<T> it = c0zhlB0.LIZLLL.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof C0YZ5) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof C0YZ5) {
                obj = next;
            }
            C0YZ5 c0yz5 = (C0YZ5) obj;
            if (c0yz5 != null && (viewGroupU = c0yz5.U()) != null && (c882360Ych = this.d) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupU, c882360Ych.LIZ());
                viewGroupU.addView(c882360Ych.LIZ(), new ViewGroup.LayoutParams(-1, -2));
                if (c882360Ych.LJII == null) {
                    c882360Ych.LJII = new C1166570gM0(c882360Ych.LIZ(), c882360Ych.LIZIZ, c882360Ych.LIZJ, c882360Ych.LJ);
                }
                C1166570gM0 c1166570gM0 = c882360Ych.LJII;
                if (c1166570gM0 != null && (searchNewGoldTaskViewModel = c1166570gM0.LIZJ) != null) {
                    searchNewGoldTaskViewModel.Zk1(c882360Ych.LIZLLL);
                }
            }
        }
    }

    public final void J0(C898510Z6o c898510Z6o) {
        CopyOnWriteArrayList<BusinessDataItem> businessData;
        Aweme aweme;
        BaseFlowFeed baseFlowFeed;
        DynamicPatch dynamicPatch;
        List<Aweme> awemeList;
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (c898510Z6o != null && (businessData = c898510Z6o.getBusinessData()) != null) {
            Iterator<BusinessDataItem> it = businessData.iterator();
            while (it.hasNext()) {
                BusinessDataItem next = it.next();
                Object data = next.getData();
                if ((data instanceof SearchDynamicPatch) && (dynamicPatch = (DynamicPatch) data) != null && (awemeList = dynamicPatch.getAwemeList()) != null) {
                    Iterator<T> it2 = awemeList.iterator();
                    while (it2.hasNext()) {
                        K0(this, booleanRef, (Aweme) it2.next());
                        if (booleanRef.element) {
                            return;
                        }
                    }
                }
                Object data2 = next.getData();
                if ((data2 instanceof SearchMixFeed) && (baseFlowFeed = (BaseFlowFeed) data2) != null) {
                    aweme = baseFlowFeed.getAweme();
                } else {
                    aweme = null;
                }
                K0(this, booleanRef, aweme);
                if (booleanRef.element) {
                    return;
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C0Z12) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C0Z12)) {
            next = null;
        }
        C0Z12 c0z12 = (C0Z12) next;
        if (c0z12 != null) {
            c0z12.LJLLILLLL(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 245));
        }
        if (C218100m0.LIZ) {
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
            if (next2 instanceof C0Z4H) {
                obj = next2;
            }
            C0Z4H c0z4h = (C0Z4H) obj;
            if (c0z4h != null) {
                c0z4h.LJJJJJ(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 246));
            }
        }
    }

    public static final void K0(C882350Ycg c882350Ycg, Ref.BooleanRef booleanRef, Aweme aweme) {
        String qponBonusCoinText;
        C1166570gM0 c1166570gM0;
        SearchNewGoldTaskViewModel searchNewGoldTaskViewModel;
        SearchData searchAdData;
        List<AdQpons> adQpons;
        AdQpons adQpons2;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ == null || (searchAdData = awemeRawAdLIZIZ.getSearchAdData()) == null || (adQpons = searchAdData.getAdQpons()) == null || (adQpons2 = (AdQpons) CollectionsKt___CollectionsKt.firstOrNull((List) adQpons)) == null || (qponBonusCoinText = adQpons2.getQponBonusCoinText()) == null) {
            qponBonusCoinText = "";
        }
        if (StringExtKt.isNotNullOrEmpty(qponBonusCoinText)) {
            C882360Ych c882360Ych = c882350Ycg.d;
            if (c882360Ych != null && (c1166570gM0 = c882360Ych.LJII) != null && (searchNewGoldTaskViewModel = c1166570gM0.LIZJ) != null) {
                searchNewGoldTaskViewModel.o = qponBonusCoinText;
            }
            booleanRef.element = true;
        }
    }
}
