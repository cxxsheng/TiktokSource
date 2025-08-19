package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.system.SystemState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.xplanoerecell.XPlanOeRecallCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.xplanoerecell.XPlanOeRecallCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MU1, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MU1 extends C577040MdP<SystemContent> {
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final int LJIIIIZZ() {
        return 3;
    }

    @Override // X.C577040MdP, X.C0MXR
    public final Object LIZLLL() {
        return LJ();
    }

    @Override // X.C577040MdP
    /* renamed from: LJIIL */
    public final BaseContent LIZLLL() {
        return LJ();
    }

    @Override // X.C577040MdP
    /* renamed from: LJIILJJIL, reason: merged with bridge method [inline-methods] */
    public final SystemContent LJ() {
        return C577340Mdt.LJ(this.LIZ, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MU1(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (C1736770vBg.LJIIJJI(eachMsg) && C1731240v2l.LIZJ(eachMsg) && C1731290v2q.LJIIIZ(eachMsg)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(final InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(100050)) {
            final C0MU0 c0mu0 = new C0MU0(this.LIZ, (SystemContent) this.LIZIZ);
            return new C0MUB(injectionAware, c0mu0) { // from class: X.0MU2
                @Override // X.C0MUB
                public final AbstractC1705740uNd LJJLIIIJ() {
                    return new AbstractC1705740uNd() { // from class: X.0MU3
                        @Override // X.AbstractC1705740uNd
                        public final void LIZ() {
                            XPlanOeRecallCellLogic xPlanOeRecallCellLogic = new XPlanOeRecallCellLogic(this.LIZJ.f1752O);
                            xPlanOeRecallCellLogic.setClass(SystemState.class, XPlanOeRecallCellUI.class);
                            ((ArrayList) this.LIZ).add(xPlanOeRecallCellLogic);
                        }
                    };
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(injectionAware, c0mu0);
                    Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
                    Intrinsics.checkNotNullParameter(c0mu0, "data");
                }
            };
        }
        return LJFF(injectionAware);
    }
}
