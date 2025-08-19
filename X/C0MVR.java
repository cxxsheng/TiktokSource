package X;

import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.LiveChannelShareContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MVR, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MVR extends BasicViewHolder<C573300MTt> {
    public final DmtTextView M4;
    public final DmtTextView N4;
    public final SmartImageView O4;
    public LiveChannelShareContent P4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean v3() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void i4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZIZ(MessageCellStyleHelper.LIZ(msg.isSelf()).LJIIJ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MVR(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.M4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1_e_res_0x7f0ab7ca);
        this.N4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1_d_res_0x7f0ab7c9);
        this.O4 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.na9);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MVS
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) {
        int roomStatus;
        String coverUrl;
        String subTitle;
        String title;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        LiveChannelShareContent liveChannelShareContent = (LiveChannelShareContent) item.LIZIZ;
        this.P4 = liveChannelShareContent;
        DmtTextView dmtTextView = this.M4;
        String subTitle2 = null;
        if (dmtTextView != null) {
            if (liveChannelShareContent != null) {
                title = liveChannelShareContent.getTitle();
            } else {
                title = null;
            }
            dmtTextView.setText(title);
        }
        DmtTextView dmtTextView2 = this.N4;
        if (dmtTextView2 != null) {
            LiveChannelShareContent liveChannelShareContent2 = this.P4;
            if (liveChannelShareContent2 != null) {
                subTitle = liveChannelShareContent2.getSubTitle();
            } else {
                subTitle = null;
            }
            dmtTextView2.setText(subTitle);
        }
        LiveChannelShareContent liveChannelShareContent3 = this.P4;
        if (liveChannelShareContent3 != null && (coverUrl = liveChannelShareContent3.getCoverUrl()) != null) {
            C555440Ljf c555440Ljf = new C555440Ljf(this.O4);
            c555440Ljf.LIZ.LIZLLL = coverUrl;
            c555440Ljf.LIZ("cause_LiveChatChannelShareViewHolder");
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        }
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 144));
        }
        LiveChannelShareContent liveChannelShareContent4 = this.P4;
        if (liveChannelShareContent4 != null) {
            roomStatus = liveChannelShareContent4.getRoomStatus();
        } else {
            roomStatus = 0;
        }
        if (roomStatus != 0) {
            if (roomStatus != 1) {
                C555440Ljf c555440Ljf2 = new C555440Ljf(this.O4);
                c555440Ljf2.LIZ.LJ = R.drawable.im_share_web_link;
                c555440Ljf2.LIZ("cause_LiveChatChannelShareViewHolder2");
                ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
                this.N4.setVisibility(8);
                this.M4.setText(R.string.__res_0x7f1143d4);
                this.M4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getResources(), R.color.__res_0x7f060198));
                return;
            }
            this.N4.setVisibility(0);
            this.M4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getResources(), R.color.__res_0x7f060198));
            this.N4.setText(R.string.__res_0x7f114d89);
            this.N4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getResources(), R.color.__res_0x7f060187));
            return;
        }
        this.N4.setVisibility(0);
        this.M4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getResources(), R.color.TextPrimary));
        DmtTextView dmtTextView3 = this.N4;
        LiveChannelShareContent liveChannelShareContent5 = this.P4;
        if (liveChannelShareContent5 != null) {
            subTitle2 = liveChannelShareContent5.getSubTitle();
        }
        dmtTextView3.setText(subTitle2);
        this.N4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getResources(), R.color.__res_0x7f060198));
    }
}
