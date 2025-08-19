package X;

import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextViewKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MLK, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MLK extends BasicViewHolder<C0MT8> {
    public IMMsgTextView M4;
    public TextContent N4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean I3() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean R2(boolean z) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean J3() {
        if (this.n4 != null && !this.g2) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        this.M4 = (IMMsgTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.content_layout);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MLK(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void X3(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.p2 = C0MW7.LIZ(msg, this.u2, this.n4);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.InterfaceC576170Mc0
    public final boolean handleContentLongClick(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        IMMsgTextView iMMsgTextView = this.M4;
        if (iMMsgTextView != null) {
            IMMsgTextViewKt.LJIIIIZZ(iMMsgTextView, Z2(), this.N4, this);
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MLv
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                TextContent textContent;
                super(context, message, baseContent, z);
                this.LJIIJ = message;
                Intrinsics.checkNotNull(context);
                if (baseContent instanceof TextContent) {
                    textContent = (TextContent) baseContent;
                } else {
                    textContent = null;
                }
                boolean z2 = true;
                if (textContent != null && textContent.isDefault() && C1736770vBg.LJIIJJI(message)) {
                    z2 = false;
                }
                this.LJIIIZ = z2;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.InterfaceC579400MhD
    public final InterfaceC1709710uU2 provideHandler(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        return new DefaultLongClickHandler(baseContent, this, context) { // from class: X.0MLL
            public final /* synthetic */ C0MLK LJIIJ;

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIIJJI(View v) {
                String text;
                C0MLN c0mln;
                Intrinsics.checkNotNullParameter(v, "v");
                TextContent textContent = this.LJIIJ.N4;
                if (textContent != null) {
                    text = textContent.getText();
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
                TextContent textContent = this.LJIIJ.N4;
                if (textContent != null) {
                    text = textContent.getText();
                } else {
                    text = null;
                }
                if (IMExtensionsKt.isNonNullOrEmpty(text)) {
                    Intrinsics.checkNotNull(text);
                    C205157159k.LIZ(text);
                }
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIIZILJ(View v, C0MZQ c0mzq) {
                Intrinsics.checkNotNullParameter(v, "v");
                C0MLK c0mlk = this.LJIIJ;
                IMMsgTextView iMMsgTextView = c0mlk.M4;
                if (iMMsgTextView != null) {
                    IMMsgTextViewKt.LIZIZ(iMMsgTextView, c0mlk.N4);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, this.LJIIIZ, baseContent);
                this.LJIIJ = this;
                Intrinsics.checkNotNull(context);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) {
        View view;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        TextContent textContent = (TextContent) item.LIZIZ;
        this.N4 = textContent;
        if (this.n4 != null && textContent != null) {
            IMMsgTextView iMMsgTextView = this.M4;
            if (iMMsgTextView != null) {
                IMMsgTextViewKt.LJII(iMMsgTextView, Z2(), textContent, this.p2, false, this.u2, null, null, 104);
            }
            IMMsgTextView iMMsgTextView2 = this.M4;
            if (iMMsgTextView2 != null) {
                iMMsgTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.TextPrimary));
            }
            ContentViewContainer contentViewContainer = this.x;
            if (contentViewContainer != null) {
                view = contentViewContainer.LIZ;
            } else {
                view = null;
            }
            C1435805cv.LIZIZ(view, textContent.getText());
        }
    }
}
