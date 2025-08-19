package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.album.ilasdk.ILASDKInitializer;
import com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.tasks.ILAServerAggregateTask$doServerAggregate$1;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryThemeVideo;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryThemeVideoConfig;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService;
import java.util.Calendar;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.random.Random;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0KsT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C535420KsT {
    public static final AtomicBoolean LIZ = new AtomicBoolean();

    /* JADX WARN: Type inference failed for: r0v20, types: [T, kotlinx.coroutines.Job] */
    public static void LIZ(C535420KsT c535420KsT) {
        IMemoriesService iMemoriesServiceMemoriesService;
        ILocalMemoryHelper iLocalMemoryHelperLocalMemoryHelper;
        LifecycleOwner lifecycleOwner = ProcessLifecycleOwner.Companion.get();
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        if (PastMemoryThemeVideo.LIZ()) {
            IExternalService orNull = IExternalService.Companion.getOrNull();
            if (orNull != null && (iMemoriesServiceMemoriesService = orNull.memoriesService()) != null && (iLocalMemoryHelperLocalMemoryHelper = iMemoriesServiceMemoriesService.localMemoryHelper()) != null && !iLocalMemoryHelperLocalMemoryHelper.isMemoriesEntranceOpen()) {
                return;
            }
            AtomicBoolean atomicBoolean = LIZ;
            if (atomicBoolean.get()) {
                C1387700m6f.LIZ("[ILAServerAggregateTask:doServerAggregate] isRunning return");
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = C535270KsE.LIZIZ.getLong("key_last_upload", 0L);
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(j);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(jCurrentTimeMillis);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[ILAServerAggregateTask:doServerAggregate] last upload:");
            sb.append(j);
            sb.append(" cur:");
            sb.append(jCurrentTimeMillis);
            C1387700m6f.LIZ(StringBuilderCache.release(sb));
            long jLJIILLIIL = PastMemoryThemeVideoConfig.LIZ().LJIILLIIL();
            if (calendar2.get(6) > calendar.get(6) && jCurrentTimeMillis - j < Random.Default.nextLong(600000L, PastMemoryThemeVideoConfig.LIZ().LJIILLIIL() / 4)) {
                return;
            }
            int i = 6;
            if (calendar2.get(i) <= calendar.get(i) && jCurrentTimeMillis - j < jLJIILLIIL) {
                return;
            }
            atomicBoolean.set(true);
            C1387700m6f.LIZ("[ILAServerAggregateTask:doServerAggregate] start do server aggregate");
            ILASDKInitializer.LIZ.LIZIZ();
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ILAServerAggregateTask$doServerAggregate$1(c535420KsT, lifecycleOwner, objectRef, null), 2, null);
        }
    }
}
