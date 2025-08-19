package X;

import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.model.FansGroupMileStoneContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.exview.ExViewStub;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uPA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1706690uPA extends ExViewStub {
    public DmtTextView a;
    public RemoteImageView b;

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return R.layout.__res_0x7f0d1aa6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1706690uPA(ViewStub viewStub) {
        super(viewStub);
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.a = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.k3z);
        this.b = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.k3x);
    }

    public final void LIZJ(FansGroupMileStoneContent content, Message msg) {
        DmtTextView dmtTextView;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(msg, "msg");
        C555440Ljf c555440Ljf = new C555440Ljf(this.b);
        c555440Ljf.LIZ.setUrlModel(content.getMileStoneInfoIcon());
        c555440Ljf.LIZ("cause_FansGroupMileStoneIdentityViewStub");
        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        DmtTextView dmtTextView2 = this.a;
        if (dmtTextView2 != null) {
            dmtTextView2.setText(content.getMileStoneInfoText());
        }
        if (content.getMileStoneType() == 4) {
            DmtTextView dmtTextView3 = this.a;
            if (dmtTextView3 != null) {
                dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE8D01"));
                return;
            }
            return;
        }
        if (content.getMileStoneType() != 5 || (dmtTextView = this.a) == null) {
            return;
        }
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF4272"));
    }
}
