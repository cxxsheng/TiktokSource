package X;

import android.util.LruCache;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.experiment.FeedCacheEliminateDuplicateAB;
import com.ss.android.ugc.aweme.experiment.FeedCacheQPSOptAB;
import com.ss.android.ugc.aweme.experiment.FrontFetchFeedCacheAB;
import com.ss.android.ugc.aweme.feed.cache.EliminateDuplicateHelper;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheConfig;
import com.ss.android.ugc.aweme.feed.experiment.FeedCacheRequestShuntConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iGM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1239950iGM implements InterfaceC1240140iGf<C1240050iGW> {
    public final List<InterfaceC780800UdH<Aweme>> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1239950iGM(List<? extends InterfaceC780800UdH<Aweme>> list) {
        this.LIZ = list;
    }

    @Override // X.InterfaceC1240140iGf
    public final void LIZ(C1240130iGe<C1240050iGW> pipeline, C1240050iGW c1240050iGW) {
        int i;
        FeedItemList feedItemListLIZIZ;
        boolean z;
        Integer numValueOf;
        List<Aweme> items;
        List<Aweme> items2;
        C1240050iGW model = c1240050iGW;
        Intrinsics.checkNotNullParameter(pipeline, "pipeline");
        Intrinsics.checkNotNullParameter(model, "model");
        if (model.LIZIZ == 1) {
            pipeline.LIZIZ(model);
            return;
        }
        int iIntValue = ((Number) FeedCacheEliminateDuplicateAB.LIZ.getValue()).intValue() / 10;
        while (true) {
            if ((((Number) FeedCacheQPSOptAB.LIZ.getValue()).intValue() & 2) == 2) {
                i = 12;
            } else {
                i = 1;
            }
            feedItemListLIZIZ = C1234970i8K.LIZIZ(i, FeedCacheConfig.LJFF.getValue().intValue());
            RunnableC1239970iGO runnableC1239970iGO = EliminateDuplicateHelper.LIZ;
            if (((Number) FeedCacheEliminateDuplicateAB.LIZ.getValue()).intValue() > 0) {
                z = true;
            } else {
                z = false;
            }
            numValueOf = null;
            if (!z) {
                break;
            }
            ArrayList arrayList = new ArrayList();
            String[] stringArray = Keva.getRepo("EliminateDuplicateHelper").getStringArray("feedCacheIds", null);
            if (feedItemListLIZIZ != null) {
                List<Aweme> items3 = feedItemListLIZIZ.getItems();
                if (items3 != null) {
                    for (Aweme aweme : items3) {
                        if (aweme != null && (((LruCache) EliminateDuplicateHelper.LIZIZ.getValue()).get(aweme.getAid()) != null || (stringArray != null && ArraysKt___ArraysKt.contains(stringArray, aweme.getAid())))) {
                            arrayList.add(aweme);
                        }
                    }
                }
                List<Aweme> items4 = feedItemListLIZIZ.getItems();
                if (items4 != null) {
                    items4.removeAll(arrayList);
                }
            }
            if (!(!arrayList.isEmpty()) || (feedItemListLIZIZ != null && (items2 = feedItemListLIZIZ.getItems()) != null && (!items2.isEmpty()))) {
                break;
            }
            int i2 = iIntValue - 1;
            if (iIntValue <= 0) {
                iIntValue = i2;
                break;
            }
            iIntValue = i2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request dataSize: ");
        if (feedItemListLIZIZ != null && (items = feedItemListLIZIZ.getItems()) != null) {
            numValueOf = Integer.valueOf(items.size());
        }
        sb.append(numValueOf);
        sb.append("  retryCount: ");
        sb.append(iIntValue);
        StringBuilderCache.release(sb);
        if ((AppMonitor.INSTANCE.isAppBackground() || ((Number) FrontFetchFeedCacheAB.LIZ.getValue()).intValue() >= 0 || FeedCacheRequestShuntConfig.LIZ()) && feedItemListLIZIZ != null) {
            List<Aweme> items5 = feedItemListLIZIZ.getItems();
            if (items5 != null) {
                CollectionsKt__MutableCollectionsKt.removeAll((List) items5, (Function1) new ALambdaS903S0100000_19(this, 453));
            }
            model.LIZ = feedItemListLIZIZ;
            model.LIZIZ = 2;
            List<Long> list = C1239770iG4.LIZ;
            C1239770iG4.LIZIZ = System.currentTimeMillis();
            QmiHandler.removeCallbacksAndMessages2(C1239770iG4.LIZJ, 100);
            List<Long> list2 = C1239770iG4.LIZ;
            synchronized (list2) {
                ((ArrayList) list2).clear();
            }
        } else {
            model.LIZIZ = 3;
        }
        pipeline.LIZIZ(model);
    }
}
