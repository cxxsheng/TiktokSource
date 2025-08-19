package X;

import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.discover.absettings.AddLifeLiveTabExp;
import com.ss.android.ugc.aweme.discover.commodity.helper.CommodityHasMoreTabHelper;
import com.ss.android.ugc.aweme.discover.presenter.SearchUserProfileFragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.config.SearchCloudTabConfigSettings;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.experiment.ShowSearchIconIInProfilePageV3;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.framework.tabfeed.TabFeedManager;
import com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.settings.OrderCenterTabSettings;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gI8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1164170gI8 {
    public static InterfaceC1170470gSI LIZIZ(Context context, String str, SearchResultParam searchResultParam, TabFeedManager tabFeedManager) {
        C1165520gKJ c1165520gKJLIZJ = null;
        if (!CommodityHasMoreTabHelper.LIZ(searchResultParam.getSearchEnterParam(), false) && !Intrinsics.areEqual("search_order_center_ecom_live_channel", str) && !OrderCenterTabSettings.LIZ()) {
            ECSearchHybridService.LIZ.getClass();
            ECSearchHybridService eCSearchHybridServiceLIZ = C0YDX.LIZ();
            if (eCSearchHybridServiceLIZ != null) {
                c1165520gKJLIZJ = eCSearchHybridServiceLIZ.LIZJ(context, searchResultParam);
            }
            if (!(c1165520gKJLIZJ instanceof InterfaceC1170470gSI) || c1165520gKJLIZJ == null) {
                return new C1170420gSD(tabFeedManager, searchResultParam);
            }
            return c1165520gKJLIZJ;
        }
        return new C1170420gSD(tabFeedManager, searchResultParam);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static InterfaceC1170470gSI LIZ(final Context context, String enterSearchFrom, final SearchResultParam param, TabFeedManager tabFeedManager) {
        boolean z;
        String searchStyle;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterSearchFrom, "enterSearchFrom");
        Intrinsics.checkNotNullParameter(param, "param");
        SearchEnterParam searchEnterParam = param.getSearchEnterParam();
        if (searchEnterParam != null && searchEnterParam.isEntity() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (!z && !C1168140gOX.LIZIZ(param.getSearchEnterParam())) {
            SearchEnterParam searchEnterParam2 = param.getSearchEnterParam();
            if (searchEnterParam2 != null && searchEnterParam2.isChallengeHashtag() && C1168140gOX.LIZLLL(param.getSearchEnterParam())) {
                return LIZIZ(context, enterSearchFrom, param, tabFeedManager);
            }
            SearchEnterParam searchEnterParam3 = param.getSearchEnterParam();
            InterfaceC1170470gSI c1170420gSD = null;
            if (searchEnterParam3 != null && (searchStyle = searchEnterParam3.getSearchStyle()) != null) {
                switch (searchStyle.hashCode()) {
                    case -1039745817:
                        if (searchStyle.equals(LiveAudienceAvatarConfig.DEFAULT)) {
                            c1170420gSD = new C1170420gSD(tabFeedManager, param);
                            break;
                        }
                        break;
                    case 886289831:
                        if (searchStyle.equals("commodity_center")) {
                            c1170420gSD = LIZIZ(context, enterSearchFrom, param, tabFeedManager);
                            break;
                        }
                        break;
                    case 926934164:
                        if (searchStyle.equals("history")) {
                            c1170420gSD = new InterfaceC1170470gSI(context, param) { // from class: X.0Z5q
                                public SearchResultParam LIZ;

                                @Override // X.InterfaceC1170470gSI
                                public final CharSequence LIZ(int i) {
                                    return "观看历史";
                                }

                                @Override // X.InterfaceC1170470gSI
                                public final int LIZIZ(Object frag) {
                                    Intrinsics.checkNotNullParameter(frag, "frag");
                                    return -1;
                                }

                                @Override // X.InterfaceC1170470gSI
                                public final int LIZJ() {
                                    return 0;
                                }

                                @Override // X.InterfaceC1170470gSI
                                public final void LJ(int i, Fragment fragment) {
                                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                                }

                                @Override // X.InterfaceC1170470gSI
                                public final void LJFF(int i, ViewGroup container, Fragment fragment) {
                                    Intrinsics.checkNotNullParameter(container, "container");
                                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                                }

                                @Override // X.InterfaceC1170470gSI
                                public final long getItemId(int i) {
                                    return -1L;
                                }

                                @Override // X.InterfaceC1170470gSI
                                public final int getPageSize() {
                                    return 1;
                                }

                                @Override // X.InterfaceC1170470gSI
                                public final void setSearchResultParam(SearchResultParam searchResultParam) {
                                    this.LIZ = searchResultParam;
                                }

                                @Override // X.InterfaceC1170470gSI
                                public final Fragment LIZLLL(int i) {
                                    SearchUserProfileFragment searchUserProfileFragment = new SearchUserProfileFragment();
                                    Bundle bundle = new Bundle();
                                    bundle.putSerializable("search_key", this.LIZ);
                                    searchUserProfileFragment.setArguments(bundle);
                                    return searchUserProfileFragment;
                                }

                                {
                                    Intrinsics.checkNotNullParameter(context, "context");
                                    this.LIZ = param;
                                }
                            };
                            break;
                        }
                        break;
                    case 1216225589:
                        if (searchStyle.equals("user_profile")) {
                            c1170420gSD = new InterfaceC1170470gSI(context, param) { // from class: X.0Z5p
                                public SearchResultParam LIZ;
                                public final List<TabFeedModel> LIZIZ;

                                @Override // X.InterfaceC1170470gSI
                                public final int LIZIZ(Object frag) {
                                    Intrinsics.checkNotNullParameter(frag, "frag");
                                    return -1;
                                }

                                @Override // X.InterfaceC1170470gSI
                                public final void LJ(int i, Fragment fragment) {
                                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                                }

                                @Override // X.InterfaceC1170470gSI
                                public final void LJFF(int i, ViewGroup container, Fragment fragment) {
                                    Intrinsics.checkNotNullParameter(container, "container");
                                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                                }

                                @Override // X.InterfaceC1170470gSI
                                public final int getPageSize() {
                                    return this.LIZIZ.size();
                                }

                                @Override // X.InterfaceC1170470gSI
                                public final int LIZJ() {
                                    String authorId;
                                    SearchEnterParam searchEnterParam4;
                                    C0ZA5 c0za5 = C0ZA5.LIZ;
                                    IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
                                    SearchResultParam searchResultParam = this.LIZ;
                                    if (searchResultParam != null && (searchEnterParam4 = searchResultParam.getSearchEnterParam()) != null) {
                                        authorId = searchEnterParam4.getAuthorId();
                                    } else {
                                        authorId = null;
                                    }
                                    boolean zIsMe = iAccountUserServiceUserService.isMe(authorId);
                                    c0za5.getClass();
                                    if (zIsMe && !ShowSearchIconIInProfilePageV3.LIZIZ()) {
                                        Iterator it = C0ZA5.LIZ(zIsMe).iterator();
                                        int i = 0;
                                        while (true) {
                                            if (!it.hasNext()) {
                                                break;
                                            }
                                            if (Intrinsics.areEqual(((TabFeedModel) it.next()).tabType, "liked")) {
                                                if (i >= 0) {
                                                    return i;
                                                }
                                            } else {
                                                i++;
                                            }
                                        }
                                    }
                                    return 0;
                                }

                                @Override // X.InterfaceC1170470gSI
                                public final void setSearchResultParam(SearchResultParam searchResultParam) {
                                    this.LIZ = searchResultParam;
                                }

                                @Override // X.InterfaceC1170470gSI
                                public final CharSequence LIZ(int i) {
                                    return this.LIZIZ.get(i).tabName;
                                }

                                @Override // X.InterfaceC1170470gSI
                                public final Fragment LIZLLL(int i) {
                                    SearchUserProfileFragment searchUserProfileFragment = new SearchUserProfileFragment();
                                    Bundle bundle = new Bundle();
                                    bundle.putSerializable("search_key", this.LIZ);
                                    searchUserProfileFragment.setArguments(bundle);
                                    return searchUserProfileFragment;
                                }

                                @Override // X.InterfaceC1170470gSI
                                public final long getItemId(int i) {
                                    Integer numValueOf;
                                    String str = this.LIZIZ.get(i).tabType;
                                    if (str != null && (numValueOf = Integer.valueOf(str.hashCode())) != null) {
                                        return numValueOf.intValue();
                                    }
                                    return -1L;
                                }

                                {
                                    String authorId;
                                    SearchEnterParam searchEnterParam4;
                                    Intrinsics.checkNotNullParameter(context, "context");
                                    this.LIZ = param;
                                    C0ZA5 c0za5 = C0ZA5.LIZ;
                                    IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
                                    SearchResultParam searchResultParam = this.LIZ;
                                    if (searchResultParam != null && (searchEnterParam4 = searchResultParam.getSearchEnterParam()) != null) {
                                        authorId = searchEnterParam4.getAuthorId();
                                    } else {
                                        authorId = null;
                                    }
                                    boolean zIsMe = iAccountUserServiceUserService.isMe(authorId);
                                    c0za5.getClass();
                                    this.LIZIZ = C0ZA5.LIZ(zIsMe);
                                }
                            };
                            break;
                        }
                        break;
                }
            }
            if (Intrinsics.areEqual(param.getSugType(), "poi_enrich_sug") && Intrinsics.areEqual(param.targetTab, "poi") && tabFeedManager != null) {
                tabFeedManager.dl1(1, "poi");
            }
            if (c1170420gSD == null) {
                SearchEnterParam searchEnterParam4 = param.getSearchEnterParam();
                if (!C1168140gOX.LJIIIZ(searchEnterParam4) && !C1168140gOX.LJIIL(searchEnterParam4)) {
                    if (C1168140gOX.LIZLLL(searchEnterParam4)) {
                        c1170420gSD = LIZIZ(context, enterSearchFrom, param, tabFeedManager);
                    } else if (!C1168140gOX.LJIILJJIL(searchEnterParam4) || AddLifeLiveTabExp.LIZ(searchEnterParam4)) {
                        c1170420gSD = new C1170420gSD(tabFeedManager, param);
                    } else {
                        c1170420gSD = new InterfaceC1170470gSI(context, param) { // from class: X.0gS0
                            public static final List<TabFeedModel> LIZJ = CollectionsKt__CollectionsKt.mutableListOf(new TabFeedModel("poi", "地点", 7));
                            public final Context LIZ;
                            public SearchResultParam LIZIZ;

                            @Override // X.InterfaceC1170470gSI
                            public final int LIZIZ(Object frag) {
                                Intrinsics.checkNotNullParameter(frag, "frag");
                                return -1;
                            }

                            @Override // X.InterfaceC1170470gSI
                            public final int LIZJ() {
                                return 0;
                            }

                            @Override // X.InterfaceC1170470gSI
                            public final void LJ(int i, Fragment fragment) {
                                Intrinsics.checkNotNullParameter(fragment, "fragment");
                            }

                            @Override // X.InterfaceC1170470gSI
                            public final void LJFF(int i, ViewGroup container, Fragment fragment) {
                                Intrinsics.checkNotNullParameter(container, "container");
                                Intrinsics.checkNotNullParameter(fragment, "fragment");
                            }

                            @Override // X.InterfaceC1170470gSI
                            public final long getItemId(int i) {
                                return -1L;
                            }

                            @Override // X.InterfaceC1170470gSI
                            public final int getPageSize() {
                                return 1;
                            }

                            @Override // X.InterfaceC1170470gSI
                            public final void setSearchResultParam(SearchResultParam searchResultParam) {
                                this.LIZIZ = searchResultParam;
                            }

                            @Override // X.InterfaceC1170470gSI
                            public final CharSequence LIZ(int i) {
                                String string = this.LIZ.getString(R.string.__res_0x7f116862);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                return string;
                            }

                            @Override // X.InterfaceC1170470gSI
                            public final Fragment LIZLLL(int i) {
                                FragmentActivity fragmentActivity;
                                Object objLIZ;
                                TabFeedModel tabFeedModel = LIZJ.get(0);
                                Fragment fragment = null;
                                if (SearchCloudTabConfigSettings.LJFF(tabFeedModel)) {
                                    Context context2 = this.LIZ;
                                    if (context2 instanceof FragmentActivity) {
                                        fragmentActivity = (FragmentActivity) context2;
                                    } else {
                                        fragmentActivity = null;
                                    }
                                    if (tabFeedModel != null) {
                                        InterfaceC1170300gS1 interfaceC1170300gS1LIZ = SearchCloudTabConfigSettings.LIZ(tabFeedModel);
                                        if (interfaceC1170300gS1LIZ != null) {
                                            objLIZ = interfaceC1170300gS1LIZ.LIZ(tabFeedModel, fragmentActivity);
                                        } else {
                                            objLIZ = null;
                                        }
                                        if (objLIZ instanceof Fragment) {
                                            fragment = (Fragment) objLIZ;
                                        }
                                    }
                                }
                                Bundle bundle = new Bundle();
                                bundle.putSerializable("search_key", this.LIZIZ);
                                if (fragment != null) {
                                    fragment.setArguments(bundle);
                                }
                                return fragment;
                            }

                            {
                                Intrinsics.checkNotNullParameter(context, "context");
                                this.LIZ = context;
                                this.LIZIZ = param;
                                Lazy lazy = SearchCloudTabConfigSettings.LIZ;
                                SearchCloudTabConfigSettings.LJ(LIZJ);
                            }
                        };
                    }
                } else {
                    c1170420gSD = new InterfaceC1170470gSI(context, param) { // from class: X.0Z5p
                        public SearchResultParam LIZ;
                        public final List<TabFeedModel> LIZIZ;

                        @Override // X.InterfaceC1170470gSI
                        public final int LIZIZ(Object frag) {
                            Intrinsics.checkNotNullParameter(frag, "frag");
                            return -1;
                        }

                        @Override // X.InterfaceC1170470gSI
                        public final void LJ(int i, Fragment fragment) {
                            Intrinsics.checkNotNullParameter(fragment, "fragment");
                        }

                        @Override // X.InterfaceC1170470gSI
                        public final void LJFF(int i, ViewGroup container, Fragment fragment) {
                            Intrinsics.checkNotNullParameter(container, "container");
                            Intrinsics.checkNotNullParameter(fragment, "fragment");
                        }

                        @Override // X.InterfaceC1170470gSI
                        public final int getPageSize() {
                            return this.LIZIZ.size();
                        }

                        @Override // X.InterfaceC1170470gSI
                        public final int LIZJ() {
                            String authorId;
                            SearchEnterParam searchEnterParam42;
                            C0ZA5 c0za5 = C0ZA5.LIZ;
                            IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
                            SearchResultParam searchResultParam = this.LIZ;
                            if (searchResultParam != null && (searchEnterParam42 = searchResultParam.getSearchEnterParam()) != null) {
                                authorId = searchEnterParam42.getAuthorId();
                            } else {
                                authorId = null;
                            }
                            boolean zIsMe = iAccountUserServiceUserService.isMe(authorId);
                            c0za5.getClass();
                            if (zIsMe && !ShowSearchIconIInProfilePageV3.LIZIZ()) {
                                Iterator it = C0ZA5.LIZ(zIsMe).iterator();
                                int i = 0;
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    if (Intrinsics.areEqual(((TabFeedModel) it.next()).tabType, "liked")) {
                                        if (i >= 0) {
                                            return i;
                                        }
                                    } else {
                                        i++;
                                    }
                                }
                            }
                            return 0;
                        }

                        @Override // X.InterfaceC1170470gSI
                        public final void setSearchResultParam(SearchResultParam searchResultParam) {
                            this.LIZ = searchResultParam;
                        }

                        @Override // X.InterfaceC1170470gSI
                        public final CharSequence LIZ(int i) {
                            return this.LIZIZ.get(i).tabName;
                        }

                        @Override // X.InterfaceC1170470gSI
                        public final Fragment LIZLLL(int i) {
                            SearchUserProfileFragment searchUserProfileFragment = new SearchUserProfileFragment();
                            Bundle bundle = new Bundle();
                            bundle.putSerializable("search_key", this.LIZ);
                            searchUserProfileFragment.setArguments(bundle);
                            return searchUserProfileFragment;
                        }

                        @Override // X.InterfaceC1170470gSI
                        public final long getItemId(int i) {
                            Integer numValueOf;
                            String str = this.LIZIZ.get(i).tabType;
                            if (str != null && (numValueOf = Integer.valueOf(str.hashCode())) != null) {
                                return numValueOf.intValue();
                            }
                            return -1L;
                        }

                        {
                            String authorId;
                            SearchEnterParam searchEnterParam42;
                            Intrinsics.checkNotNullParameter(context, "context");
                            this.LIZ = param;
                            C0ZA5 c0za5 = C0ZA5.LIZ;
                            IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
                            SearchResultParam searchResultParam = this.LIZ;
                            if (searchResultParam != null && (searchEnterParam42 = searchResultParam.getSearchEnterParam()) != null) {
                                authorId = searchEnterParam42.getAuthorId();
                            } else {
                                authorId = null;
                            }
                            boolean zIsMe = iAccountUserServiceUserService.isMe(authorId);
                            c0za5.getClass();
                            this.LIZIZ = C0ZA5.LIZ(zIsMe);
                        }
                    };
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SearchContainerFragment create PageProvider: ");
            sb.append(c1170420gSD);
            sb.append('.');
            C1181120gjT.LIZLLL("SearchLog", StringBuilderCache.release(sb));
            return c1170420gSD;
        }
        C1181120gjT.LIZLLL("SearchLog", "SearchContainerFragment create PageProvider: NormalSearchPageProvider.");
        return new C1170420gSD(tabFeedManager, param);
    }
}
