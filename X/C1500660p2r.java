package X;

import android.content.Context;
import com.bytedance.livesdk.live.impl.hybrid.lite.LiveHybridContextForMira;
import com.bytedance.livesdk.live.impl.hybrid.lite.LiveHybridSchemaOpt;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0p2r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1500660p2r {
    public static boolean LIZ;
    public static final C417730GJk LIZIZ = new AbstractC1019660cX3() { // from class: X.0GJk
        @Override // X.AbstractC1019660cX3
        public final int LIZ() {
            return ((C407450FrY) LiveHybridSchemaOpt.LIZIZ.getValue()).LIZIZ();
        }

        @Override // X.AbstractC1019660cX3
        public final List<String> LIZIZ() {
            return ((C407450FrY) LiveHybridSchemaOpt.LIZIZ.getValue()).LIZ();
        }

        @Override // X.AbstractC1019660cX3
        public final void LIZJ(Context context, String str) {
            String url = str;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(url, "url");
            if (StringsKt__StringsJVMKt.startsWith$default(url, "sslocal://lynxview", false, 2, null)) {
                url = StringsKt__StringsJVMKt.replaceFirst$default(url, "sslocal://lynxview", "aweme://lynxview", false, 4, (Object) null);
            }
            SmartRouter.buildRoute(context, url).open();
        }
    };
    public static final C1500630p2o LIZJ = new C1500630p2o(new C1500640p2p() { // from class: X.0p2q
    }, new C1GRO() { // from class: X.0p3q
        public final IAccountUserService LIZ = AccountProxyService.userService();

        @Override // X.C1GRO
        public final boolean LIZJ() {
            IAccountUserService iAccountUserService = this.LIZ;
            if (iAccountUserService != null) {
                return iAccountUserService.isLogin();
            }
            return false;
        }

        @Override // X.C1GRO
        public final String LJI() {
            IAccountUserService iAccountUserService = this.LIZ;
            if (iAccountUserService != null) {
                return iAccountUserService.getCurUserId();
            }
            return null;
        }

        @Override // X.C1GRO
        public final String LIZ() {
            User curUser;
            UrlModel avatarMedium;
            List<String> urlList;
            IAccountUserService iAccountUserService = this.LIZ;
            if (iAccountUserService != null && (curUser = iAccountUserService.getCurUser()) != null && (avatarMedium = curUser.getAvatarMedium()) != null && (urlList = avatarMedium.getUrlList()) != null) {
                return (String) CollectionsKt___CollectionsKt.getOrNull(urlList, 0);
            }
            return null;
        }

        @Override // X.C1GRO
        public final Boolean LIZIZ() {
            User curUser;
            IAccountUserService iAccountUserService = this.LIZ;
            if (iAccountUserService != null && (curUser = iAccountUserService.getCurUser()) != null) {
                return Boolean.valueOf(curUser.isPhoneBinded());
            }
            return null;
        }

        @Override // X.C1GRO
        public final String LIZLLL() {
            User curUser;
            IAccountUserService iAccountUserService = this.LIZ;
            if (iAccountUserService != null && (curUser = iAccountUserService.getCurUser()) != null) {
                return curUser.getNickname();
            }
            return null;
        }

        @Override // X.C1GRO
        public final String LJ() {
            User curUser;
            IAccountUserService iAccountUserService = this.LIZ;
            if (iAccountUserService != null && (curUser = iAccountUserService.getCurUser()) != null) {
                return curUser.getSecUid();
            }
            return null;
        }

        @Override // X.C1GRO
        public final String LJFF() {
            User curUser;
            IAccountUserService iAccountUserService = this.LIZ;
            if (iAccountUserService != null && (curUser = iAccountUserService.getCurUser()) != null) {
                return curUser.getShortId();
            }
            return null;
        }
    }, new C1GRO(), new LiveHybridContextForMira());
}
