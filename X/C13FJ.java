package X;

import com.bytedance.dolphin_api.rerank.model.BaseRankModel;
import com.bytedance.dolphin_api.rerank.model.FeedStatus;
import com.bytedance.frameworks.baselib.network.http.util.LRUCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.rank.impl.common.RankSimpleModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13FJ, reason: invalid class name */
/* loaded from: classes36.dex */
public abstract class C13FJ<BUSINESS_MODEL, SIMPLE_MODEL extends RankSimpleModel<BUSINESS_MODEL>> {
    public String LIZ = "{}";

    public abstract LRUCache<String, BaseRankModel<SIMPLE_MODEL>> LJIIJ();

    public abstract Function1<BUSINESS_MODEL, SIMPLE_MODEL> LJIIJJI();

    public abstract C13F6 LJIIL();

    public abstract BaseRankModel<SIMPLE_MODEL> LJIILIIL();

    public abstract Function1<BUSINESS_MODEL, String> LJIILJJIL();

    public abstract long LJIILL();

    public abstract int LJIILLIIL();

    public abstract List<BUSINESS_MODEL> LJIIZILJ();

    public C13FJ() {
        new LRUCache(32);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final BaseRankModel LJIIIIZZ(Aweme aweme) {
        String strInvoke = LJIILJJIL().invoke(aweme);
        BaseRankModel<SIMPLE_MODEL> baseRankModelLIZIZ = LJIIJ().LIZIZ(strInvoke);
        if (baseRankModelLIZIZ == null) {
            SIMPLE_MODEL item = LJIIJJI().invoke(aweme);
            Intrinsics.checkNotNullParameter(item, "item");
            BaseRankModel<SIMPLE_MODEL> baseRankModel = new BaseRankModel<>(item.LIZ, item.LIZJ, item.LIZ(), "hidden", item);
            LJIIJ().LIZJ(strInvoke, baseRankModel);
            return baseRankModel;
        }
        return baseRankModelLIZIZ;
    }

    public final BaseRankModel<SIMPLE_MODEL> LJIJ(BUSINESS_MODEL business_model) {
        BaseRankModel<SIMPLE_MODEL> baseRankModelLIZIZ = LJIIJ().LIZIZ(LJIILJJIL().invoke(business_model));
        if (baseRankModelLIZIZ == null) {
            SIMPLE_MODEL simple_modelInvoke = LJIIJJI().invoke(business_model);
            String str = simple_modelInvoke.LIZ;
            BaseRankModel<SIMPLE_MODEL> baseRankModelLIZIZ2 = LJIIJ().LIZIZ(str);
            if (baseRankModelLIZIZ2 == null) {
                BaseRankModel<SIMPLE_MODEL> baseRankModel = new BaseRankModel<>(simple_modelInvoke.LIZ, simple_modelInvoke.LIZJ, simple_modelInvoke.LIZ(), "hidden", simple_modelInvoke);
                LJIIJ().LIZJ(str, baseRankModel);
                return baseRankModel;
            }
            return baseRankModelLIZIZ2;
        }
        return baseRankModelLIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<BaseRankModel<SIMPLE_MODEL>> LJIIIZ(int i) {
        List listLJIIZILJ = LJIIZILJ();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIZILJ, 10));
        Iterator it = listLJIIZILJ.iterator();
        while (it.hasNext()) {
            arrayList.add(LJIJ(it.next()));
        }
        if (!CollectionsKt___CollectionsKt.contains(arrayList, LJIILIIL())) {
            EnsureManager.ensureNotReachHere("列表中没有当前游览的内容");
            C1242770iKu.LIZ(i, "start_request_failed", "列表中没有当前游览的内容", null);
            return CollectionsKt__CollectionsKt.emptyList();
        }
        Iterator it2 = arrayList.iterator();
        int i2 = 0;
        boolean z = false;
        while (it2.hasNext()) {
            Object next = it2.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            BaseRankModel baseRankModel = (BaseRankModel) next;
            if (((RankSimpleModel) baseRankModel.getOriginItem()).LIZJ == FeedStatus.ALREADY_SHOW && ((RankSimpleModel) baseRankModel.getOriginItem()).LIZ().optLong("show_time", -1L) == -1) {
                EnsureManager.ensureNotReachHere("PitayaRankList 准备数据时出错 feedStatus: 1 showtime: -1");
                C1242770iKu.LIZ(i, "start_request_failed", "准备数据时出错 feedStatus: 1 showtime: -1", null);
                return CollectionsKt__CollectionsKt.emptyList();
            }
            FeedStatus feedStatus = ((RankSimpleModel) baseRankModel.getOriginItem()).LIZJ;
            FeedStatus feedStatus2 = FeedStatus.NOT_SHOW;
            if (feedStatus != feedStatus2 && z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PitayaRankList AwemeStatus 错误检查 feedStatus: ");
                sb.append(((RankSimpleModel) baseRankModel.getOriginItem()).LIZJ);
                EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("准备数据时出错 feedStatus: ");
                sb2.append(((RankSimpleModel) baseRankModel.getOriginItem()).LIZJ);
                C1242770iKu.LIZ(i, "start_request_failed", StringBuilderCache.release(sb2), null);
                return CollectionsKt__CollectionsKt.emptyList();
            }
            if (((RankSimpleModel) baseRankModel.getOriginItem()).LIZJ == feedStatus2) {
                z = true;
            }
            i2 = i3;
        }
        return arrayList;
    }
}
