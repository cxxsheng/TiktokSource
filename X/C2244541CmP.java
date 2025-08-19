package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.MiniGameAppInfoUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.ClientKey;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgAppIdToken;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgException;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service.UserService_extension;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CmP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2244541CmP {
    public static User LIZ() {
        try {
            OfgAppIdToken ofgAppIdToken = new OfgAppIdToken(ClientKey.MicroGame, MiniGameAppInfoUtil.getInstance().getAppId());
            IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
            Intrinsics.checkNotNullExpressionValue(iAccountUserServiceUserService, "userService(...)");
            return UserService_extension.getCurUser(iAccountUserServiceUserService, ofgAppIdToken);
        } catch (OfgException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.ut.use11", "gcur1us", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getCurUser error: appId=");
            sb.append(MiniGameAppInfoUtil.getInstance().getAppId());
            BdpLogger.e("UserServiceHelper", StringBuilderCache.release(sb));
            return null;
        }
    }

    public static boolean LIZIZ() {
        try {
            OfgAppIdToken ofgAppIdToken = new OfgAppIdToken(ClientKey.MicroGame, MiniGameAppInfoUtil.getInstance().getAppId());
            IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
            Intrinsics.checkNotNullExpressionValue(iAccountUserServiceUserService, "userService(...)");
            return UserService_extension.isLogin(iAccountUserServiceUserService, ofgAppIdToken);
        } catch (OfgException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.ut.use11", "islog", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isLogin error: appId=");
            sb.append(MiniGameAppInfoUtil.getInstance().getAppId());
            BdpLogger.e("UserServiceHelper", StringBuilderCache.release(sb));
            return false;
        }
    }
}
