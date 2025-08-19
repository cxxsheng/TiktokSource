package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.livechatchannelshare.LiveChatChannelShareCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.livechatchannelshare.LiveChatChannelShareCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.livechatchannelshare.LiveChatChannelShareState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MUl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C573480MUl extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C573300MTt> f1760O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJIIIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C573300MTt> LJIJ() {
        return this.f1760O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MUm
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                LiveChatChannelShareCellLogic liveChatChannelShareCellLogic = new LiveChatChannelShareCellLogic(this.LIZJ.f1760O);
                liveChatChannelShareCellLogic.setClass(LiveChatChannelShareState.class, LiveChatChannelShareCellUI.class);
                ((ArrayList) this.LIZ).add(liveChatChannelShareCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C573480MUl(InjectionAware injectionAware, C573300MTt data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1760O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(contextLJIILLIIL, message, baseContent, zLJJJJJL) { // from class: X.0MUn
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }
        };
    }
}
