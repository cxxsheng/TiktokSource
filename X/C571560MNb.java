package X;

import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.util.LruCache;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.fund.transfer.card.GroupSplitBillViewHolder;
import com.ss.android.ugc.aweme.im.abtest.IMChatThemeEntranceSettings;
import com.ss.android.ugc.aweme.im.abtest.IMMsgBubbleMobTrack;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextViewKt;
import com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommentShareContent;
import com.ss.android.ugc.aweme.im.sdk.utils.ImResUtilKt;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0MNb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C571560MNb extends BasicViewHolder<C571550MNa> {
    public SmartImageView M4;
    public TextView N4;
    public TextView O4;
    public LinearLayout P4;
    public TextView Q4;
    public View R4;
    public View S4;
    public LinearLayout T4;
    public FrameLayout U4;
    public LinearLayout V4;
    public IMMsgTextView W4;
    public View X4;
    public View Y4;
    public final AbstractC1714740uc9 Z4;
    public final AdapterController<Message> a5;
    public final C1722340uoP b5;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean H3() {
        if (IMMsgBubbleMobTrack.LIZ()) {
            return true;
        }
        return this instanceof GroupSplitBillViewHolder;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final C571770MNw O3() {
        return new C571770MNw(R.id.eds, this.u2, false, 4);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean P2() {
        return C0MNZ.LIZ(Z2());
    }

    public final boolean o4() {
        if (CommonExtKt.LJIL(Z2()) && C0MNZ.LIZ(Z2())) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        super.s3();
        View itemView = this.y;
        if (itemView == null) {
            itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        }
        this.N4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.eep);
        this.O4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.eer);
        this.P4 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.eeq);
        this.Q4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l6d);
        this.U4 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.j_t);
        this.W4 = (IMMsgTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.edr);
        this.T4 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.eds);
        this.V4 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qnc);
        this.R4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qn__res_0x7f0a6e96);
        this.S4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qn__res_0x7f0a6e97);
        this.M4 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.b3);
        View view = this.y;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ee0);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.X4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.Y4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nbj);
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 130));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean R2(boolean z) {
        String conversationId;
        if (!z) {
            SessionInfo sessionInfo = this.n4;
            if (sessionInfo != null) {
                conversationId = sessionInfo.getConversationId();
            } else {
                conversationId = null;
            }
            if (!C558280LoF.LJFF(conversationId)) {
                return false;
            }
            return true;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C571560MNb(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        RecyclerView recyclerView = (RecyclerView) InjectionViewModelKt.LIZJ(this, "recycler_view");
        this.Z4 = (AbstractC1714740uc9) InjectionViewModelKt.LIZJ(this, "message_model");
        this.a5 = (AdapterController) InjectionViewModelKt.LIZJ(this, "DelegateAdapter");
        this.b5 = new C1722340uoP(recyclerView, itemView, itemView);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void k4(int i) {
        super.k4(i);
        View view = this.X4;
        if (view != null) {
            C1707880uR5.LIZLLL(view);
        }
        IMMsgTextView iMMsgTextView = this.W4;
        if (iMMsgTextView != null) {
            iMMsgTextView.LIZLLL(i, Z2(), "");
        }
        TextView textView = this.N4;
        if (textView != null) {
            textView.setTextColor(i);
        }
        TextView textView2 = this.O4;
        if (textView2 != null) {
            textView2.setTextColor(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void n4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (R2(isWallpaperFinalSet())) {
            View view = this.v;
            if (view != null) {
                C1707880uR5.LIZLLL(view);
            }
            View view2 = this.X4;
            if (view2 != null) {
                C1707880uR5.LJFF(view2);
                return;
            }
            return;
        }
        View view3 = this.X4;
        if (view3 != null) {
            C1707880uR5.LIZLLL(view3);
        }
        super.n4(msg);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void U3(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setPadding(0, 0, 0, 0);
        LinearLayout linearLayout = this.T4;
        if (linearLayout != null) {
            float f = 12;
            float f2 = 8;
            linearLayout.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        p4(true);
        i4(Z2());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void i4(Message msg) {
        int i;
        Intrinsics.checkNotNullParameter(msg, "msg");
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZ.setBackgroundColor(0);
        }
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(msg.isSelf());
        if (!IMChatThemeEntranceSettings.LIZ()) {
            if (msg.isSelf()) {
                LinearLayout linearLayout = this.T4;
                if (linearLayout != null) {
                    linearLayout.setBackground(this.b5);
                }
            } else {
                LinearLayout linearLayout2 = this.T4;
                if (linearLayout2 != null) {
                    linearLayout2.setBackgroundResource(c0mysLIZ.LIZ);
                }
            }
        }
        if (msg.isSelf()) {
            i = R.color.__res_0x7f060095;
        } else {
            i = R.color.TextPrimary;
        }
        TextView textView = this.N4;
        if (textView != null) {
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setTextColor(ImResUtilKt.getColor(context, i));
        }
        TextView textView2 = this.O4;
        if (textView2 != null) {
            Context context2 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            textView2.setTextColor(ImResUtilKt.getColor(context2, i));
        }
    }

    public final void p4(boolean z) {
        int i;
        if (o4()) {
            if (Z2().isSelf()) {
                i = R.color.__res_0x7f060096;
            } else {
                i = R.color.TextSecondary;
            }
        } else if (Z2().isSelf()) {
            i = R.color.__res_0x7f060097;
        } else {
            i = R.color.__res_0x7f060198;
        }
        LruCache<Long, C1748140vU1> lruCache = ChatBubbleHelper.LIZ;
        Integer numLJI = ChatBubbleHelper.LJI(Z2());
        if (numLJI != null && !z) {
            IMMsgTextView iMMsgTextView = this.W4;
            if (iMMsgTextView != null) {
                iMMsgTextView.setTextColor(numLJI.intValue());
                return;
            }
            return;
        }
        IMMsgTextView iMMsgTextView2 = this.W4;
        if (iMMsgTextView2 == null) {
            return;
        }
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        iMMsgTextView2.setTextColor(ImResUtilKt.getColor(context, i));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MNd
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIJJI() {
                return C0MNZ.LIZ(this.LIZIZ);
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return C0MNZ.LIZ(this.LIZIZ);
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                return C0MNZ.LIZ(this.LIZIZ);
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJFF() {
                if (super.LJFF() && C0MNZ.LIZ(this.LIZIZ)) {
                    return true;
                }
                return false;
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
        return new DefaultLongClickHandler(message, baseContent, this, context) { // from class: X.0MNc
            public final /* synthetic */ BaseContent LJIIIZ;
            public final /* synthetic */ C571560MNb LJIIJ;

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJFF(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                super.LJFF(v);
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIIJ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                super.LJIIJ(v);
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIILIIL(View v, C0MZQ c0mzq) {
                CommentShareContent commentShareContent;
                Intrinsics.checkNotNullParameter(v, "v");
                BaseContent baseContent2 = this.LJIIIZ;
                String commentText = null;
                if ((baseContent2 instanceof CommentShareContent) && (commentShareContent = (CommentShareContent) baseContent2) != null) {
                    commentText = commentShareContent.getCommentText(true);
                }
                if (IMExtensionsKt.isNonNullOrEmpty(commentText)) {
                    Intrinsics.checkNotNull(commentText);
                    C205157159k.LIZ(commentText);
                }
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIIZILJ(View v, C0MZQ c0mzq) {
                CommentShareContent commentShareContent;
                Intrinsics.checkNotNullParameter(v, "v");
                IMMsgTextView iMMsgTextView = this.LJIIJ.W4;
                if (iMMsgTextView != null) {
                    BaseContent baseContent2 = this.LJIIIZ;
                    String commentText = null;
                    if ((baseContent2 instanceof CommentShareContent) && (commentShareContent = (CommentShareContent) baseContent2) != null) {
                        commentText = commentShareContent.getCommentText(true);
                    }
                    IMMsgTextViewKt.LIZJ(iMMsgTextView, commentText, "bpea-im_comment_share_message_long_click_copy");
                }
            }

            {
                this.LJIIIZ = baseContent;
                this.LJIIJ = this;
                Intrinsics.checkNotNull(context);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:192:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0315  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx r23, int r24, java.util.List r25) {
        /*
            Method dump skipped, instructions count: 1028
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C571560MNb.r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, int, java.util.List):void");
    }
}
