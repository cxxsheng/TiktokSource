package X;

import android.text.SpannableString;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.IAIAutoReplyMessage;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.ui.NoMoreSpaceTextView;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.PublicScreenConfig$ViewBinderType;
import com.bytedance.android.livesdk.interactivity.publicscreen.plugin.messagemodel.PublicScreenAIAutoReplyViewHolder;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rKu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1588730rKu implements InterfaceC1588820rL3<AbstractC1586720rHf, PublicScreenAIAutoReplyViewHolder> {
    public final PublicScreenConfig$ViewBinderType LIZ = PublicScreenConfig$ViewBinderType.AI_AUTO_REPLY;

    @Override // X.InterfaceC1588820rL3
    public final PublicScreenConfig$ViewBinderType LIZJ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1588820rL3
    public final AbstractC1589150rLa LIZ(LayoutInflater layoutInflater, ViewGroup parent, InterfaceC1385405Np interfaceC1385405Np) throws Throwable {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d3c85, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams() == null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new RecyclerView.LayoutParams(-1, -2));
        }
        return new PublicScreenAIAutoReplyViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // X.InterfaceC1588820rL3
    public final void LIZLLL(AbstractC1589150rLa abstractC1589150rLa, AbstractC1588420rKP abstractC1588420rKP, int i, C1588990rLK c1588990rLK) {
        C1588870rL8.LIZ(this, abstractC1589150rLa, abstractC1588420rKP, i, c1588990rLK);
    }

    @Override // X.InterfaceC1588820rL3
    public final void LIZIZ(AbstractC1589150rLa abstractC1589150rLa, AbstractC1588420rKP abstractC1588420rKP, int i, C1588990rLK c1588990rLK) {
        InterfaceC1588880rL9 interfaceC1588880rL9LLJI;
        C1589280rLn c1589280rLnLIZ;
        CharSequence charSequence;
        Spanned spanned;
        String replyContent;
        InterfaceC1585630rFu value;
        final PublicScreenAIAutoReplyViewHolder viewHolder = (PublicScreenAIAutoReplyViewHolder) abstractC1589150rLa;
        AbstractC1586720rHf item = (AbstractC1586720rHf) abstractC1588420rKP;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(item, "item");
        viewHolder.getClass();
        viewHolder.k.invoke(item);
        InterfaceC1589330rLs interfaceC1589330rLs = viewHolder.d;
        if (interfaceC1589330rLs != null) {
            interfaceC1589330rLs.setDispatchCallback(viewHolder);
        }
        InterfaceC1702406ep<InterfaceC1585630rFu> interfaceC1702406epLIZ = C1578100r3l.LIZ(null);
        if (interfaceC1702406epLIZ != null && (value = interfaceC1702406epLIZ.getValue()) != null) {
            interfaceC1588880rL9LLJI = value.LLJI();
        } else {
            interfaceC1588880rL9LLJI = null;
        }
        if (interfaceC1588880rL9LLJI != null) {
            item.LJIIJJI().LIZ.LIZIZ = C1588470rKU.LIZJ(interfaceC1588880rL9LLJI, item);
            viewHolder.i2(interfaceC1588880rL9LLJI, item, false);
        }
        viewHolder.e.setAlwaysInvalidate(item.LJIIJJI().LIZJ);
        InterfaceC1588860rL7<AbstractC1586930rI0> interfaceC1588860rL7 = viewHolder.i;
        if (interfaceC1588860rL7 != null) {
            c1589280rLnLIZ = interfaceC1588860rL7.LIZ(item, new C1589400rLz(false), new InterfaceC1589170rLc<AbstractC1586930rI0>() { // from class: X.0rL1
                @Override // X.InterfaceC1589170rLc
                public final void LIZ(AbstractC1586930rI0 message, C1589280rLn rendResult) {
                    Spanned spanned2;
                    Intrinsics.checkNotNullParameter(message, "message");
                    Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                    C1592390rQo c1592390rQo = C1592380rQn.LIZ;
                    NoMoreSpaceTextView noMoreSpaceTextView = viewHolder.e;
                    CharSequence charSequence2 = rendResult.LIZ;
                    if (charSequence2 == null) {
                        charSequence2 = "";
                    }
                    C1592380rQn.LIZIZ(noMoreSpaceTextView, charSequence2);
                    NoMoreSpaceTextView noMoreSpaceTextView2 = viewHolder.e;
                    C1592560rR5 c1592560rR5 = C1592560rR5.LIZ;
                    CharSequence text = noMoreSpaceTextView2.getText();
                    if (text instanceof Spanned) {
                        spanned2 = (Spanned) text;
                    } else {
                        spanned2 = null;
                    }
                    c1592560rR5.getClass();
                    C1592560rR5.LIZ(spanned2, noMoreSpaceTextView2, null);
                }
            });
        } else {
            c1589280rLnLIZ = null;
        }
        C1592390rQo c1592390rQo = C1592380rQn.LIZ;
        NoMoreSpaceTextView noMoreSpaceTextView = viewHolder.e;
        if (c1589280rLnLIZ == null || (charSequence = c1589280rLnLIZ.LIZ) == null) {
            charSequence = "";
        }
        C1592380rQn.LIZIZ(noMoreSpaceTextView, charSequence);
        NoMoreSpaceTextView noMoreSpaceTextView2 = viewHolder.e;
        C1592560rR5 c1592560rR5 = C1592560rR5.LIZ;
        CharSequence text = noMoreSpaceTextView2.getText();
        if (text instanceof Spanned) {
            spanned = (Spanned) text;
        } else {
            spanned = null;
        }
        c1592560rR5.getClass();
        C1592560rR5.LIZ(spanned, noMoreSpaceTextView2, null);
        NoMoreSpaceTextView noMoreSpaceTextView3 = viewHolder.e;
        if (c1588990rLK != null) {
            c1588990rLK.LIZ(noMoreSpaceTextView3, true);
        }
        InterfaceC1588860rL7<AbstractC1586930rI0> interfaceC1588860rL72 = viewHolder.i;
        if (interfaceC1588860rL72 != null) {
            interfaceC1588860rL72.LIZIZ(item);
        }
        float fLJIIIZ = UtilityKotlinExtentionsKt.LJIIIZ(14);
        IAIAutoReplyMessage iAIAutoReplyMessage = item.LJIIJJI;
        if (iAIAutoReplyMessage != null && (replyContent = iAIAutoReplyMessage.getReplyContent()) != null) {
            if (c1588990rLK != null) {
                fLJIIIZ = C1589320rLr.LIZ(c1588990rLK.LIZ, c1588990rLK.LJIIIIZZ);
                viewHolder.b.setTextSize(0, fLJIIIZ);
            }
            SpannableString spannableString = new SpannableString(replyContent);
            C1585130rF6.LJFF(spannableString, (int) fLJIIIZ);
            viewHolder.b.setText(spannableString);
        }
    }
}
