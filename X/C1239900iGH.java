package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.cache.experiment.FeedCacheRequestTimeStage;
import com.ss.android.ugc.aweme.feed.cache.experiment.FeedCacheUpdateConfig;
import com.ss.android.ugc.aweme.feed.cache.experiment.TimeStage;
import com.ss.android.ugc.aweme.feed.cache.experiment.TimeStageConfig;
import com.ss.android.ugc.aweme.feed.cache.experiment.UpdateStrategyRuleConfig;
import com.ss.android.ugc.aweme.feed.cache.loader.store.update.AnyStrategyGroup;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iGH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1239900iGH implements InterfaceC1239890iGG {
    public static final C1239900iGH LIZ = new C1239900iGH();
    public static final List<InterfaceC1239890iGG> LIZIZ;

    static {
        Lazy lazy = UpdateStrategyRuleConfig.LIZ;
        LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1239890iGG[]{new InterfaceC1239890iGG() { // from class: X.0iGI
            @Override // X.InterfaceC1239890iGG
            public final InterfaceC1239860iGD create() {
                List<TimeStage> stage;
                InterfaceC1239860iGD interfaceC1239860iGDCreate;
                TimeStageConfig timeStageConfig = (TimeStageConfig) FeedCacheRequestTimeStage.LIZIZ.getValue();
                if (timeStageConfig == null || (stage = timeStageConfig.getStage()) == null || stage.isEmpty()) {
                    return null;
                }
                Calendar calendar = Calendar.getInstance();
                Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
                int i = calendar.get(11);
                int i2 = calendar.get(12);
                Intrinsics.checkNotNull(timeStageConfig);
                List<TimeStage> stage2 = timeStageConfig.getStage();
                Intrinsics.checkNotNull(stage2);
                ArrayList arrayList = new ArrayList();
                for (TimeStage timeStage : stage2) {
                    if (timeStage.isCurrent(i, i2) && (interfaceC1239860iGDCreate = new C1239870iGE(timeStage.getUpdateStrategy(), timeStage).create()) != null) {
                        arrayList.add(interfaceC1239860iGDCreate);
                    }
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return new AnyStrategyGroup(arrayList);
            }
        }, new C1239870iGE((String) UpdateStrategyRuleConfig.LIZ.getValue(), null), new InterfaceC1239890iGG() { // from class: X.0iGF
            @Override // X.InterfaceC1239890iGG
            public final InterfaceC1239860iGD create() {
                Lazy lazy2 = FeedCacheUpdateConfig.LIZ;
                int iIntValue = ((Number) FeedCacheUpdateConfig.LIZ.getValue()).intValue();
                if (iIntValue <= 0) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                int i = 1;
                do {
                    C20224513y4.LIZIZ(arrayList, C1239820iG9.LIZ(iIntValue & i, null));
                    i <<= 1;
                } while (iIntValue >= i);
                return new AnyStrategyGroup(arrayList);
            }
        }});
    }

    @Override // X.InterfaceC1239890iGG
    public final InterfaceC1239860iGD create() {
        Iterator<T> it = LIZIZ.iterator();
        while (it.hasNext()) {
            InterfaceC1239860iGD interfaceC1239860iGDCreate = ((InterfaceC1239890iGG) it.next()).create();
            if (interfaceC1239860iGDCreate != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("create: ");
                sb.append(interfaceC1239860iGDCreate);
                StringBuilderCache.release(sb);
                return interfaceC1239860iGDCreate;
            }
        }
        return null;
    }
}
