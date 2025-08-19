package X;

import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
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
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryReplyContent;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.aweme.im.sdk.utils.Options;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MOn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C571940MOn extends BasicViewHolder<C573150MTe> {
    public final RemoteImageView M4;
    public final DmtTextView N4;
    public LinearLayout O4;
    public ImageView P4;
    public final AbstractC1714740uc9 Q4;
    public final AdapterController<Message> R4;
    public final RecyclerView S4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public void s3() {
        super.s3();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.nmc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.O4 = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.nl__res_0x7f0a5b6a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.P4 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.V1.LJIIL(this.x);
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 162));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public void i4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.rl5);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3bb_res_0x7f0abe8f);
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(c0mysLIZ.LIZ);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), c0mysLIZ.LIZLLL));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C571940MOn(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nl7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.M4 = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3bb_res_0x7f0abe8f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.N4 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.Q4 = (AbstractC1714740uc9) InjectionViewModelKt.LIZJ(this, "message_model");
        this.R4 = (AdapterController) InjectionViewModelKt.LIZJ(this, "DelegateAdapter");
        this.S4 = (RecyclerView) InjectionViewModelKt.LIZJ(this, "recycler_view");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MOq
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIJJI() {
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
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
        return new DefaultLongClickHandler(context, message, baseContent) { // from class: X.0MOp
            public final /* synthetic */ BaseContent LJIIIZ;

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIIZILJ(View v, C0MZQ c0mzq) {
                StoryReplyContent storyReplyContent;
                Intrinsics.checkNotNullParameter(v, "v");
                Context context2 = v.getContext();
                BaseContent baseContent2 = this.LJIIIZ;
                String storyReplyText = null;
                if ((baseContent2 instanceof StoryReplyContent) && (storyReplyContent = (StoryReplyContent) baseContent2) != null) {
                    storyReplyText = storyReplyContent.getStoryReplyText();
                }
                Options.copyToClipboard(context2, storyReplyText, "bpea-im_friend_story_reply_message_long_click_copy");
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIILIIL(View v, C0MZQ c0mzq) {
                StoryReplyContent storyReplyContent;
                Intrinsics.checkNotNullParameter(v, "v");
                BaseContent baseContent2 = this.LJIIIZ;
                String storyReplyText = null;
                if ((baseContent2 instanceof StoryReplyContent) && (storyReplyContent = (StoryReplyContent) baseContent2) != null) {
                    storyReplyText = storyReplyContent.getStoryReplyText();
                }
                if (IMExtensionsKt.isNonNullOrEmpty(storyReplyText)) {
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
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    /* renamed from: o4, reason: merged with bridge method [inline-methods] */
    public void r2(C573150MTe item, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        Message message = item.LIZ;
        StoryReplyContent storyReplyContent = (StoryReplyContent) item.LIZIZ;
        if (storyReplyContent != null) {
            storyReplyContent.setStoryState(false);
            this.M4.setImageURI("");
            ImageView imageView = this.P4;
            LinearLayout linearLayout = null;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mStoryPlayableImage");
                imageView = null;
            }
            imageView.setVisibility(8);
            LinearLayout linearLayout2 = this.O4;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mStoryUnplayableLayout");
            } else {
                linearLayout = linearLayout2;
            }
            linearLayout.setVisibility(0);
            if (TextUtils.isEmpty(storyReplyContent.getStoryReplyText())) {
                this.N4.setVisibility(8);
                return;
            }
            this.N4.setVisibility(0);
            if (C1754270vdu.LIZ().getProxy().getIMSetting().LIZ == 1) {
                String storyReplyText = storyReplyContent.getStoryReplyText();
                Intrinsics.checkNotNull(storyReplyText);
                if (storyReplyText.length() <= Constants.LIZJ) {
                    Map mapLIZJ = C576790Md0.LIZJ(Z2());
                    DmtTextView dmtTextView = this.N4;
                    dmtTextView.setText(C20848916bU.LJIIIZ(dmtTextView.getContext(), storyReplyContent.getStoryReplyText(), this.Z, C1736770vBg.LJIIIZ(message, storyReplyContent), message.getMsgId(), message, false, mapLIZJ));
                    return;
                }
            }
            this.N4.setText(storyReplyContent.getStoryReplyText());
        }
    }
}
