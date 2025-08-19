package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.closeFriend.ApplyCloseFriendCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.closeFriend.ApplyCloseFriendCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.closeFriend.ApplyCloseFriendState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ApplyCloseFriendCardContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MKX, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MKX extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MKW> f1693O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJIJ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MKW> LJIJ() {
        return this.f1693O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MKY
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                ApplyCloseFriendCellLogic applyCloseFriendCellLogic = new ApplyCloseFriendCellLogic(this.LIZJ.f1693O);
                applyCloseFriendCellLogic.setClass(ApplyCloseFriendState.class, ApplyCloseFriendCellUI.class);
                ((ArrayList) this.LIZ).add(applyCloseFriendCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MKX(InjectionAware injectionAware, C0MKW data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1693O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(contextLJIILLIIL, message, baseContent, zLJJJJJL) { // from class: X.0Mi6
            public final /* synthetic */ Message LJIIIZ;
            public final /* synthetic */ BaseContent LJIIJ;

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJFF() {
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIL() {
                ApplyCloseFriendCardContent applyCloseFriendCardContent;
                if (!C579980Mi9.LIZ(this.LJIIIZ)) {
                    BaseContent baseContent2 = this.LJIIJ;
                    if ((baseContent2 instanceof ApplyCloseFriendCardContent) && (applyCloseFriendCardContent = (ApplyCloseFriendCardContent) baseContent2) != null && !applyCloseFriendCardContent.isApplyComplete()) {
                        return super.LJIL();
                    }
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
