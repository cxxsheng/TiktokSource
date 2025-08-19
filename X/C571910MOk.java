package X;

import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SelfStoryReplyContent;
import com.ss.android.ugc.aweme.im.sdk.utils.Options;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MOk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C571910MOk extends BasicViewHolder<C576880Md9> {
    public final DmtTextView M4;
    public final RemoteImageView N4;
    public final DmtTextView O4;
    public final ImageView P4;
    public final LinearLayout Q4;
    public final AbstractC1714740uc9 R4;
    public final AdapterController<Message> S4;
    public final DmtTextView T4;
    public final View U4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        this.V1.LJIIL(this.x);
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 163));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C571910MOk(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.M4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.y_o_res_0x7f0aa491);
        this.N4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nl7);
        this.O4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3bb_res_0x7f0abe8f);
        this.P4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nl__res_0x7f0a5b6a);
        this.Q4 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nmc);
        this.R4 = (AbstractC1714740uc9) InjectionViewModelKt.LIZJ(this, "message_model");
        this.S4 = (AdapterController) InjectionViewModelKt.LIZJ(this, "DelegateAdapter");
        InjectionViewModelKt.LIZJ(this, "recycler_view");
        this.T4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3bd_res_0x7f0abe91);
        this.U4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3_q_res_0x7f0ac44e);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MOm
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIJJI() {
                return true;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, message, baseContent, z);
                Intrinsics.checkNotNull(context);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.InterfaceC579400MhD
    public final InterfaceC1709710uU2 provideHandler(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        return new DefaultLongClickHandler(context, message, baseContent) { // from class: X.0MOl
            public final /* synthetic */ BaseContent LJIIIZ;

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIIZILJ(View v, C0MZQ c0mzq) {
                SelfStoryReplyContent selfStoryReplyContent;
                Intrinsics.checkNotNullParameter(v, "v");
                Context context2 = v.getContext();
                BaseContent baseContent2 = this.LJIIIZ;
                String storyReplyText = null;
                if ((baseContent2 instanceof SelfStoryReplyContent) && (selfStoryReplyContent = (SelfStoryReplyContent) baseContent2) != null) {
                    storyReplyText = selfStoryReplyContent.getStoryReplyText();
                }
                Options.copyToClipboard(context2, storyReplyText, "bpea-im_self_reply_message_long_click_copy");
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIILIIL(View v, C0MZQ c0mzq) {
                SelfStoryReplyContent selfStoryReplyContent;
                Intrinsics.checkNotNullParameter(v, "v");
                BaseContent baseContent2 = this.LJIIIZ;
                String storyReplyText = null;
                if ((baseContent2 instanceof SelfStoryReplyContent) && (selfStoryReplyContent = (SelfStoryReplyContent) baseContent2) != null) {
                    storyReplyText = selfStoryReplyContent.getStoryReplyText();
                }
                if (C1748690vUu.LIZ(storyReplyText)) {
                    Intrinsics.checkNotNull(storyReplyText);
                    C205157159k.LIZ(storyReplyText);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, message, baseContent);
                this.LJIIIZ = baseContent;
                Intrinsics.checkNotNull(context);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC577610MeK
    public final void j2(InterfaceC1702790uIs interfaceC1702790uIs, int i, List payloads) {
        C0MXR item = (C0MXR) interfaceC1702790uIs;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.j2(item, i, payloads);
        this.M4.setText(R.string.__res_0x7f114b4a);
        SelfStoryReplyContent selfStoryReplyContent = (SelfStoryReplyContent) item.LIZIZ;
        if (selfStoryReplyContent != null) {
            if (TextUtils.isEmpty(selfStoryReplyContent.getStoryReplyText())) {
                DmtTextView dmtTextView = this.T4;
                if (dmtTextView != null) {
                    dmtTextView.setVisibility(8);
                }
            } else {
                DmtTextView dmtTextView2 = this.T4;
                if (dmtTextView2 != null) {
                    dmtTextView2.setText(selfStoryReplyContent.getStoryReplyText());
                }
                DmtTextView dmtTextView3 = this.T4;
                if (dmtTextView3 != null) {
                    dmtTextView3.setVisibility(4);
                }
            }
        }
        C1702090uHk.LIZLLL(l3(), Z2());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0108  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx r14, int r15, java.util.List r16) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C571910MOk.r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, int, java.util.List):void");
    }
}
