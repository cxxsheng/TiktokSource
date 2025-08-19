package X;

import Y.ACListenerS21S0400000_34;
import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.model.FansGroupMileStoneContent;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.exview.ExViewStub;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uPC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1706710uPC extends ExViewStub {
    public LinearLayout a;
    public LinearLayout b;
    public DmtTextView c;
    public DmtTextView d;

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return R.layout.__res_0x7f0d1aa3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1706710uPC(ViewStub viewStub) {
        super(viewStub);
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.a = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.pu__res_0x7f0a6969);
        this.c = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id._3lk_res_0x7f0ac02f);
        this.b = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.pva);
        this.d = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id._3ll_res_0x7f0ac030);
    }

    public final void LIZJ(FansGroupMileStoneContent content, Message msg, IMMember iMMember) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ACListenerS21S0400000_34 aCListenerS21S0400000_34 = new ACListenerS21S0400000_34(this, content, msg, iMMember, 5);
        LinearLayout linearLayout = this.a;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, aCListenerS21S0400000_34);
        }
        LinearLayout linearLayout2 = this.b;
        if (linearLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, aCListenerS21S0400000_34);
        }
        List<String> wishTextList = content.getWishTextList();
        if (wishTextList != null) {
            int i = 0;
            for (Object obj : wishTextList) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String str = (String) obj;
                if (i != 0) {
                    if (i == 1) {
                        DmtTextView dmtTextView = this.d;
                        if (dmtTextView != null) {
                            dmtTextView.setText(str);
                        }
                        LinearLayout linearLayout3 = this.b;
                        if (linearLayout3 != null) {
                            linearLayout3.setTag(67108864, str);
                        }
                    }
                } else {
                    DmtTextView dmtTextView2 = this.c;
                    if (dmtTextView2 != null) {
                        dmtTextView2.setText(str);
                    }
                    LinearLayout linearLayout4 = this.a;
                    if (linearLayout4 != null) {
                        linearLayout4.setTag(67108864, str);
                    }
                }
                i = i2;
            }
        }
    }
}
