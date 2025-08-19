package X;

import android.content.Context;
import android.view.View;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.textbigemojianimation.TextBigEmojiAnimationCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.textbigemojianimation.TextBigEmojiAnimationCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.textbigemojianimation.TextBigEmojiAnimationState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextViewKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MLP, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MLP extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MXR<? extends BaseContent>> f1702O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJII(boolean z) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MXR<? extends BaseContent>> LJIJ() {
        return this.f1702O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MLQ
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                TextBigEmojiAnimationCellLogic textBigEmojiAnimationCellLogic = new TextBigEmojiAnimationCellLogic(this.LIZJ.f1702O);
                textBigEmojiAnimationCellLogic.setClass(TextBigEmojiAnimationState.class, TextBigEmojiAnimationCellUI.class);
                ((ArrayList) this.LIZ).add(textBigEmojiAnimationCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MLP(InjectionAware injectionAware, C0MXR<? extends BaseContent> data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1702O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(contextLJIILLIIL, message, baseContent, zLJJJJJL) { // from class: X.0MLw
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

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC579400MhD
    public final InterfaceC1709710uU2 provideHandler(final Message message, final BaseContent baseContent) {
        final TextContent textContent;
        Intrinsics.checkNotNullParameter(message, "message");
        if (baseContent instanceof TextContent) {
            textContent = (TextContent) baseContent;
        } else {
            textContent = null;
        }
        final Context contextLJIILLIIL = LJIILLIIL();
        return new DefaultLongClickHandler(baseContent, textContent, contextLJIILLIIL) { // from class: X.0MLO
            public final /* synthetic */ TextContent LJIIJ;

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIIJJI(View v) {
                String text;
                C0MLN c0mln;
                Intrinsics.checkNotNullParameter(v, "v");
                TextContent textContent2 = this.LJIIJ;
                if (textContent2 != null) {
                    text = textContent2.getText();
                } else {
                    text = null;
                }
                if (IMExtensionsKt.isNonNullOrEmpty(text) && (c0mln = this.LJ) != null) {
                    c0mln.LIZIZ(this.LJIIIZ);
                }
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIILIIL(View v, C0MZQ c0mzq) {
                String text;
                Intrinsics.checkNotNullParameter(v, "v");
                TextContent textContent2 = this.LJIIJ;
                if (textContent2 != null && (text = textContent2.getText()) != null && IMExtensionsKt.isNonNullOrEmpty(text)) {
                    C205157159k.LIZ(text);
                }
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIIZILJ(View v, C0MZQ c0mzq) {
                String text;
                Intrinsics.checkNotNullParameter(v, "v");
                Context context = this.LIZ;
                TextContent textContent2 = this.LJIIJ;
                if (textContent2 != null) {
                    text = textContent2.getText();
                } else {
                    text = null;
                }
                IMMsgTextViewKt.LIZ(context, text, "bpea-im_text_message_long_click_copy");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextLJIILLIIL, this.LJIIIZ, baseContent);
                this.LJIIJ = textContent;
            }
        };
    }
}
