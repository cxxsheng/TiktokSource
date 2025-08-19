package com.bytedance.android.livesdk.gamesticker.hok.anim;

import X.AbstractC2361501HPl;
import X.AbstractC2361521HPn;
import X.C1HQH;
import X.C830870Wbq;
import X.InterfaceC2361541HPp;
import com.bytedance.android.livesdk.chatroom.model.RoleInfo;
import com.bytedance.android.livesdk.gamesticker.hok.HokGameRoleView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.ALambdaS324S0300000_51;
import kotlin.jvm.internal.ALambdaS576S0200000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class ShowWinTask extends AbstractC2361521HPn {
    public final RoleInfo LJ;
    public final C830870Wbq LJFF;

    @Override // X.AbstractC2361501HPl
    public final String LJ() {
        return "ShowWinTask";
    }

    @Override // X.AbstractC2361501HPl
    public final void LIZLLL() {
        LIZJ(TaskState.START);
        InterfaceC2361541HPp interfaceC2361541HPp = this.LIZJ;
        if (interfaceC2361541HPp != null) {
            boolean zLJII = AbstractC2361521HPn.LJII(interfaceC2361541HPp);
            boolean zLJIIIIZZ = AbstractC2361521HPn.LJIIIIZZ(interfaceC2361541HPp);
            if (!zLJII) {
                if (!zLJIIIIZZ) {
                    interfaceC2361541HPp.LIZJ().setRoleInfo(this.LJ);
                    interfaceC2361541HPp.LIZIZ().setLiveInfo(this.LJFF);
                    LIZJ(TaskState.END);
                } else {
                    LIZJ(TaskState.END);
                }
            } else if (!zLJIIIIZZ) {
                AbstractC2361521HPn.LJI(interfaceC2361541HPp).setRoleInfo(this.LJ);
                interfaceC2361541HPp.LIZIZ().setLiveInfo(this.LJFF);
                LIZJ(TaskState.END);
            } else {
                boolean z = true;
                boolean z2 = !Intrinsics.areEqual(AbstractC2361521HPn.LJI(interfaceC2361541HPp).getRoleInfo(), this.LJ);
                if (interfaceC2361541HPp.LIZIZ().getVisibility() == 0) {
                    interfaceC2361541HPp.LIZIZ().setLiveInfo(this.LJFF);
                    z = false;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("left visible, needChangeLeft: ");
                sb.append(z2);
                sb.append(", right visible needChangeRight: ");
                sb.append(z);
                AbstractC2361501HPl.LIZIZ(StringBuilderCache.release(sb));
                if (z2) {
                    if (z) {
                        HokGameRoleView hokGameRoleViewLJI = AbstractC2361521HPn.LJI(interfaceC2361541HPp);
                        HokGameRoleView hokGameRoleViewLJFF = AbstractC2361521HPn.LJFF(interfaceC2361541HPp);
                        C1HQH c1hqhLJIILIIL = LJIILIIL(interfaceC2361541HPp);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("needChangeRight  rightVisibleView:");
                        sb2.append(c1hqhLJIILIIL);
                        AbstractC2361501HPl.LIZIZ(StringBuilderCache.release(sb2));
                        LJIIJJI(hokGameRoleViewLJFF, hokGameRoleViewLJI, interfaceC2361541HPp.LIZIZ(), c1hqhLJIILIIL.getView(), new ALambdaS324S0300000_51(hokGameRoleViewLJFF, this, interfaceC2361541HPp, 5), new ALambdaS324S0300000_51(hokGameRoleViewLJI, c1hqhLJIILIIL, this, 6));
                    } else {
                        HokGameRoleView hokGameRoleViewLJI2 = AbstractC2361521HPn.LJI(interfaceC2361541HPp);
                        HokGameRoleView hokGameRoleViewLJFF2 = AbstractC2361521HPn.LJFF(interfaceC2361541HPp);
                        LJIIL(hokGameRoleViewLJFF2, hokGameRoleViewLJI2, new ALambdaS576S0200000_51(hokGameRoleViewLJFF2, this, 9), new ALambdaS576S0200000_51(hokGameRoleViewLJI2, this, 10));
                    }
                } else if (z) {
                    C1HQH c1hqhLJIILIIL2 = LJIILIIL(interfaceC2361541HPp);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("needChangeRight  rightVisibleView:");
                    sb3.append(c1hqhLJIILIIL2);
                    AbstractC2361501HPl.LIZIZ(StringBuilderCache.release(sb3));
                    LJIIL(interfaceC2361541HPp.LIZIZ(), c1hqhLJIILIIL2.getView(), new ALambdaS576S0200000_51(interfaceC2361541HPp, this, 11), new ALambdaS576S0200000_51(c1hqhLJIILIIL2, this, 12));
                } else {
                    LIZJ(TaskState.END);
                }
            }
        }
        if (this.LIZJ == null) {
            LIZJ(TaskState.END);
        }
    }

    public final C1HQH LJIILIIL(InterfaceC2361541HPp viewGetter) {
        Intrinsics.checkNotNullParameter(viewGetter, "viewGetter");
        if (viewGetter.LJ().getVisibility() == 0) {
            return viewGetter.LJ();
        }
        if (viewGetter.LIZLLL().getVisibility() == 0) {
            return viewGetter.LIZLLL();
        }
        return viewGetter.LIZIZ();
    }

    public ShowWinTask(RoleInfo roleInfo, C830870Wbq winInfo) {
        Intrinsics.checkNotNullParameter(roleInfo, "roleInfo");
        Intrinsics.checkNotNullParameter(winInfo, "winInfo");
        this.LJ = roleInfo;
        this.LJFF = winInfo;
    }
}
