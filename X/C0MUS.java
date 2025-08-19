package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TimeCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyState;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.ailoading.AILoadingCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.ailoading.AILoadingCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MUS, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MUS extends C573750MVm {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MUS(Message msg) {
        super(msg, null);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C573750MVm, X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        return C1717240ugB.LIZ(eachMsg);
    }

    @Override // X.C573750MVm, com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(final InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(100017)) {
            return new C0MW4(injectionAware, this) { // from class: X.0MW1
                @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
                public final boolean LJJIIJ() {
                    return false;
                }

                @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
                public final boolean LJJIIJZLJL() {
                    return true;
                }

                @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
                public final boolean LJJIJ() {
                    return false;
                }

                @Override // X.C0MW4
                public final AbstractC1705740uNd LJJLIIIJ() {
                    return new AbstractC1705740uNd() { // from class: X.0MW2
                        @Override // X.AbstractC1705740uNd
                        public final void LIZ() {
                            AILoadingCellLogic aILoadingCellLogic = new AILoadingCellLogic(this.LIZJ.f1777O);
                            aILoadingCellLogic.setClass(TextOnlyState.class, AILoadingCellUI.class);
                            ((ArrayList) this.LIZ).add(aILoadingCellLogic);
                            ((ArrayList) this.LIZIZ).add(TimeCellLogic.class);
                        }
                    };
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(injectionAware, this);
                    Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
                    Intrinsics.checkNotNullParameter(this, "data");
                }

                @Override // X.C0MW4, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
                public final InterfaceC1709500uTh LJJJJZI(Message message, BaseContent baseContent) {
                    Intrinsics.checkNotNullParameter(message, "message");
                    final C0MW3 c0mw3 = (C0MW3) super.LJJJJZI(message, baseContent);
                    return new InterfaceC1709500uTh() { // from class: X.0uTj
                        @Override // X.InterfaceC1709500uTh
                        public final boolean LIZ() {
                            return c0mw3.LIZ();
                        }

                        @Override // X.InterfaceC1709500uTh
                        public final boolean LIZIZ() {
                            return false;
                        }

                        @Override // X.InterfaceC1709500uTh
                        public final boolean LIZJ() {
                            return c0mw3.LIZJ();
                        }

                        @Override // X.InterfaceC1709500uTh
                        public final boolean LIZLLL() {
                            return c0mw3.LIZLLL();
                        }

                        @Override // X.InterfaceC1709500uTh
                        public final boolean LJ() {
                            return c0mw3.LJ();
                        }

                        @Override // X.InterfaceC1709500uTh
                        public final boolean LJFF() {
                            return c0mw3.LJFF();
                        }

                        @Override // X.InterfaceC1709500uTh
                        public final boolean LJI() {
                            return c0mw3.LJI();
                        }

                        @Override // X.InterfaceC1709500uTh
                        public final boolean LJII() {
                            return c0mw3.LJII();
                        }

                        @Override // X.InterfaceC1709500uTh
                        public final boolean LJIIIIZZ() {
                            return c0mw3.LJIIIIZZ();
                        }

                        @Override // X.InterfaceC1709500uTh
                        public final boolean LJIIIZ() {
                            return c0mw3.LJIIIZ();
                        }

                        @Override // X.InterfaceC1709500uTh
                        public final boolean LJIIJ() {
                            return c0mw3.LJIIJ();
                        }

                        @Override // X.InterfaceC1709500uTh
                        public final boolean LJIIJJI() {
                            return c0mw3.LJIIJJI();
                        }

                        @Override // X.InterfaceC1709500uTh
                        public final boolean LJIIL() {
                            return c0mw3.LJIIL();
                        }

                        @Override // X.InterfaceC1709500uTh
                        public final boolean LJIILIIL() {
                            return c0mw3.LJIILIIL();
                        }

                        @Override // X.InterfaceC1709500uTh
                        public final boolean LJIILJJIL() {
                            return c0mw3.LJIILJJIL();
                        }

                        @Override // X.InterfaceC1709500uTh
                        public final boolean LJIILL() {
                            return c0mw3.LJIILL();
                        }

                        @Override // X.InterfaceC1709500uTh
                        public final boolean LJIILLIIL() {
                            return c0mw3.LJIILLIIL();
                        }

                        @Override // X.InterfaceC1709500uTh
                        public final boolean LJIIZILJ() {
                            return c0mw3.LJIIZILJ();
                        }

                        @Override // X.InterfaceC1709500uTh
                        public final boolean LJIJ() {
                            return c0mw3.LJIJ();
                        }

                        @Override // X.InterfaceC1709500uTh
                        public final boolean LJIJI() {
                            return c0mw3.LJIJI();
                        }

                        @Override // X.InterfaceC1709500uTh
                        public final boolean LJIJJ() {
                            return c0mw3.LJIJJ();
                        }

                        @Override // X.InterfaceC1709500uTh
                        public final boolean LJIJJLI() {
                            return c0mw3.LJIJJLI();
                        }

                        @Override // X.InterfaceC1709500uTh
                        public final boolean LJIL() {
                            return c0mw3.LJIL();
                        }

                        @Override // X.InterfaceC1709500uTh
                        public final boolean LJJ() {
                            return c0mw3.LJJ();
                        }

                        @Override // X.InterfaceC1709500uTh
                        public final boolean LJJI() {
                            return c0mw3.LJJI();
                        }

                        @Override // X.InterfaceC1709500uTh
                        public final boolean LJJIFFI() {
                            return c0mw3.LJJIFFI();
                        }

                        @Override // X.InterfaceC1709500uTh
                        public final boolean x0() {
                            return c0mw3.x0();
                        }
                    };
                }
            };
        }
        return LJFF(injectionAware);
    }
}
