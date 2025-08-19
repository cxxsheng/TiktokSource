package X;

import android.app.Activity;
import com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.commercialize.ab.AdRouteOutCertExp;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.RouterType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qj4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1565270qj4 extends BaseProfilePageDelegate {
    public final Aweme LIZJ;

    @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
    public final void LJIILIIL() {
        if (AdRouteOutCertExp.LIZ()) {
            RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertId("41027586", new HashMap(), (Activity) null, (Map<String, ? extends Object>) null);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
    public final void LJFF() {
        int i;
        C19818112Zc c19818112ZcOnAdEventWithRefer = AdLogService.LJI().onAdEventWithRefer("landing_ad", "othershow_fail", AwemeRawAdExtensions.LIZIZ(this.LIZJ), "landing_page");
        C1569690qqC c1569690qqC = this.LIZ.LJIIIIZZ;
        if (c1569690qqC != null) {
            i = c1569690qqC.LIZIZ;
        } else {
            i = 0;
        }
        c19818112ZcOnAdEventWithRefer.LIZJ(Integer.valueOf(i), "is_common_entrance");
        c19818112ZcOnAdEventWithRefer.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
    public final void LJII() {
        int i;
        C19818112Zc c19818112ZcOnAdEventWithRefer = AdLogService.LJI().onAdEventWithRefer("landing_ad", "othershow", AwemeRawAdExtensions.LIZIZ(this.LIZJ), "landing_page");
        C1569690qqC c1569690qqC = this.LIZ.LJIIIIZZ;
        if (c1569690qqC != null) {
            i = c1569690qqC.LIZIZ;
        } else {
            i = 0;
        }
        c19818112ZcOnAdEventWithRefer.LIZJ(Integer.valueOf(i), "is_common_entrance");
        c19818112ZcOnAdEventWithRefer.LJIIIZ();
        C1565020qif.LIZIZ(this.LIZ.LIZIZ.getString("aweme_creative_id"), RouterType.LAND_PAGE, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1565270qj4(C1569680qqB delegateModel) {
        super(delegateModel);
        Intrinsics.checkNotNullParameter(delegateModel, "delegateModel");
        this.LIZJ = AwemeService.LJIJI().LJIIJJI(String.valueOf(delegateModel.LIZIZ.getLong("ad_id")));
    }
}
