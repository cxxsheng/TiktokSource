package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.groupquestioninvite.GroupQuestionInviteCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.groupquestioninvite.GroupQuestionInviteCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.groupquestioninvite.GroupQuestionInviteState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MVh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C573700MVh extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MTJ> f1775O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJIIIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJJJZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MTJ> LJIJ() {
        return this.f1775O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MVi
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                GroupQuestionInviteCellLogic groupQuestionInviteCellLogic = new GroupQuestionInviteCellLogic(this.LIZJ.f1775O);
                groupQuestionInviteCellLogic.setClass(GroupQuestionInviteState.class, GroupQuestionInviteCellUI.class);
                ((ArrayList) this.LIZ).add(groupQuestionInviteCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C573700MVh(InjectionAware injectionAware, C0MTJ data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1775O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(contextLJIILLIIL, message, baseContent, zLJJJJJL) { // from class: X.0MVj
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }
        };
    }
}
