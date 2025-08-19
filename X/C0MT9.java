package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.textonceview.TextOnceViewCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.textonceview.TextOnceViewCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MT9, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MT9 extends C573750MVm {
    @Override // X.C573750MVm, X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MT9(Message msg) {
        super(msg, null);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C573750MVm, com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(final InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(this.LIZ.getMsgType())) {
            return new C0MW4(injectionAware, this) { // from class: X.0MVp
                @Override // X.C0MW4, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
                public final void LJJJLIIL() {
                    this.K = false;
                }

                @Override // X.C0MW4
                public final AbstractC1705740uNd LJJLIIIJ() {
                    return new AbstractC1705740uNd() { // from class: X.0MVq
                        @Override // X.AbstractC1705740uNd
                        public final void LIZ() {
                            TextOnceViewCellLogic textOnceViewCellLogic = new TextOnceViewCellLogic(this.LIZJ.f1777O);
                            textOnceViewCellLogic.setClass(TextOnlyState.class, TextOnceViewCellUI.class);
                            ((ArrayList) this.LIZ).add(textOnceViewCellLogic);
                        }
                    };
                }

                @Override // X.C0MW4, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
                public final boolean LJJJJZ() {
                    return !C539450Kyy.LIZJ(LJJIL());
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(injectionAware, this);
                    Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
                    Intrinsics.checkNotNullParameter(this, "data");
                }

                @Override // X.C0MW4, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
                public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
                    Intrinsics.checkNotNullParameter(message, "message");
                    final Context contextLJIILLIIL = LJIILLIIL();
                    final boolean zLJJJJJL = LJJJJJL();
                    return new C575070MaE(contextLJIILLIIL, message, baseContent, zLJJJJJL) { // from class: X.0MVr
                        public final /* synthetic */ Message LJIIIZ;

                        @Override // X.C575070MaE, X.InterfaceC1709500uTh
                        public final boolean LJIIL() {
                            return false;
                        }

                        @Override // X.C575070MaE, X.InterfaceC1709500uTh
                        public final boolean LJIILIIL() {
                            return true;
                        }

                        @Override // X.C575070MaE, X.InterfaceC1709500uTh
                        public final boolean LJIL() {
                            if (super.LJIL() && !C539450Kyy.LIZJ(this.LJIIIZ)) {
                                return true;
                            }
                            return false;
                        }

                        {
                            this.LJIIIZ = message;
                        }
                    };
                }
            };
        }
        return LJFF(injectionAware);
    }
}
