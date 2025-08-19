package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.interactivity.api.entity.PSMessageHeatState;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayDeque;
import java.util.Queue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rMO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1589650rMO {
    public final C1589860rMj LIZ;
    public PSMessageHeatState LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public PSMessageHeatState LJ;
    public boolean LJFF;
    public final int LJI;
    public final Queue<Integer> LJII;

    public final boolean LIZ(PSMessageHeatState pSMessageHeatState) {
        if (this.LIZLLL == this.LIZ.LJII) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("当前计数为");
            sb.append(this.LIZLLL);
            sb.append("，热度状态从");
            sb.append(this.LIZIZ.name());
            sb.append("切换到");
            sb.append(pSMessageHeatState.name());
            sb.append(", 重置计数和记录状态");
            String successReason = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(successReason, "successReason");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("heat state transform from ");
            sb2.append(this.LIZIZ.name());
            sb2.append(" to ");
            sb2.append(pSMessageHeatState.name());
            sb2.append(", reset record status");
            ALogger.i("PS_MESSAGE_HEAT", StringBuilderCache.release(sb2));
            this.LIZIZ = pSMessageHeatState;
            this.LIZLLL = 0;
            this.LJ = null;
            return true;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("状态更新失败，当前计数为");
        sb3.append(this.LIZLLL);
        sb3.append(", 切换状态计数阈值为");
        sb3.append(this.LIZ.LJII);
        String failReason = StringBuilderCache.release(sb3);
        Intrinsics.checkNotNullParameter(failReason, "failReason");
        return false;
    }

    public C1589650rMO(int i, C1589860rMj heatConfig) {
        PSMessageHeatState pSMessageHeatState;
        Intrinsics.checkNotNullParameter(heatConfig, "heatConfig");
        this.LIZ = heatConfig;
        this.LJFF = true;
        int i2 = heatConfig.LIZLLL;
        int i3 = heatConfig.LJ;
        this.LJI = Math.max(1, i2 / (i3 <= 0 ? 5 : i3));
        this.LJII = new ArrayDeque();
        if (i >= heatConfig.LIZIZ) {
            pSMessageHeatState = PSMessageHeatState.HOT;
        } else if (i < heatConfig.LIZJ) {
            pSMessageHeatState = PSMessageHeatState.COLD;
        } else {
            pSMessageHeatState = PSMessageHeatState.NORMAL;
        }
        this.LIZIZ = pSMessageHeatState;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init user count is ");
        sb.append(i);
        sb.append(", heat state is ");
        sb.append(this.LIZIZ.name());
        ALogger.i("PS_MESSAGE_HEAT", StringBuilderCache.release(sb));
        PSMessageHeatState heatState = this.LIZIZ;
        Intrinsics.checkNotNullParameter(heatState, "heatState");
    }
}
