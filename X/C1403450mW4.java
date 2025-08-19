package X;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.alligator.tools.now.camera.api.INewMomentMobModel;
import com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService;
import com.bytedance.alligator.tools.now.camera.api.INowMomentScrollViewModel;
import com.ss.android.ugc.aweme.closefriends.runtime.publish.MomentPublishManager;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraActivityViewModel;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraPublishViewModel;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraStageViewModel;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishManager;
import com.ss.android.ugc.aweme.services.social.closefriends.ITopNavigationBarViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mW4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1403450mW4 {
    public final InterfaceC1403360mVv LIZ;

    public final INewMomentMobModel LIZ() {
        INowCameraComponentService nowComponentService;
        ICloseFriendsExternalService iCloseFriendsExternalServiceLIZJ = LIZJ();
        if (iCloseFriendsExternalServiceLIZJ != null && (nowComponentService = iCloseFriendsExternalServiceLIZJ.getNowComponentService()) != null) {
            return nowComponentService.newMomentMobModel();
        }
        return null;
    }

    public final C1403030mVO LIZIZ() {
        ViewModelProvider viewModelProviderLJJJJLL = this.LIZ.LJJJJLL();
        if (viewModelProviderLJJJJLL != null) {
            return (C1403030mVO) viewModelProviderLJJJJLL.get(C1403030mVO.class);
        }
        return null;
    }

    public final ICloseFriendsExternalService LIZJ() {
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
        if (iExternalService != null) {
            return iExternalService.closeFriendsExternalService();
        }
        return null;
    }

    public final IMomentCameraActivityViewModel LIZLLL() {
        ICloseFriendsExternalService iCloseFriendsExternalServiceLIZJ;
        INowCameraComponentService nowComponentService;
        AppCompatActivity appCompatActivityActivity = this.LIZ.activity();
        if (appCompatActivityActivity != null && (iCloseFriendsExternalServiceLIZJ = LIZJ()) != null && (nowComponentService = iCloseFriendsExternalServiceLIZJ.getNowComponentService()) != null) {
            return nowComponentService.LJIIJ(appCompatActivityActivity);
        }
        return null;
    }

    public final IMomentCameraStageViewModel LJ() {
        ICloseFriendsExternalService iCloseFriendsExternalServiceLIZJ;
        INowCameraComponentService nowComponentService;
        AppCompatActivity appCompatActivityActivity = this.LIZ.activity();
        if (appCompatActivityActivity != null && (iCloseFriendsExternalServiceLIZJ = LIZJ()) != null && (nowComponentService = iCloseFriendsExternalServiceLIZJ.getNowComponentService()) != null) {
            return nowComponentService.LJIIIIZZ(appCompatActivityActivity);
        }
        return null;
    }

    public final INowMomentScrollViewModel LJFF() {
        ICloseFriendsExternalService iCloseFriendsExternalServiceLIZJ;
        INowCameraComponentService nowComponentService;
        AppCompatActivity appCompatActivityActivity = this.LIZ.activity();
        if (appCompatActivityActivity != null && (iCloseFriendsExternalServiceLIZJ = LIZJ()) != null && (nowComponentService = iCloseFriendsExternalServiceLIZJ.getNowComponentService()) != null) {
            return nowComponentService.LJII(appCompatActivityActivity);
        }
        return null;
    }

    public final IMomentPublishManager LJI() {
        INowCameraComponentService nowComponentService;
        ICloseFriendsExternalService iCloseFriendsExternalServiceLIZJ = LIZJ();
        if (iCloseFriendsExternalServiceLIZJ != null && (nowComponentService = iCloseFriendsExternalServiceLIZJ.getNowComponentService()) != null) {
            nowComponentService.LIZ();
            return MomentPublishManager.LIZ;
        }
        return null;
    }

    public final IMomentCameraPublishViewModel LJII() {
        ICloseFriendsExternalService iCloseFriendsExternalServiceLIZJ;
        INowCameraComponentService nowComponentService;
        AppCompatActivity appCompatActivityActivity = this.LIZ.activity();
        if (appCompatActivityActivity != null && (iCloseFriendsExternalServiceLIZJ = LIZJ()) != null && (nowComponentService = iCloseFriendsExternalServiceLIZJ.getNowComponentService()) != null) {
            return nowComponentService.LJI(appCompatActivityActivity);
        }
        return null;
    }

    public C1403450mW4(C1302710jta pageScope) {
        Intrinsics.checkNotNullParameter(pageScope, "pageScope");
        this.LIZ = pageScope;
    }

    public final ITopNavigationBarViewModel LJIIIIZZ(AppCompatActivity activity) {
        INowCameraComponentService nowComponentService;
        Intrinsics.checkNotNullParameter(activity, "activity");
        ICloseFriendsExternalService iCloseFriendsExternalServiceLIZJ = LIZJ();
        if (iCloseFriendsExternalServiceLIZJ != null && (nowComponentService = iCloseFriendsExternalServiceLIZJ.getNowComponentService()) != null) {
            return nowComponentService.LJIILIIL(activity);
        }
        return null;
    }
}
