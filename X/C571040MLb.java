package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.enterprisePlatform.EPlatFormCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.enterprisePlatform.EPlatFormCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.enterprisePlatform.EPlatFormState;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MLb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C571040MLb extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C571050MLc> f1705O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C571050MLc> LJIJ() {
        return this.f1705O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MLa
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                EPlatFormCellLogic ePlatFormCellLogic = new EPlatFormCellLogic(this.LIZJ.f1705O);
                ePlatFormCellLogic.setClass(EPlatFormState.class, EPlatFormCellUI.class);
                ((ArrayList) this.LIZ).add(ePlatFormCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C571040MLb(InjectionAware injectionAware, C571050MLc data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1705O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(contextLJIILLIIL, message, baseContent, zLJJJJJL) { // from class: X.0MLe
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJFF() {
                SingleSessionInfo singleSessionInfo;
                SessionInfo sessionInfo = this.LJIIIIZZ;
                IMUser fromUser = null;
                if ((sessionInfo instanceof SingleSessionInfo) && (singleSessionInfo = (SingleSessionInfo) sessionInfo) != null) {
                    fromUser = singleSessionInfo.getFromUser();
                }
                if (IMUserExtKt.LJ(fromUser)) {
                    return false;
                }
                return super.LJFF();
            }
        };
    }
}
