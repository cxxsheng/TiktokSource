package X;

import com.bytedance.android.live.room.api.base.alog.SimpleAlogArgsBuilder;
import com.bytedance.android.live.room.api.experience.log.ExpOptLog;
import com.bytedance.android.live.room.api.experience.utils.PlatformExpUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sAx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1621000sAx extends AbstractC1620920sAp {
    public static final Keva LIZLLL;
    public final Lazy LIZJ;

    @Override // X.AbstractC1620920sAp
    public final String LIZ() {
        return "KeepLastPerfProducer";
    }

    static {
        Keva repo = Keva.getRepo("exp_opt_keep_last_perf");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZLLL = repo;
    }

    @Override // X.AbstractC1620920sAp, X.InterfaceC1620830sAg
    public final void onRelease() {
        if (C1620950sAs.LIZJ != null) {
            LIZLLL.storeLong("key_last_perf_sp", System.currentTimeMillis());
        } else {
            LIZLLL.storeLong("key_last_perf_sp", -1L);
        }
        super.onRelease();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1620830sAg
    public final void launch() {
        boolean z;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Keva keva = LIZLLL;
        if (jCurrentTimeMillis - keva.getLong("key_last_perf_sp", -1L) <= PlatformExpUtils.LIZJ().LIZLLL() * 1000 && !C1620950sAs.LJIIL) {
            z = true;
        } else {
            z = false;
        }
        C1620950sAs.LJIIL = false;
        if (!z) {
            C1620950sAs.LIZJ = null;
        }
        boolean zBooleanValue = C1620950sAs.LIZLLL;
        if (PlatformExpUtils.LIZIZ()) {
            zBooleanValue = ((Boolean) C1620950sAs.LJFF.c).booleanValue();
        }
        if (zBooleanValue && keva.getLong("key_last_perf_sp", -1L) > 0 && z) {
            C1621110sB8 c1621110sB8 = C1620950sAs.LIZJ;
            if (c1621110sB8 == null) {
                return;
            }
            ExpOptLog expOptLog = ExpOptLog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("性能等级继承:");
            sb.append(c1621110sB8);
            expOptLog.LIZ(StringBuilderCache.release(sb));
            LIZIZ(c1621110sB8);
            return;
        }
        C1620950sAs.LJIIIZ.clear();
        ExpOptLog expOptLog2 = ExpOptLog.LIZ;
        SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
        simpleAlogArgsBuilder.LIZLLL((String) this.LIZJ.getValue());
        simpleAlogArgsBuilder.LIZJ("条件不满足，不继承上次的性能等级");
        ExpOptLog.LIZLLL(simpleAlogArgsBuilder.LIZIZ());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1621000sAx(AbstractC1620850sAi context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(17));
    }
}
