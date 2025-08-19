package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.onecardbanner.OneCardBannerCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.onecardbanner.OneCardBannerCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.onecardbanner.OneCardBannerState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.MessageConfManager;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.MessageMenu;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MUP, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MUP extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C573310MTu> f1756O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJJJZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C573310MTu> LJIJ() {
        return this.f1756O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return new AbstractC1705740uNd() { // from class: X.0MUQ
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                OneCardBannerCellLogic oneCardBannerCellLogic = new OneCardBannerCellLogic(this.LIZJ.f1756O);
                oneCardBannerCellLogic.setClass(OneCardBannerState.class, OneCardBannerCellUI.class);
                ((ArrayList) this.LIZ).add(oneCardBannerCellLogic);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705730uNc LJIIJJI() {
        return new C1704110uL0();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJIIJ() {
        return super.LJJIIJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MUP(InjectionAware injectionAware, C573310MTu data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1756O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(contextLJIILLIIL, message, baseContent, zLJJJJJL) { // from class: X.0MhA
            public final /* synthetic */ Message LJIIIZ;
            public final /* synthetic */ BaseContent LJIIJ;

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIJJI() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJFF() {
                Integer numValueOf;
                int msgType = this.LJIIIZ.getMsgType();
                BaseContent baseContent2 = this.LJIIJ;
                if (baseContent2 != null) {
                    numValueOf = Integer.valueOf(baseContent2.getType());
                } else {
                    numValueOf = null;
                }
                return MessageConfManager.LJIIJJI(msgType, numValueOf, MessageMenu.Like);
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILJJIL() {
                Integer numValueOf;
                int msgType = this.LJIIIZ.getMsgType();
                BaseContent baseContent2 = this.LJIIJ;
                if (baseContent2 != null) {
                    numValueOf = Integer.valueOf(baseContent2.getType());
                } else {
                    numValueOf = null;
                }
                return MessageConfManager.LJIIJJI(msgType, numValueOf, MessageMenu.Delete);
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILLIIL() {
                Integer numValueOf;
                if (!this.LJIIIZ.isSelf()) {
                    int msgType = this.LJIIIZ.getMsgType();
                    BaseContent baseContent2 = this.LJIIJ;
                    if (baseContent2 != null) {
                        numValueOf = Integer.valueOf(baseContent2.getType());
                    } else {
                        numValueOf = null;
                    }
                    if (MessageConfManager.LJIIJJI(msgType, numValueOf, MessageMenu.Report)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIL() {
                Integer numValueOf;
                if (this.LJIIIZ.isSelf()) {
                    int msgType = this.LJIIIZ.getMsgType();
                    BaseContent baseContent2 = this.LJIIJ;
                    if (baseContent2 != null) {
                        numValueOf = Integer.valueOf(baseContent2.getType());
                    } else {
                        numValueOf = null;
                    }
                    if (MessageConfManager.LJIIJJI(msgType, numValueOf, MessageMenu.Recall)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            {
                this.LJIIIZ = message;
                this.LJIIJ = baseContent;
            }
        };
    }
}
