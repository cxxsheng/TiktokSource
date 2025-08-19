package X;

import com.bytedance.android.live.room.api.base.alog.SimpleAlogArgsBuilder;
import com.bytedance.android.live.room.api.experience.log.ExpOptLog;
import com.bytedance.android.live.room.api.experience.utils.PlatformExpUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.performance.BasePerformanceStrategyTask;
import com.bytedance.android.livesdkapi.performance.IPerformanceStrategyManager;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sB7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1621100sB7 extends AbstractC1620920sAp {
    public final Lazy LIZJ;
    public final Lazy LIZLLL;

    @Override // X.AbstractC1620920sAp
    public final String LIZ() {
        return "BasicPerfSourceProducer";
    }

    @Override // X.InterfaceC1620830sAg
    public final void launch() {
        AbstractC1621150sBC abstractC1621150sBC;
        ExpOptLog expOptLog = ExpOptLog.LIZ;
        SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
        simpleAlogArgsBuilder.LIZLLL((String) this.LIZJ.getValue());
        simpleAlogArgsBuilder.LIZJ("注册基础技术性能框架回调，开始监听");
        ExpOptLog.LIZLLL(simpleAlogArgsBuilder.LIZIZ());
        ((IPerformanceStrategyManager) ServiceManager.LJIIJ(IPerformanceStrategyManager.class)).registerPerformanceStrategyTask(CameraPositionSearchWaitTime.DEFAULT, (BasePerformanceStrategyTask) this.LIZLLL.getValue());
        if (PlatformExpUtils.LIZIZ() && C1620950sAs.LIZJ == null) {
            int currentPerformanceLevel = ((IPerformanceStrategyManager) ServiceManager.LJIIJ(IPerformanceStrategyManager.class)).getCurrentPerformanceLevel();
            SimpleAlogArgsBuilder simpleAlogArgsBuilder2 = new SimpleAlogArgsBuilder();
            simpleAlogArgsBuilder2.LIZLLL((String) this.LIZJ.getValue());
            simpleAlogArgsBuilder2.LIZJ("主动获取性能等级");
            ExpOptLog.LIZLLL(simpleAlogArgsBuilder2.LIZIZ());
            if (currentPerformanceLevel == 11) {
                abstractC1621150sBC = C1621160sBD.LIZ;
            } else {
                abstractC1621150sBC = C1621170sBE.LIZ;
            }
            C1621110sB8 c1621110sB8LIZ = C1621130sBA.LIZ(abstractC1621150sBC, currentPerformanceLevel);
            C1620950sAs.LIZJ = c1621110sB8LIZ;
            LIZIZ(c1621110sB8LIZ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1621100sB7(AbstractC1620850sAi context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(15));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 26));
    }
}
