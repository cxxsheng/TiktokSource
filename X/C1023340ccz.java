package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ccz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1023340ccz {
    public static final boolean LIZLLL(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> chain) {
        List<FamiliarFeed> items;
        String aid;
        Object next;
        Aweme aweme;
        Aweme aweme2;
        Intrinsics.checkNotNullParameter(chain, "chain");
        FamiliarFeedList familiarFeedList = chain.request().LIZ;
        String aid2 = null;
        if (familiarFeedList != null) {
            items = familiarFeedList.getItems();
        } else {
            items = null;
        }
        List<FamiliarFeed> items2 = chain.LIZIZ().getItems();
        if (items2 == null || items2.size() != 1 || items == null || items.size() != 1) {
            return false;
        }
        BaseFlowFeed baseFlowFeed = (BaseFlowFeed) CollectionsKt___CollectionsKt.firstOrNull((List) items2);
        if (baseFlowFeed != null && (aweme2 = baseFlowFeed.getAweme()) != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        if (items != null) {
            Iterator<T> it = items.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((BaseFlowFeed) next).getFeedType() == 65280) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            BaseFlowFeed baseFlowFeed2 = (BaseFlowFeed) next;
            if (baseFlowFeed2 != null && (aweme = baseFlowFeed2.getAweme()) != null) {
                aid2 = aweme.getAid();
            }
        }
        if (!Intrinsics.areEqual(aid, aid2)) {
            return false;
        }
        chain.LIZIZ().LJLJJI(true);
        return true;
    }

    public static final void LJ(Object obj, String msg) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(obj.getClass().getSimpleName());
        sb.append(" - ");
        sb.append(msg);
        C986103ma.LIZ("FTFeedUtils", StringBuilderCache.release(sb));
    }

    public static final <PARAM, MODEL> void LJFF(InterfaceC1020310cY6<PARAM, MODEL> interfaceC1020310cY6, String msg) {
        Intrinsics.checkNotNullParameter(interfaceC1020310cY6, "<this>");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(interfaceC1020310cY6.getClass().getSimpleName());
        sb.append(" - ");
        sb.append(msg);
        sb.append(" Thread = ");
        sb.append(ThreadMethodProxy.currentThread());
        C986103ma.LIZ("FTFeedUtils", StringBuilderCache.release(sb));
    }

    public static final void LJI(IFTFeedProcessor iFTFeedProcessor, String msg) {
        Intrinsics.checkNotNullParameter(iFTFeedProcessor, "<this>");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(iFTFeedProcessor.LJII().getId());
        sb.append(" - ");
        sb.append(msg);
        C986103ma.LIZ("FTFeedUtils", StringBuilderCache.release(sb));
    }

    public static final void LJII(String key, String methodName) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(methodName);
        sb.append(" - ");
        sb.append(key);
        sb.append(" is same key");
        C986103ma.LIZ("FTFeedUtils", StringBuilderCache.release(sb));
    }

    public static final void LIZ(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> chain, FamiliarFeedList familiarFeedList, List<FamiliarFeed> list) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        if (familiarFeedList != null && list != null) {
            chain.LIZIZ().LJJIJIL(familiarFeedList, list);
            chain.LIZIZ().LJJLIIJ("handleData loadmore");
        }
    }

    public static final void LIZIZ(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> chain, FamiliarFeedList familiarFeedList, List<FamiliarFeed> list) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        if (familiarFeedList != null && list != null) {
            chain.LIZIZ().LJJIJL(familiarFeedList, list);
            chain.LIZIZ().LJJLIIJ("handleData replace");
        }
    }

    public static final void LJIIIIZZ(String putKey, String str, Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(putKey, "putKey");
        if (str == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("putIfNotNull - ");
            sb.append(putKey);
            sb.append(" is null");
            C986103ma.LIZ("FTFeedUtils", StringBuilderCache.release(sb));
            return;
        }
        map.put(putKey, str);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("putIfNotNull - ");
        sb2.append(putKey);
        sb2.append(" is ");
        sb2.append(str);
        C986103ma.LIZ("FTFeedUtils", StringBuilderCache.release(sb2));
    }

    public static final void LIZJ(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> chain, FamiliarFeedList familiarFeedList, List<FamiliarFeed> list) {
        List<FamiliarFeed> items;
        BaseFlowFeed baseFlowFeed;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(chain, "chain");
        if (familiarFeedList != null && list != null) {
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (chain.LIZIZ().LJJJ((FamiliarFeed) it.next())) {
                        FamiliarFeedList data = chain.LIZIZ().getData();
                        if (data != null && (items = data.getItems()) != null && (baseFlowFeed = (BaseFlowFeed) CollectionsKt___CollectionsKt.firstOrNull((List) items)) != null && (aweme = baseFlowFeed.getAweme()) != null) {
                            aweme.setFromFamiliarCache(0);
                        }
                    }
                }
            }
            BaseFamiliarModel<InterfaceC1020390cYE> baseFamiliarModelLIZIZ = chain.LIZIZ();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!chain.LIZIZ().LJJJ((FamiliarFeed) obj)) {
                    arrayList.add(obj);
                }
            }
            baseFamiliarModelLIZIZ.LJJIJIL(familiarFeedList, CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList));
            chain.LIZIZ().LJLILLLLZI();
            chain.LIZIZ().LJJLIIJ("handleData add data after Preload");
        }
    }
}
