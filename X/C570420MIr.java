package X;

import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.im.widget.GradientLinearLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MIr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C570420MIr<T extends SplitDataEx<? extends BaseContent>> extends BasicViewHolder<T> {
    public RemoteImageView M4;
    public DmtTextView N4;
    public LinearLayout O4;
    public DmtTextView P4;
    public DmtTextView Q4;
    public GradientLinearLayout R4;
    public RemoteImageView S4;
    public View T4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public void s3() {
        super.s3();
        View itemView = this.y;
        if (itemView == null) {
            itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        }
        this.R4 = (GradientLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.content_layout);
        this.M4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.icon_iv);
        this.N4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vz6);
        this.O4 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zub);
        this.P4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fw7);
        this.Q4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vj3);
        this.T4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c5w);
        this.S4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lco);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C570420MIr(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public void i4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(msg.isSelf());
        if (c0mysLIZ != null) {
            ContentViewContainer contentViewContainer = this.x;
            if (contentViewContainer != null) {
                contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
            }
            DmtTextView dmtTextView = this.N4;
            if (dmtTextView != null) {
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), c0mysLIZ.LJIIJJI));
            }
            DmtTextView dmtTextView2 = this.P4;
            if (dmtTextView2 != null) {
                dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), c0mysLIZ.LJIIL));
            }
            DmtTextView dmtTextView3 = this.Q4;
            if (dmtTextView3 != null) {
                dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView3.getContext(), c0mysLIZ.LJIILIIL));
            }
            View view = this.T4;
            if (view != null) {
                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), c0mysLIZ.LJIILJJIL));
            }
        }
    }
}
