package X;

import bolts.Continuation;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchGeneralFeedModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.topic.container.card.data.TopicVideoCardStruct;
import com.ss.android.ugc.aweme.topic.network.api.TopicApi;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0Yck, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C882390Yck extends SearchGeneralFeedModel implements C0LMX {
    public final CachalotContext j;
    public final Map<String, String> k;
    public final List<Aweme> l;

    /* renamed from: m, reason: collision with root package name */
    public final C888660Ymr f2612m;
    public int n;
    public boolean o;

    @Override // X.AbstractC888670Yms
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, X.0Z6o] */
    @Override // X.C0G80
    public final C898510Z6o getData() {
        return this.mData;
    }

    @Override // X.AbstractC888670Yms
    public final C898510Z6o LJIIJJI() {
        C898510Z6o c898510Z6o = this.c;
        if (!(c898510Z6o instanceof C898510Z6o)) {
            return null;
        }
        return c898510Z6o;
    }

    @Override // X.AbstractC888670Yms
    public final boolean isHasMore() {
        if (this.o) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [T, com.ss.ugc.android.cachalot.core.model.FeedModel] */
    /* JADX WARN: Type inference failed for: r3v4 */
    @Override // X.C0LMX
    public final List<Aweme> getAwemeList() {
        ?? r3;
        List<Aweme> list;
        int iLIZLLL;
        Long lValueOf;
        if (this.a == 1) {
            Object objLJFF = this.j.LJFF("lastFeedModel");
            if (objLJFF instanceof C898510Z6o) {
                r3 = (FeedModel) objLJFF;
            } else {
                r3 = 0;
            }
            this.mData = r3;
            ((ArrayList) this.l).clear();
            Object objLJFF2 = this.j.LJFF("current_aweme_list");
            if (TypeIntrinsics.isMutableList(objLJFF2)) {
                list = (List) objLJFF2;
            } else {
                list = null;
            }
            ArrayList arrayList = new ArrayList();
            if (list != null) {
                for (Aweme aweme : list) {
                    Aweme awemeById = AwemeService.LJIJI().getAwemeById(aweme.getAid());
                    if (awemeById != null) {
                        ((ArrayList) this.l).add(awemeById);
                        arrayList.add(awemeById);
                    } else {
                        arrayList.add(aweme);
                    }
                }
            }
            Iterator it = ((ArrayList) this.l).iterator();
            while (it.hasNext()) {
                Aweme aweme2 = (Aweme) it.next();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("TopicGeneralFeedModel, initDataWhenRefresh, awemeId = ");
                sb.append(aweme2.getAid());
                sb.append(" isDigg = ");
                sb.append(aweme2.getUserDigg());
                sb.append(", count = ");
                AwemeStatistics statistics = aweme2.getStatistics();
                if (statistics != null) {
                    lValueOf = Long.valueOf(statistics.getDiggCount());
                } else {
                    lValueOf = null;
                }
                sb.append(lValueOf);
                StringBuilderCache.release(sb);
            }
            this.j.LIZJ("current_aweme_list", arrayList);
            boolean zHasMore = false;
            if (r3 != 0) {
                iLIZLLL = C898070Z4w.LIZLLL(r3);
            } else {
                iLIZLLL = 0;
            }
            this.n = iLIZLLL;
            if (r3 != 0) {
                zHasMore = r3.hasMore();
            }
            this.o = zHasMore;
        }
        return this.l;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchGeneralFeedModel, X.C0G80
    public final boolean checkParams(Object... param) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (param.length == 2) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC888670Yms
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        int i = this.n + 10;
        this.n = i;
        this.k.put("cursor", String.valueOf(i));
        Object value = TopicApi.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((TopicApi.RealApi) value).getTabContainerData(this.k).continueWith(new Continuation() { // from class: X.02he
            @Override // bolts.Continuation
            public final Object then(Task task) throws Exception {
                Intrinsics.checkNotNullParameter(task, "task");
                if (task.isCancelled()) {
                    return null;
                }
                if (!task.isFaulted()) {
                    return task.getResult();
                }
                throw task.getError();
            }
        }).continueWith(new C888750Yn0(this.mHandler, 0));
    }

    @Override // X.AbstractC888670Yms, X.C0G80
    public final boolean sendRequest(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length != 2) {
            return false;
        }
        Object obj = params[0];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) obj).intValue();
        this.a = iIntValue;
        if (iIntValue == 1) {
            return false;
        }
        if (iIntValue == 4) {
            loadMoreList(new Object[0]);
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchGeneralFeedModel
    public final void LJJI(FeedModel feedModel) {
        boolean zHasMore;
        List<FeedStructModel> flatList;
        Integer type;
        Object data;
        TopicVideoCardStruct topicVideoCardStruct;
        JsonObject jsonObjectLIZ;
        JsonElement jsonElement;
        super.LJJI(feedModel);
        if (this.a == 4) {
            if (feedModel != null) {
                zHasMore = feedModel.hasMore();
            } else {
                zHasMore = false;
            }
            this.o = zHasMore;
            if (feedModel != null && (flatList = feedModel.getFlatList()) != null) {
                List<Aweme> list = this.l;
                ArrayList arrayList = new ArrayList();
                for (FeedStructModel feedStructModel : flatList) {
                    BusinessDataItem businessDataItem = feedStructModel.getBusinessDataItem();
                    if (businessDataItem != null && (type = businessDataItem.getType()) != null && type.intValue() == 1) {
                        BusinessDataItem businessDataItem2 = feedStructModel.getBusinessDataItem();
                        if (businessDataItem2 != null) {
                            data = businessDataItem2.getData();
                        } else {
                            data = null;
                        }
                        String json = GsonUtil.toJson(data);
                        if (json != null && json.length() > 0 && (topicVideoCardStruct = (TopicVideoCardStruct) GsonUtil.fromJson(json, TopicVideoCardStruct.class)) != null) {
                            RenderInfoItem renderInfoItem = feedStructModel.getRenderInfoItem();
                            if (renderInfoItem != null && (jsonObjectLIZ = renderInfoItem.LIZ()) != null && (jsonElement = jsonObjectLIZ.get("type")) != null && jsonElement.getAsInt() == 999) {
                                List<Aweme> awemeList = topicVideoCardStruct.getAwemeList();
                                if (awemeList != null) {
                                    Iterator<T> it = awemeList.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(it.next());
                                    }
                                }
                            } else {
                                Aweme aweme = topicVideoCardStruct.getAweme();
                                if (aweme != null) {
                                    arrayList.add(aweme);
                                }
                            }
                        }
                    }
                }
                ((ArrayList) list).addAll(arrayList);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C882390Yck(CachalotContext context, Map requestMap) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestMap, "requestMap");
        this.j = context;
        this.k = requestMap;
        this.l = new ArrayList();
        this.f2612m = new C888660Ymr(this, context);
    }
}
