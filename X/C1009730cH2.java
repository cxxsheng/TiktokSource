package X;

import com.ss.android.ugc.aweme.bizmodule.common.innerpush.model.GrouponInnerPushStruct;
import com.ss.android.ugc.aweme.bizmodule.common.innerpush.model.GrouponInnerPushWidgetData;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerWindowConfig;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushPriority;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.api.request.KickInnerPushPolicy;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cH2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1009730cH2 extends LocalBaseInnerPushHandler {
    public C1009700cGz a;

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public final String businessType() {
        return "groupon_tab_inner_push";
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public final String imcGroup() {
        return "promote_consum";
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public final String imcType() {
        return "Product_discounts";
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public final long templateID() {
        return 24955L;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public final String templateTag() {
        return "groupon_tab_inner_push_tag";
    }

    public final void LJIIIZ() {
        C1009700cGz c1009700cGz;
        InnerPushService.createIInnerPushServicebyMonsterPlugin(false).removeInnerPushByType("groupon_tab_inner_push");
        C1009700cGz c1009700cGz2 = this.a;
        if (c1009700cGz2 != null && c1009700cGz2.isShowing() && (c1009700cGz = this.a) != null) {
            c1009700cGz.d = true;
            BaseBannerView.dismiss$default(c1009700cGz, false, false, null, 7, null);
        }
    }

    public final void LJIIIIZZ(GrouponInnerPushStruct struct, C978350bSQ c978350bSQ, C978580bSn c978580bSn) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        InnerPushService.createIInnerPushServicebyMonsterPlugin(false).removeInnerPushByType("groupon_tab_inner_push");
        C1009700cGz c1009700cGz = new C1009700cGz(this, c978580bSn);
        this.a = c1009700cGz;
        InnerPushPriority innerPushPriority = InnerPushPriority.PriorityMax;
        BannerWindowConfig bannerWindowConfig = new BannerWindowConfig(c1009700cGz, new GrouponInnerPushWidgetData(struct), "groupon_tab_inner_push");
        bannerWindowConfig.setShowDuration(5000);
        InnerPushRequest innerPushRequest = new InnerPushRequest("groupon_tab_inner_push", innerPushPriority, bannerWindowConfig, KickInnerPushPolicy.None, null, new ALambdaS854S0100000_23((InterfaceC978360bSR) c978350bSQ, 257));
        innerPushRequest.setMaxRetryCount(1);
        addInnerPushRequest(innerPushRequest);
    }
}
