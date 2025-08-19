package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdInfo;
import com.ss.android.ugc.aweme.discover.absettings.SearchUserProfileEnterFromFix;
import com.ss.android.ugc.aweme.discover.model.SearchUserAweme;
import com.ss.android.ugc.aweme.discover.model.SearchUserAwemeList;
import com.ss.android.ugc.aweme.discover.model.request.SearchUserProfileListRequest;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.filter.FilterOption;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z1j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C897160Z1j extends AbstractC897200Z1n<Aweme, SearchUserAwemeList> implements InterfaceC897190Z1m {
    public final String a;
    public final String b;
    public String c;
    public boolean d;
    public final int e;

    @Override // X.AbstractC897200Z1n
    public final int LJJJJJ() {
        return this.e;
    }

    @Override // X.InterfaceC897190Z1m
    public final boolean LIZ() {
        if (this.d) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        SearchUserAwemeList searchUserAwemeList = (SearchUserAwemeList) this.mData;
        if (searchUserAwemeList == null || !searchUserAwemeList.getHasMore()) {
            return false;
        }
        return true;
    }

    public final void LJJLL() {
        if (isHasMore()) {
            return;
        }
        Aweme aweme = new Aweme();
        aweme.setAid("jump_general_place_holder");
        aweme.setAwemeType(-10);
        try {
            LJJIJIIJIL().Yk1(aweme);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.pre.sea21", "ait", "java/lang/Throwable", ProfileManager.VERSION);
            AbstractC897200Z1n.LJJI(this, th);
        }
    }

    @Override // X.AbstractC897200Z1n, X.C0G80
    /* renamed from: LJJZ, reason: merged with bridge method [inline-methods] */
    public final void handleData(SearchUserAwemeList searchUserAwemeList) {
        try {
            super.handleData(searchUserAwemeList);
            LJJZZI(searchUserAwemeList);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.pre.sea444", "hd", "java/lang/Throwable", ProfileManager.VERSION);
            C0Z5W c0z5wLIZ = C888730Ymy.LIZ(hashCode(), C888370YmO.class);
            c0z5wLIZ.LJFF();
            c0z5wLIZ.LJ(this);
            c0z5wLIZ.LJI(new C0Z5Z() { // from class: X.0Z1k
                @Override // X.C0Z5Y
                public final void LIZIZ(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    this.LIZIZ.mData = null;
                }
            });
            c0z5wLIZ.LIZLLL(th);
        }
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (LJJLJLI()) {
            if (params.length == 1) {
                LJJZZIII(LJJII(params), 0, 0, "", this.option, LJJJIL());
                return;
            }
            String strLJJII = LJJII(params);
            Object obj = params[1];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
            LJJZZIII(strLJJII, 0, ((Integer) obj).intValue(), "", this.option, LJJJIL());
            return;
        }
        if (params.length == 1) {
            LJJZZIII(this.c, 0, 0, "", this.option, LJJJIL());
            return;
        }
        String strLJJII2 = LJJII(params);
        Object obj2 = params[2];
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
        LJJZZIII(strLJJII2, 0, ((Integer) obj2).intValue(), "", this.option, LJJJIL());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        int cursor = 0;
        if (LJJLJLI()) {
            if (params.length == 1) {
                String strLJJII = LJJII(params);
                if (!isDataEmpty()) {
                    cursor = ((SearchUserAwemeList) this.mData).getCursor();
                }
                String strLJJJJ = LJJJJ();
                Intrinsics.checkNotNull(strLJJJJ);
                LJJZZIII(strLJJII, cursor, 1, strLJJJJ, this.option, LJJJIL());
                return;
            }
            String strLJJII2 = LJJII(params);
            if (!isDataEmpty()) {
                cursor = ((SearchUserAwemeList) this.mData).getCursor();
            }
            String strLJJJJ2 = LJJJJ();
            Intrinsics.checkNotNull(strLJJJJ2);
            LJJZZIII(strLJJII2, cursor, 1, strLJJJJ2, this.option, LJJJIL());
            return;
        }
        if (params.length == 1) {
            String str = this.c;
            if (!isDataEmpty()) {
                cursor = ((SearchUserAwemeList) this.mData).getCursor();
            }
            String strLJJJJ3 = LJJJJ();
            Intrinsics.checkNotNull(strLJJJJ3);
            LJJZZIII(str, cursor, 1, strLJJJJ3, this.option, LJJJIL());
            return;
        }
        String strLJJII3 = LJJII(params);
        if (!isDataEmpty()) {
            cursor = ((SearchUserAwemeList) this.mData).getCursor();
        }
        String strLJJJJ4 = LJJJJ();
        Intrinsics.checkNotNull(strLJJJJ4);
        LJJZZIII(strLJJII3, cursor, 1, strLJJJJ4, this.option, LJJJIL());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJZZI(SearchUserAwemeList searchUserAwemeList) {
        int size;
        SearchUserAwemeList searchUserAwemeList2;
        List<SearchUserAweme> awemeList;
        if (searchUserAwemeList == 0) {
            return;
        }
        boolean zIsEmpty = CollectionUtils.isEmpty(searchUserAwemeList.getAwemeList());
        this.mIsNewDataEmpty = zIsEmpty;
        boolean z = true;
        if (!zIsEmpty) {
            List<SearchUserAweme> awemeList2 = searchUserAwemeList.getAwemeList();
            Intrinsics.checkNotNull(awemeList2);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(awemeList2, 10));
            Iterator<T> it = awemeList2.iterator();
            while (it.hasNext()) {
                Aweme awemeLIZ = ((SearchUserAweme) it.next()).LIZ();
                Intrinsics.checkNotNull(awemeLIZ);
                arrayList.add(awemeLIZ);
            }
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            int size2 = mutableList.size();
            for (int i = 0; i < size2; i++) {
                Object obj = mutableList.get(i);
                Aweme awemeLLIIIZ = AwemeService.LJIJI().LLIIIZ((Aweme) obj);
                if (awemeLLIIIZ != null) {
                    obj = awemeLLIIIZ;
                }
                T t2 = this.mData;
                if (t2 != 0 && ((SearchUserAwemeList) t2).getAwemeList() != null && (searchUserAwemeList2 = (SearchUserAwemeList) this.mData) != null && (awemeList = searchUserAwemeList2.getAwemeList()) != null) {
                    size = awemeList.size();
                } else {
                    size = 0;
                }
                Aweme aweme = (Aweme) obj;
                aweme.setRequestId(LJJJ());
                IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(aweme.getAid());
                sb.append('9');
                iRequestIdServiceLJ.LIZJ(size + i, StringBuilderCache.release(sb), LJJJ());
                mutableList.set(i, obj);
                aweme.setAwemePosition(i);
            }
            if (searchUserAwemeList.LJIJJ() != null) {
                SearchAdInfo searchAdInfoLJIJJ = searchUserAwemeList.LJIJJ();
                Intrinsics.checkNotNull(searchAdInfoLJIJJ);
                searchAdInfoLJIJJ.getAdInfoList();
            }
            int i2 = this.mListQueryType;
            if (i2 != 1) {
                if (i2 == 4) {
                    LJIIZILJ(null, mutableList);
                    SearchUserAwemeList searchUserAwemeList3 = (SearchUserAwemeList) this.mData;
                    if (!searchUserAwemeList.getHasMore() || !((SearchUserAwemeList) this.mData).getHasMore()) {
                        z = false;
                    }
                    searchUserAwemeList3.setHasMore(z);
                    ((SearchUserAwemeList) this.mData).setCursor(searchUserAwemeList.getCursor());
                    return;
                }
                return;
            }
            this.mData = searchUserAwemeList;
            LJJLIIIJ(null, mutableList);
            return;
        }
        if (this.mListQueryType == 1) {
            this.mData = searchUserAwemeList;
            LJIL(null);
        }
        T t3 = this.mData;
        if (t3 != 0) {
            ((SearchUserAwemeList) t3).setHasMore(false);
        }
    }

    public C897160Z1j(String fromUser, String searchChannel) {
        Intrinsics.checkNotNullParameter(fromUser, "fromUser");
        Intrinsics.checkNotNullParameter(searchChannel, "searchChannel");
        this.a = fromUser;
        this.b = searchChannel;
        this.e = 4;
    }

    public final void LJJZZIII(final String str, final int i, final int i2, final String str2, final FilterOption filterOption, final String str3) {
        SearchEnterParam searchEnterParam;
        if (((Boolean) SearchUserProfileEnterFromFix.LIZ.getValue()).booleanValue()) {
            SearchResultParam searchResultParamLJJJJI = LJJJJI();
            if (searchResultParamLJJJJI != null) {
                searchEnterParam = searchResultParamLJJJJI.getSearchEnterParam();
            } else {
                searchEnterParam = null;
            }
            if (C1168140gOX.LJIIIZ(searchEnterParam)) {
                str3 = "personal_homepage";
            }
        }
        this.c = str;
        this.d = false;
        this.option = C1179720ghD.LIZ(filterOption);
        AbstractCallableC897150Z1i abstractCallableC897150Z1i = new AbstractCallableC897150Z1i(this, str, i, i2, str2, filterOption, str3) { // from class: X.0Z5T
            public final String c;
            public final int d;
            public final int e;
            public final String f;
            public final int g;
            public final FilterOption h;
            public final String i;
            public final /* synthetic */ C897160Z1j j;

            @Override // X.AbstractCallableC897150Z1i
            public final Object LIZJ() {
                String option;
                String str4;
                String option2;
                SearchUserProfileListRequest searchUserProfileListRequest = new SearchUserProfileListRequest(this.c);
                searchUserProfileListRequest.LJJJIL(this.d);
                searchUserProfileListRequest.LJIILL(10);
                searchUserProfileListRequest.LJJJJJ(UGCMonitor.TYPE_VIDEO);
                searchUserProfileListRequest.LJJJ(this.j.a);
                searchUserProfileListRequest.LJJIJIIJI(this.j.LJJJJIZL());
                searchUserProfileListRequest.LJJJJI(this.e);
                searchUserProfileListRequest.LJJJI(this.j.LJJIIZI());
                searchUserProfileListRequest.LJJIIZI(this.f);
                searchUserProfileListRequest.LJJIL(this.g);
                searchUserProfileListRequest.LJJIZ(C1179720ghD.LIZIZ(this.h));
                FilterOption filterOption2 = this.j.option;
                String str5 = "0";
                if (filterOption2 == null || (option = filterOption2.getOption("sort_type")) == null) {
                    option = "0";
                }
                searchUserProfileListRequest.LJJJJIZL(option);
                FilterOption filterOption3 = this.j.option;
                if (filterOption3 != null && (option2 = filterOption3.getOption("publish_time")) != null) {
                    str5 = option2;
                }
                searchUserProfileListRequest.LJJJJ(str5);
                searchUserProfileListRequest.LJIJ(this.i);
                searchUserProfileListRequest.LJJIIZ(this.j.b);
                String str6 = this.j.b;
                if (Intrinsics.areEqual(str6, "aweme_personal_home_video")) {
                    str4 = "contents";
                } else if (Intrinsics.areEqual(str6, "aweme_favorite_video")) {
                    str4 = "liked";
                } else {
                    str4 = "";
                }
                searchUserProfileListRequest.LJJII(str4);
                return this.j.LJJJJL(searchUserProfileListRequest);
            }

            {
                Intrinsics.checkNotNullParameter(str2, "searchId");
                Intrinsics.checkNotNullParameter(str3, "enterFrom");
                this.j = this;
                this.c = str;
                this.d = i;
                this.e = i2;
                this.f = str2;
                this.g = 0;
                this.h = filterOption;
                this.i = str3;
            }
        };
        abstractCallableC897150Z1i.b = LJJJJI();
        LJJJJZI(abstractCallableC897150Z1i);
        C1008460cEz.LIZIZ().LIZ(this.mHandler, abstractCallableC897150Z1i, 0);
    }
}
