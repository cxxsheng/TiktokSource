package X;

import android.content.Context;
import android.view.View;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.textweblinkcard.TextWebLinkCardCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.textweblinkcard.TextWebLinkCardCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.textweblinkcard.TextWebLinkCardState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImUrlParseToVideoSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.utils.Options;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MVw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C573850MVw extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C573740MVl> f1776O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJIIIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C573740MVl> LJIJ() {
        return this.f1776O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJJJZ() {
        return ImUrlParseToVideoSetting.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MVx
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                TextWebLinkCardCellLogic textWebLinkCardCellLogic = new TextWebLinkCardCellLogic(this.LIZJ.f1776O);
                textWebLinkCardCellLogic.setClass(TextWebLinkCardState.class, TextWebLinkCardCellUI.class);
                ((ArrayList) this.LIZ).add(textWebLinkCardCellLogic);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC579400MhD
    public final InterfaceC1709710uU2 provideHandler(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        return new DefaultLongClickHandler(message, baseContent, this, contextLJIILLIIL) { // from class: X.0MVv
            public final /* synthetic */ BaseContent LJIIIZ;
            public final /* synthetic */ C573850MVw LJIIJ;

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIILIIL(View v, C0MZQ c0mzq) {
                TextContent textContent;
                Intrinsics.checkNotNullParameter(v, "v");
                C573850MVw c573850MVw = this.LJIIJ;
                BaseContent baseContent2 = this.LJIIIZ;
                c573850MVw.getClass();
                String text = null;
                if ((baseContent2 instanceof TextContent) && (textContent = (TextContent) baseContent2) != null) {
                    text = textContent.getText();
                }
                if (IMExtensionsKt.isNonNullOrEmpty(text)) {
                    Intrinsics.checkNotNull(text);
                    C205157159k.LIZ(text);
                }
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIIZILJ(View v, C0MZQ c0mzq) {
                TextContent textContent;
                Intrinsics.checkNotNullParameter(v, "v");
                Context context = this.LIZ;
                C573850MVw c573850MVw = this.LJIIJ;
                BaseContent baseContent2 = this.LJIIIZ;
                c573850MVw.getClass();
                String text = null;
                if ((baseContent2 instanceof TextContent) && (textContent = (TextContent) baseContent2) != null) {
                    text = textContent.getText();
                }
                Options.copyToClipboard(context, text, "bpea-im_text_message_long_click_copy");
            }

            {
                this.LJIIIZ = baseContent;
                this.LJIIJ = this;
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C573850MVw(InjectionAware injectionAware, C573740MVl data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1776O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(contextLJIILLIIL, message, baseContent, zLJJJJJL) { // from class: X.0MVy
            public final boolean LJIIIZ;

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

            {
                TextContent textContent;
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
