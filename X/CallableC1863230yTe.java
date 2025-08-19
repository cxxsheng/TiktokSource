package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.api.FamiliarListFetcher;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0yTe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class CallableC1863230yTe<V> implements Callable {
    public static final CallableC1863230yTe<V> a = new CallableC1863230yTe<>();

    @Override // java.util.concurrent.Callable
    public final Object call() {
        try {
            IMLog2.LJIIJ(IMModuleTag.INIT, "FamiliarListFetcher init data", null);
            List<String> listLJJIIZI = C1754050vdY.LJ().LJJIIZI();
            if (listLJJIIZI == null) {
                listLJJIIZI = CollectionsKt__CollectionsKt.emptyList();
            }
            FamiliarListFetcher.LIZIZ = listLJJIIZI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("??lyd init familiarList:");
            sb.append(FamiliarListFetcher.LIZIZ);
            C1682500tm9.LIZ(StringBuilderCache.release(sb));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.f.fa.gre.api.FamiliarListFetcher$initData$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("??lyd FamiliarListFetcher ");
            sb2.append(e);
            C1682500tm9.LIZ(StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }
}
