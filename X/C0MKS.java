package X;

import android.content.Context;
import android.view.View;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.textbigemojionly.TextBigEmojiOnlyCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.textbigemojionly.TextBigEmojiOnlyCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.textbigemojionly.TextBigEmojiOnlyState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextViewKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MKS, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MKS extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MT8> f1692O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJII(boolean z) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MT8> LJIJ() {
        return this.f1692O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MJP
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                TextBigEmojiOnlyCellLogic textBigEmojiOnlyCellLogic = new TextBigEmojiOnlyCellLogic(this.LIZJ.f1692O);
                textBigEmojiOnlyCellLogic.setClass(TextBigEmojiOnlyState.class, TextBigEmojiOnlyCellUI.class);
                ((ArrayList) this.LIZ).add(textBigEmojiOnlyCellLogic);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final void LJJJLIIL() {
        this.K = C0MW7.LIZ(LJJIL(), LJJJJJL(), this.x);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJJJJ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        View.OnLongClickListener onLongClickListener = this.E;
        if (onLongClickListener != null) {
            onLongClickListener.onLongClick(v);
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC579400MhD
    public final InterfaceC1709710uU2 provideHandler(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        return new DefaultLongClickHandler(contextLJIILLIIL, message, baseContent) { // from class: X.0MLM
            public final /* synthetic */ Message LJIIIZ;
            public final /* synthetic */ BaseContent LJIIJ;

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIIJJI(View v) {
                C0MLN c0mln;
                TextContent textContent;
                Intrinsics.checkNotNullParameter(v, "v");
                BaseContent baseContent2 = this.LJIIJ;
                String text = null;
                if ((baseContent2 instanceof TextContent) && (textContent = (TextContent) baseContent2) != null) {
                    text = textContent.getText();
                }
                if (IMExtensionsKt.isNonNullOrEmpty(text) && (c0mln = this.LJ) != null) {
                    c0mln.LIZIZ(this.LJIIIZ);
                }
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIIZILJ(View v, C0MZQ c0mzq) {
                TextContent textContent;
                Intrinsics.checkNotNullParameter(v, "v");
                Context context = this.LIZ;
                BaseContent baseContent2 = this.LJIIJ;
                String text = null;
                if ((baseContent2 instanceof TextContent) && (textContent = (TextContent) baseContent2) != null) {
                    text = textContent.getText();
                }
                IMMsgTextViewKt.LIZ(context, text, "bpea-im_text_message_long_click_copy");
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIILIIL(View v, C0MZQ c0mzq) {
                TextContent textContent;
                Intrinsics.checkNotNullParameter(v, "v");
                BaseContent baseContent2 = this.LJIIJ;
                String text = null;
                if ((baseContent2 instanceof TextContent) && (textContent = (TextContent) baseContent2) != null) {
                    text = textContent.getText();
                }
                if (IMExtensionsKt.isNonNullOrEmpty(text)) {
                    Intrinsics.checkNotNull(text);
                    C205157159k.LIZ(text);
                }
            }

            {
                this.LJIIIZ = message;
                this.LJIIJ = baseContent;
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MKS(InjectionAware injectionAware, C0MT8 data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1692O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(contextLJIILLIIL, message, baseContent, zLJJJJJL) { // from class: X.0MLx
            public final boolean LJIIIZ;
            public final /* synthetic */ Message LJIIJ;

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIJJI() {
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return this.LJIIIZ;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                return this.LJIIIZ;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LIZ() {
                return C1710350uV4.LIZLLL(this.LJIIJ);
            }

            {
                TextContent textContent;
                this.LJIIJ = message;
                if (baseContent instanceof TextContent) {
                    textContent = (TextContent) baseContent;
                } else {
                    textContent = null;
                }
                boolean z = true;
                if (textContent != null && textContent.isDefault() && C1736770vBg.LJIIJJI(message)) {
                    z = false;
                }
                this.LJIIIZ = z;
            }
        };
    }
}
