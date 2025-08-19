package X;

import Y.AObjectS169S0100000_32;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectedStatus;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sto, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1648810sto implements Function1<GiftStateMachineConfig.Event, Boolean> {
    public final GiftContext a;

    public C1648810sto(GiftContext giftContext) {
        Intrinsics.checkNotNullParameter(giftContext, "giftContext");
        this.a = giftContext;
        giftContext.jl1().LIZJ().LIZ(this);
        C1644670sn8.LIZLLL("GiftDialogViewModel", null, new AObjectS169S0100000_32(this, 25), true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel, java.lang.Integer, java.util.List] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [X.0sml, X.0som, X.0sop, com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo, com.bytedance.android.livesdk.gift.model.IGiftBuffInfo, java.lang.String, java.util.List] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(GiftStateMachineConfig.Event event) {
        List<InterfaceC1648860stt> listLIZ;
        boolean zLJIIIIZZ;
        GiftStateMachineConfig.Event event2 = event;
        Intrinsics.checkNotNullParameter(event2, "event");
        boolean z = false;
        z = false;
        z = false;
        InterfaceC1641350shm interfaceC1641350shmLIZJ = C1644670sn8.LIZJ(false);
        C1645720sop c1645720sop = 0;
        if (interfaceC1641350shmLIZJ != null && (listLIZ = interfaceC1641350shmLIZJ.LIZ()) != null) {
            Iterator<T> it = listLIZ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                InterfaceC1648860stt interfaceC1648860stt = (InterfaceC1648860stt) it.next();
                if (interfaceC1648860stt != 0) {
                    if (event2 instanceof C1650120svv) {
                        zLJIIIIZZ = interfaceC1648860stt.LJIIIIZZ(((C1650120svv) event2).LIZIZ, SelectedStatus.CLICK, c1645720sop);
                        c1645720sop = c1645720sop;
                    } else if (event2 instanceof C1649160suN) {
                        event2.getClass();
                        interfaceC1648860stt.LJFF();
                    } else if (event2 instanceof C1648870stu) {
                        C1648870stu c1648870stu = (C1648870stu) event2;
                        zLJIIIIZZ = interfaceC1648860stt.LJIIIZ(c1648870stu.LIZIZ, c1648870stu.LJFF, z ? 1 : 0, c1648870stu.LJ, z ? 1 : 0, c1645720sop, z ? 1 : 0, c1648870stu.LJII, c1645720sop, c1645720sop, c1645720sop, c1645720sop, c1645720sop, c1645720sop, c1645720sop);
                        c1645720sop = c1645720sop;
                    } else if (event2 instanceof C1649000su7) {
                        interfaceC1648860stt.LJIILL(((C1649000su7) event2).LIZIZ);
                    } else if (event2 instanceof C1644680sn9) {
                        interfaceC1648860stt.LJIILJJIL();
                    } else if (event2 instanceof C1647780ss9) {
                        interfaceC1648860stt.LJIJ();
                    } else if (event2 instanceof C180Y) {
                        interfaceC1648860stt.LIZ();
                    } else if (event2 instanceof C1648450stE) {
                        zLJIIIIZZ = interfaceC1648860stt.LJIIIIZZ(c1645720sop, SelectedStatus.CLICK, c1645720sop);
                        c1645720sop = c1645720sop;
                    } else if (event2 instanceof C1648510stK) {
                        zLJIIIIZZ = interfaceC1648860stt.LJIIIIZZ(c1645720sop, SelectedStatus.CLICK, c1645720sop);
                        c1645720sop = c1645720sop;
                    } else if (event2 instanceof C1649210suS) {
                        event2.getClass();
                        AbsPanel absPanel = c1645720sop;
                        int i = z ? 1 : 0;
                        z = z ? 1 : 0;
                        IBaseUser iBaseUser = c1645720sop;
                        ?? r11 = c1645720sop;
                        zLJIIIIZZ = interfaceC1648860stt.LJII(absPanel, i, z ? 1 : 0, iBaseUser, z, r11, r11, r11, r11, r11, r11, r11, z ? 1 : 0, r11, r11);
                        c1645720sop = r11;
                    } else {
                        continue;
                    }
                    if (zLJIIIIZZ) {
                        z = true;
                        break;
                    }
                }
            }
        }
        return Boolean.valueOf(z);
    }
}
