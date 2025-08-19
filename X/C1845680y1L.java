package X;

import android.os.Bundle;
import com.aweme.im.platform.host.business.openplatform.wrapper.ThirdShareParamsStub;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.service.model.ShareFromThirdPartModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0y1L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1845680y1L {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final ShareFromThirdPartModel LIZ(SharePackage sharePackage, boolean z) {
        String string;
        int iIntValue;
        Bundle extras;
        String strLIZ = null;
        if (sharePackage != null) {
            string = sharePackage.getExtras().getString("invite_share_pass_through");
        } else {
            string = null;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        ThirdShareParamsStub thirdShareParamsStubLIZ = platformAbility.getOpenPlatform().LIZ(string);
        if (thirdShareParamsStubLIZ == null) {
            InterfaceC1845690y1M openPlatform = platformAbility.getOpenPlatform();
            if (sharePackage != null) {
                extras = sharePackage.getExtras();
            } else {
                extras = null;
            }
            thirdShareParamsStubLIZ = openPlatform.LJIIIIZZ(extras);
            if (thirdShareParamsStubLIZ == null) {
                return null;
            }
        }
        ShareFromThirdPartModel shareFromThirdPartModel = new ShareFromThirdPartModel();
        String appName = thirdShareParamsStubLIZ.getAppName();
        String str = "";
        if (appName == null) {
            appName = "";
        }
        shareFromThirdPartModel.setAppName(appName);
        String packageName = thirdShareParamsStubLIZ.getPackageName();
        if (packageName == null) {
            packageName = "";
        }
        shareFromThirdPartModel.setThirdPackage(packageName);
        shareFromThirdPartModel.setThirdShareType(thirdShareParamsStubLIZ.getShareType());
        String linkId = thirdShareParamsStubLIZ.getLinkId();
        if (linkId == null) {
            linkId = "";
        }
        shareFromThirdPartModel.setThirdLinkId(linkId);
        String clientKey = thirdShareParamsStubLIZ.getClientKey();
        if (clientKey == null) {
            clientKey = "";
        }
        shareFromThirdPartModel.setThirdClientKey(clientKey);
        Integer inviteAppId = thirdShareParamsStubLIZ.getInviteAppId();
        if (inviteAppId != null) {
            iIntValue = inviteAppId.intValue();
        } else {
            iIntValue = 0;
        }
        shareFromThirdPartModel.setThirdInviteAppId(iIntValue);
        if (z && sharePackage != null) {
            strLIZ = C1846670y2w.LIZ(sharePackage);
        }
        shareFromThirdPartModel.setThirdDialogExtra(strLIZ);
        String appIcon = thirdShareParamsStubLIZ.getAppIcon();
        if (appIcon == null) {
            appIcon = "";
        }
        shareFromThirdPartModel.setAppIcon(appIcon);
        String sdkVersion = thirdShareParamsStubLIZ.getSdkVersion();
        if (sdkVersion == null) {
            sdkVersion = "";
        }
        shareFromThirdPartModel.setSdkVersion(sdkVersion);
        String coldStart = thirdShareParamsStubLIZ.getColdStart();
        if (coldStart != null) {
            str = coldStart;
        }
        shareFromThirdPartModel.setColdStart(str);
        long sdkLaunchTime = thirdShareParamsStubLIZ.getSdkLaunchTime();
        if (sdkLaunchTime == null) {
            sdkLaunchTime = 0L;
        }
        shareFromThirdPartModel.setSdkLaunchTime(sdkLaunchTime);
        long shareLaunchTime = thirdShareParamsStubLIZ.getShareLaunchTime();
        if (shareLaunchTime == null) {
            shareLaunchTime = 0L;
        }
        shareFromThirdPartModel.setShareLaunchTime(shareLaunchTime);
        shareFromThirdPartModel.setExtraMsg(thirdShareParamsStubLIZ.getExtraMsg());
        return shareFromThirdPartModel;
    }
}
