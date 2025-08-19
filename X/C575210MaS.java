package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.format.rips.profit.voicechat.card.FormatVoiceChatCellLogic;
import com.ss.android.ugc.aweme.im.format.rips.profit.voicechat.card.FormatVoiceChatCellUI;
import com.ss.android.ugc.aweme.im.format.rips.profit.voicechat.card.FormatVoiceChatState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MaS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C575210MaS extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C575220MaT> f1798O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C575220MaT> LJIJ() {
        return this.f1798O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MaU
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                FormatVoiceChatCellLogic formatVoiceChatCellLogic = new FormatVoiceChatCellLogic(this.LIZJ.f1798O);
                formatVoiceChatCellLogic.setClass(FormatVoiceChatState.class, FormatVoiceChatCellUI.class);
                ((ArrayList) this.LIZ).add(formatVoiceChatCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C575210MaS(InjectionAware injectionAware, C575220MaT data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1798O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zIsSelf = message.isSelf();
        return new C575070MaE(contextLJIILLIIL, message, baseContent, zIsSelf) { // from class: X.0MaG
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LIZLLL() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILJJIL() {
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIL() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJJ() {
                return true;
            }
        };
    }
}
