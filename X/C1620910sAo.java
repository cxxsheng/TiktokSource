package X;

import com.bytedance.android.live.room.api.base.alog.SimpleAlogArgsBuilder;
import com.bytedance.android.live.room.api.experience.log.ExpOptLog;
import com.bytedance.android.live.room.api.experience.perf.LivePerfBizLevel;
import com.bytedance.android.live.room.api.experience.perf.LivePerfBizType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sAo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1620910sAo extends AbstractC1620920sAp {
    public final Lazy LIZJ;

    @Override // X.AbstractC1620920sAp
    public final String LIZ() {
        return "ForceDegradeProducer";
    }

    @Override // X.InterfaceC1620830sAg
    public final void launch() {
        LivePerfBizLevel livePerfBizLevel;
        C1597500rZ3 c1597500rZ3 = C1597480rZ1.LIZ;
        if (!c1597500rZ3.LIZ()) {
            return;
        }
        int iLIZIZ = c1597500rZ3.LIZIZ();
        if (iLIZIZ == 1) {
            livePerfBizLevel = LivePerfBizLevel.P1;
        } else {
            livePerfBizLevel = LivePerfBizLevel.P0;
        }
        ExpOptLog expOptLog = ExpOptLog.LIZ;
        SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
        simpleAlogArgsBuilder.LIZLLL((String) this.LIZJ.getValue());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("producer: force degrade to level");
        sb.append(iLIZIZ);
        simpleAlogArgsBuilder.LIZJ(StringBuilderCache.release(sb));
        ExpOptLog.LIZLLL(simpleAlogArgsBuilder.LIZIZ());
        InterfaceC1620860sAj interfaceC1620860sAjZU = this.LIZ.zU();
        C1620930sAq c1620930sAq = new C1620930sAq(LivePerfBizType.Degrade, livePerfBizLevel);
        c1620930sAq.LIZJ = true;
        interfaceC1620860sAjZU.handleResult(new C1621550sBq(c1620930sAq));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1620910sAo(AbstractC1620850sAi context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(16));
    }
}
