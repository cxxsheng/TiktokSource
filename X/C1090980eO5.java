package X;

import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;

/* renamed from: X.0eO5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1090980eO5 {
    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LIZ(Aweme aweme) {
        User curUser;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = null;
        }
        Boolean bool = (Boolean) callScope.getCallResult().value;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (!AccountProxyService.userService().isLogin() || PhotosService.LIZIZ.LJJJ().isSlides(aweme)) {
            return false;
        }
        List<? extends InterfaceC1082590eAY> list = C1091880ePX.g;
        if (!C1086240eGR.LIZLLL(aweme)) {
            return false;
        }
        User curUser2 = AccountProxyService.userService().getCurUser();
        if (((curUser2 == null || !curUser2.shouldShowDouShopIcon()) && ((curUser = AccountProxyService.userService().getCurUser()) == null || !curUser.isWithCommerceEntry())) || ComplianceServiceProvider.teenModeService().isContentFilterOn()) {
            return false;
        }
        return true;
    }
}
