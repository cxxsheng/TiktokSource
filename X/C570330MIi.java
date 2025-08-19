package X;

import android.view.View;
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
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MIi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C570330MIi<T extends SplitDataEx<? extends BaseContent>> extends BasicViewHolder<T> {
    public RemoteImageView M4;
    public DmtTextView N4;
    public DmtTextView O4;
    public DmtTextView P4;
    public View Q4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        View view = this.y;
        if (view != null) {
            o4(view);
            return;
        }
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        o4(itemView);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C570330MIi(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void i4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
        if (c0mysLIZ != null) {
            ContentViewContainer contentViewContainer = this.x;
            if (contentViewContainer != null) {
                contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
            }
            DmtTextView dmtTextView = this.N4;
            if (dmtTextView != null) {
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), c0mysLIZ.LJIIJJI));
            }
            DmtTextView dmtTextView2 = this.O4;
            if (dmtTextView2 != null) {
                dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), c0mysLIZ.LJIIL));
            }
            DmtTextView dmtTextView3 = this.P4;
            if (dmtTextView3 != null) {
                dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView3.getContext(), c0mysLIZ.LJIILIIL));
            }
            View view = this.Q4;
            if (view != null) {
                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), c0mysLIZ.LJIILJJIL));
            }
        }
    }

    public final void o4(View view) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.content_layout);
        this.M4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon_iv);
        this.N4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vz6);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zub);
        this.O4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fw7);
        this.P4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vj3);
        this.Q4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c5w);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lco);
    }
}
