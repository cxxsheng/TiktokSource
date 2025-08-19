package com.bytedance.android.livesdk.gamesticker.t01.anim;

import X.AbstractC2353911GyQ;
import X.C1830410xci;
import X.C1HPF;
import com.bytedance.android.livesdk.chatroom.model.T01RoleInfo;
import com.bytedance.android.livesdk.gamesticker.t01.T01GameLiveView;
import com.bytedance.android.livesdk.gamesticker.t01.T01GameRoleView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.ALambdaS324S0300000_51;
import kotlin.jvm.internal.ALambdaS576S0200000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class ShowInfoTask extends AbstractC2353911GyQ {
    public final T01RoleInfo LJ;
    public final C1830410xci LJFF;

    @Override // X.C1HP8
    public final String LIZLLL() {
        return "ShowInfoTask";
    }

    @Override // X.C1HP8
    public final void LIZJ() {
        LIZIZ(TaskState.START);
        C1HPF c1hpf = this.LIZJ;
        if (c1hpf != null) {
            boolean zLJFF = AbstractC2353911GyQ.LJFF(c1hpf.LIZLLL(), c1hpf.LIZ());
            boolean zLJFF2 = AbstractC2353911GyQ.LJFF(c1hpf.LIZJ(), c1hpf.LIZIZ());
            if (!zLJFF) {
                if (!zLJFF2) {
                    c1hpf.LIZLLL().setRoleInfo(this.LJ);
                    c1hpf.LIZJ().setLiveInfo(this.LJFF);
                    LIZIZ(TaskState.END);
                } else {
                    LIZIZ(TaskState.END);
                }
            } else if (!zLJFF2) {
                LJIIJ(c1hpf).setRoleInfo(this.LJ);
                c1hpf.LIZJ().setLiveInfo(this.LJFF);
                LIZIZ(TaskState.END);
            } else {
                boolean z = !Intrinsics.areEqual(LJIIJ(c1hpf).getRoleInfo(), this.LJ);
                boolean z2 = !Intrinsics.areEqual(((T01GameLiveView) AbstractC2353911GyQ.LJ(0, c1hpf.LIZJ(), new T01GameLiveView[]{c1hpf.LIZJ(), c1hpf.LIZIZ()})).getLiveInfo(), this.LJFF);
                T01GameRoleView t01GameRoleViewLJIIJ = LJIIJ(c1hpf);
                T01GameRoleView t01GameRoleView = (T01GameRoleView) AbstractC2353911GyQ.LJ(8, c1hpf.LIZLLL(), new T01GameRoleView[]{c1hpf.LIZLLL(), c1hpf.LIZ()});
                T01GameLiveView t01GameLiveView = (T01GameLiveView) AbstractC2353911GyQ.LJ(0, c1hpf.LIZJ(), new T01GameLiveView[]{c1hpf.LIZJ(), c1hpf.LIZIZ()});
                T01GameLiveView t01GameLiveView2 = (T01GameLiveView) AbstractC2353911GyQ.LJ(8, c1hpf.LIZJ(), new T01GameLiveView[]{c1hpf.LIZJ(), c1hpf.LIZIZ()});
                StringBuilder sb = StringBuilderCache.get();
                sb.append("needChangeLeft: ");
                sb.append(z);
                sb.append(", needChangeRight: ");
                sb.append(z2);
                String msg = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (z) {
                    if (z2) {
                        LJIIIIZZ(t01GameRoleView, t01GameRoleViewLJIIJ, t01GameLiveView2, t01GameLiveView, new ALambdaS324S0300000_51(t01GameRoleView, this, t01GameLiveView2, 7), new ALambdaS324S0300000_51(t01GameRoleViewLJIIJ, t01GameLiveView, this, 8));
                    } else {
                        LJIIIZ(t01GameRoleView, t01GameRoleViewLJIIJ, new ALambdaS576S0200000_51(t01GameRoleView, this, 13), new ALambdaS576S0200000_51(t01GameRoleViewLJIIJ, this, 14));
                    }
                } else if (z2) {
                    LJIIIZ(t01GameLiveView2, t01GameLiveView, new ALambdaS576S0200000_51(t01GameLiveView2, this, 15), new ALambdaS576S0200000_51(t01GameLiveView, this, 16));
                } else {
                    LIZIZ(TaskState.END);
                }
            }
        }
        if (this.LIZJ == null) {
            LIZIZ(TaskState.END);
        }
    }

    public static T01GameRoleView LJIIJ(C1HPF c1hpf) {
        return (T01GameRoleView) AbstractC2353911GyQ.LJ(0, c1hpf.LIZLLL(), new T01GameRoleView[]{c1hpf.LIZLLL(), c1hpf.LIZ()});
    }

    public ShowInfoTask(T01RoleInfo roleInfo, C1830410xci liveInfo) {
        Intrinsics.checkNotNullParameter(roleInfo, "roleInfo");
        Intrinsics.checkNotNullParameter(liveInfo, "liveInfo");
        this.LJ = roleInfo;
        this.LJFF = liveInfo;
    }
}
