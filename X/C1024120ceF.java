package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedCacheBaseManager;
import com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedSerializer;
import com.ss.android.ugc.playerkit.videoview.urlselector.Input;
import com.ss.android.ugc.playerkit.videoview.urlselector.Output;
import com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ceF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1024120ceF extends FamiliarFeedCacheBaseManager {
    public static final C1024120ceF h = new C1024120ceF();

    @Override // X.InterfaceC1024260ceT
    public final String LIZJ() {
        return null;
    }

    @Override // X.InterfaceC1024260ceT
    public final String LIZLLL() {
        return "familiar_last_preload_data_tolerate_time_millis";
    }

    @Override // X.InterfaceC1024260ceT
    public final InterfaceC1024300ceX LJII() {
        return null;
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final String getName() {
        return "FamiliarFeedTolerateCacheManager";
    }

    @Override // X.InterfaceC1024260ceT
    public final FamiliarFeedSerializer LJIIIIZZ() {
        return FamiliarFeedSerializer.LJFF.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashBaseManager
    public final int LJIJ() {
        C1024140ceH c1024140ceH = C1024150ceI.LIZ;
        int iLJFF = C1024150ceI.LIZ.LJFF();
        if (iLJFF <= 0) {
            return 6;
        }
        return iLJFF;
    }

    @Override // com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashBaseManager
    public final int LJIJI() {
        C1024140ceH c1024140ceH = C1024150ceI.LIZ;
        int iLJ = C1024150ceI.LIZ.LJ();
        if (iLJ <= 0) {
            return 6;
        }
        return iLJ;
    }

    @Override // com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashBaseManager
    public final Output LJJIIZI(VideoUrlHook.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Input input = chain.input();
        LJJIIZ("tolerate not process video url hook");
        return chain.proceed(input);
    }

    @Override // com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashBaseManager
    public final void LJJIJIIJIL(FamiliarFeedList familiarFeedList, int i, int i2) {
        Integer numValueOf;
        Integer numValueOf2;
        int size;
        long jCurrentTimeMillis;
        List<FamiliarFeed> items;
        List mutableList;
        int size2;
        List<FamiliarFeed> list;
        if (!C1023390cd4.LIZ) {
            LJJIIZ("未命中实验,不更新缓存");
            return;
        }
        LJJIJIL("setFeedListData");
        if (i != 1) {
            FamiliarFeedList familiarFeedList2 = this.a;
            if (familiarFeedList2 != null && (list = familiarFeedList2.n) != null) {
                size2 = list.size();
            } else {
                size2 = 0;
            }
            if (size2 >= LJIJ()) {
                LJJIIZ("非刷新场景 & 缓存数量超过限制，不缓存");
                return;
            }
        }
        if (familiarFeedList == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set feedList size = ");
        List<FamiliarFeed> items2 = familiarFeedList.getItems();
        List<? extends FamiliarFeed> listTake = null;
        if (items2 != null) {
            numValueOf = Integer.valueOf(items2.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        LJJIIZ(StringBuilderCache.release(sb));
        FamiliarFeedList familiarFeedList3 = new FamiliarFeedList();
        familiarFeedList3.setItems(familiarFeedList.getItems());
        C1024120ceF c1024120ceF = h;
        c1024120ceF.LJIILLIIL(familiarFeedList3);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("final feedList size = ");
        List<FamiliarFeed> items3 = familiarFeedList3.getItems();
        if (items3 != null) {
            numValueOf2 = Integer.valueOf(items3.size());
        } else {
            numValueOf2 = null;
        }
        sb2.append(numValueOf2);
        c1024120ceF.LJJIIZ(StringBuilderCache.release(sb2));
        familiarFeedList3.n = familiarFeedList3.getItems();
        int iLJIJ = c1024120ceF.LJIJ();
        List<FamiliarFeed> items4 = familiarFeedList3.getItems();
        if (items4 != null) {
            size = items4.size();
        } else {
            size = 0;
        }
        if (iLJIJ > 0) {
            if (size >= iLJIJ) {
                c1024120ceF.LJJIIZ("新数据满足数量要求,直接 set");
                List<FamiliarFeed> items5 = familiarFeedList3.getItems();
                if (items5 != null) {
                    listTake = CollectionsKt___CollectionsKt.take(items5, iLJIJ);
                }
                familiarFeedList3.setItems(listTake);
            } else {
                c1024120ceF.LJJIIZ("新数据不满足数量要求,增加上次数据");
                List<FamiliarFeed> items6 = familiarFeedList3.getItems();
                FamiliarFeedList familiarFeedList4 = c1024120ceF.a;
                if (familiarFeedList4 != null && (items = familiarFeedList4.getItems()) != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) items)) != null && !mutableList.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    if (items6 != null && !items6.isEmpty()) {
                        arrayList.addAll(items6);
                    }
                    CollectionsKt__MutableCollectionsKt.removeAll(mutableList, (Function1) new ALambdaS907S0100000_23((List) items6, (List<String>) 388));
                    arrayList.addAll(mutableList);
                    familiarFeedList3.setItems(CollectionsKt___CollectionsKt.take(arrayList, iLJIJ));
                }
            }
        }
        familiarFeedList3.setLogPb(familiarFeedList.getLogPb());
        if (familiarFeedList.LJJLJLI() != 0) {
            jCurrentTimeMillis = familiarFeedList.LJJLJLI();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        familiarFeedList3.LJLILLLLZI(jCurrentTimeMillis);
        this.a = familiarFeedList3;
        LJIILJJIL();
        LJIIJJI();
    }
}
