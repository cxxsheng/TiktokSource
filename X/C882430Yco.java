package X;

import Y.AObjectS159S0100000_21;
import android.os.Message;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchGeneralFeedModel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.ExtensionKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.SearchMergedLogData;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Yco, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C882430Yco extends SearchGeneralFeedModel implements C0LMX {
    public FeedModel j;
    public InterfaceC1195610h6q k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS159S0100000_21 f2613m;

    @Override // X.AbstractC888670Yms
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.AbstractC888670Yms
    public final boolean isHasMore() {
        InterfaceC1195610h6q interfaceC1195610h6q = this.k;
        if (interfaceC1195610h6q == null || !interfaceC1195610h6q.isHasMore()) {
            return false;
        }
        return true;
    }

    @Override // X.C0LMX
    public final List<Aweme> getAwemeList() {
        Iterable iterableEmptyList;
        Boolean boolValueOf;
        DynamicPatch dynamicPatch;
        List<Aweme> awemeList;
        List<Aweme> awemeList2;
        SearchAggregateCommodity searchAggregateCommodity;
        Integer resultType;
        List<SearchUser> users;
        SearchUser searchUser;
        Aweme liveInfo;
        FeedModel feedModel = this.j;
        if (feedModel == null || (iterableEmptyList = feedModel.getBusinessData()) == null) {
            iterableEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterableEmptyList) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            BusinessDataItem businessDataItem = (BusinessDataItem) it.next();
            Aweme aweme = null;
            if (businessDataItem.getData() instanceof SearchAggregateCommodity) {
                Object data = businessDataItem.getData();
                if ((data instanceof SearchAggregateCommodity) && (searchAggregateCommodity = (SearchAggregateCommodity) data) != null) {
                    Integer resultType2 = searchAggregateCommodity.getResultType();
                    if (((resultType2 != null && resultType2.intValue() == 2) || ((resultType = searchAggregateCommodity.getResultType()) != null && resultType.intValue() == 6)) && searchAggregateCommodity.getAweme() != null) {
                        aweme = searchAggregateCommodity.getAweme();
                        Intrinsics.checkNotNull(aweme);
                    } else {
                        Integer resultType3 = searchAggregateCommodity.getResultType();
                        if (resultType3 != null && resultType3.intValue() == 9 && (users = searchAggregateCommodity.getUsers()) != null && (searchUser = (SearchUser) CollectionsKt___CollectionsKt.getOrNull(users, 0)) != null && (liveInfo = searchUser.getLiveInfo()) != null) {
                            if (liveInfo.getSearchLogData() == null) {
                                SearchMergedLogData searchMergedLogData = new SearchMergedLogData();
                                JSONObject jSONObjectLIZJ = C875690YGu.LIZJ(searchAggregateCommodity, LJIL());
                                Iterator<String> itKeys = jSONObjectLIZJ.keys();
                                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                                while (itKeys.hasNext()) {
                                    String next = itKeys.next();
                                    Intrinsics.checkNotNull(next);
                                    searchMergedLogData.LJ(next, jSONObjectLIZJ.opt(next));
                                }
                                liveInfo.setSearchLogData(searchMergedLogData);
                            }
                            aweme = liveInfo;
                        }
                    }
                }
            }
            if (businessDataItem.getData() instanceof SearchDynamicPatch) {
                Object data2 = businessDataItem.getData();
                if ((data2 instanceof SearchDynamicPatch) && (dynamicPatch = (DynamicPatch) data2) != null && (awemeList = dynamicPatch.getAwemeList()) != null && !awemeList.isEmpty() && dynamicPatch != null && (awemeList2 = dynamicPatch.getAwemeList()) != null) {
                    aweme = awemeList2.get(0);
                }
            }
            if (aweme != null && (boolValueOf = Boolean.valueOf(arrayList2.add(aweme))) != null) {
                arrayList3.add(boolValueOf);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            String aid = ((Aweme) next2).getAid();
            if (aid == null) {
                aid = "";
            }
            if (hashSet.add(aid)) {
                arrayList4.add(next2);
            }
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C882430Yco(CachalotContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = true;
        this.f2613m = new AObjectS159S0100000_21(this, 346);
    }

    @Override // X.C0G80, com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        super.handleMsg(message);
        List<InterfaceC410620Fwf> mNotifyListeners = this.mNotifyListeners;
        Intrinsics.checkNotNullExpressionValue(mNotifyListeners, "mNotifyListeners");
        Iterator<T> it = mNotifyListeners.iterator();
        while (it.hasNext()) {
            ((InterfaceC410620Fwf) it.next()).onSuccess();
        }
    }

    @Override // X.AbstractC888670Yms
    public final void loadMoreList(Object... params) {
        FeedStructModel feedStructModel;
        Object data;
        FeedStructModel feedStructModel2;
        List<FeedStructModel> flatList;
        List<FeedStructModel> flatList2;
        MutableLiveData<C1197710hAE<?>> mutableLiveDataQx;
        Intrinsics.checkNotNullParameter(params, "params");
        if (this.l) {
            InterfaceC1195610h6q interfaceC1195610h6q = this.k;
            if (interfaceC1195610h6q != null && (mutableLiveDataQx = interfaceC1195610h6q.qx()) != null) {
                mutableLiveDataQx.observeForever(this.f2613m);
            }
            this.l = false;
        }
        InterfaceC1195610h6q interfaceC1195610h6q2 = this.k;
        if (interfaceC1195610h6q2 != null && interfaceC1195610h6q2.isHasMore()) {
            FeedModel feedModel = this.j;
            String strLIZ = null;
            if (feedModel != null && (flatList2 = feedModel.getFlatList()) != null) {
                feedStructModel = (FeedStructModel) CollectionsKt___CollectionsKt.lastOrNull((List) flatList2);
            } else {
                feedStructModel = null;
            }
            Intrinsics.checkNotNull(feedStructModel, "null cannot be cast to non-null type com.ss.ugc.android.cachalot.core.model.FeedStructModel");
            BusinessDataItem businessDataItem = feedStructModel.getBusinessDataItem();
            if (businessDataItem != null) {
                data = businessDataItem.getData();
            } else {
                data = null;
            }
            if (data instanceof SearchAggregateCommodity) {
                FeedModel feedModel2 = this.j;
                if (feedModel2 != null && (flatList = feedModel2.getFlatList()) != null) {
                    feedStructModel2 = (FeedStructModel) CollectionsKt___CollectionsKt.lastOrNull((List) flatList);
                } else {
                    feedStructModel2 = null;
                }
                Intrinsics.checkNotNull(feedStructModel2, "null cannot be cast to non-null type com.ss.ugc.android.cachalot.core.model.FeedStructModel");
                SearchAggregateCommodity searchAggregateCommodityLIZ = ExtensionKt.LIZ(feedStructModel2);
                if (searchAggregateCommodityLIZ != null) {
                    strLIZ = searchAggregateCommodityLIZ.getLevel();
                }
            }
            if (data instanceof DynamicPatch) {
                strLIZ = ((C882440Ycp) GsonUtil.fromJson(((DynamicPatch) data).getRawData(), C882440Ycp.class)).LIZ();
            }
            InterfaceC1195610h6q interfaceC1195610h6q3 = this.k;
            if (interfaceC1195610h6q3 != null) {
                interfaceC1195610h6q3.cj(strLIZ);
            }
        }
    }
}
