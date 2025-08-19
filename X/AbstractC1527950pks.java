package X;

import com.GlobalProxyLancet;
import com.bytedance.android.anniex.base.service.AnnieXServiceCenter;
import com.bytedance.android.anniex.lite.flow.base.BaseAnnieXDispatchManager$releaseTask$1;
import com.bytedance.android.anniex.lite.flow.base.dispatch.IAnnieXPreloadStrategyProvider;
import com.bytedance.android.anniex.lite.flow.base.model.AnnieXModel;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* renamed from: X.0pks, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1527950pks extends C1527990pkw {
    public final String LIZIZ;
    public final String LIZJ;
    public final CoroutineScope LIZLLL;
    public final C1528010pky LJ;
    public final IAnnieXPreloadStrategyProvider LJFF;

    public void LIZIZ() {
        C1528000pkx c1528000pkx = this.LIZ;
        Iterator<AnnieXModel> it = c1528000pkx.LIZ.values().iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
        c1528000pkx.LIZ.clear();
        CoroutineScopeKt.cancel$default(this.LIZLLL, null, 1, null);
        C1526280piB c1526280piB = C1526280piB.LIZ;
        String sessionId = this.LIZJ;
        synchronized (c1526280piB) {
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            C1526280piB.LIZIZ.remove(sessionId);
        }
    }

    public AbstractC1527950pks(String bid, String sessionId) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.LIZIZ = bid;
        this.LIZJ = sessionId;
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault());
        this.LIZLLL = CoroutineScope;
        synchronized (C1526280piB.LIZ) {
            C1526280piB.LIZIZ.put(sessionId, this);
        }
        C1528000pkx c1528000pkx = this.LIZ;
        if (C1528060pl3.LIZ == null) {
            C1528060pl3.LIZ = new C1528060pl3();
        }
        C1528060pl3 c1528060pl3 = C1528060pl3.LIZ;
        Intrinsics.checkNotNull(c1528060pl3);
        this.LJ = new C1528010pky(c1528000pkx, c1528060pl3);
        AnnieXServiceCenter.LIZ.getClass();
        this.LJFF = (IAnnieXPreloadStrategyProvider) AnnieXServiceCenter.LIZLLL(IAnnieXPreloadStrategyProvider.class, bid);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new BaseAnnieXDispatchManager$releaseTask$1(this, null), 2, null);
    }
}
