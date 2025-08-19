package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.abtest.IMMsgBubbleDressUpExp;
import com.ss.android.ugc.aweme.im.abtest.IMMsgBubbleMobTrack;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.BGCellState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.BgContentCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.BgContentCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.dressbubble.DressBubbleCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.dressbubble.DressUpCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.dressbubble.DressUpState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.chatcall.ChatCallCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.chatcall.ChatCallCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.chatcall.ChatCallState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MO7, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MO7 extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MO8> f1723O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MO8> LJIJ() {
        return this.f1723O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MO6
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                ChatCallCellLogic chatCallCellLogic = new ChatCallCellLogic(this.LIZJ.f1723O);
                chatCallCellLogic.setClass(ChatCallState.class, ChatCallCellUI.class);
                ((ArrayList) this.LIZ).add(chatCallCellLogic);
                BgContentCellLogic bgContentCellLogic = new BgContentCellLogic(this.LIZJ.f1723O);
                bgContentCellLogic.setClass(BGCellState.class, BgContentCellUI.class);
                ((ArrayList) this.LIZ).add(bgContentCellLogic);
                if (IMMsgBubbleDressUpExp.LIZ()) {
                    DressBubbleCellLogic dressBubbleCellLogic = new DressBubbleCellLogic(this.LIZJ.f1723O);
                    dressBubbleCellLogic.setClass(DressUpState.class, DressUpCellUI.class);
                    ((ArrayList) this.LIZ).add(dressBubbleCellLogic);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJJJZ() {
        if (IMMsgBubbleMobTrack.LIZ()) {
            return true;
        }
        return this instanceof C570540MJd;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MO7(InjectionAware injectionAware, C0MO8 data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1723O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(contextLJIILLIIL, message, baseContent, zLJJJJJL) { // from class: X.0MO9
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIL() {
                return false;
            }
        };
    }
}
