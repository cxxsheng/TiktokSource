package X;

import android.app.Application;
import com.bytedance.bdp.app.miniapp.base.helper.MiniAppVersionHelper;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.app.miniapp.core.UnisusIniter;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpVersionInfoService;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.page.MiniAppViewService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ic1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C474260Ic1 implements BdpVersionInfoService {
    @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpVersionInfoService
    public final String getAppSdkVersionStr() {
        return MiniAppVersionHelper.INSTANCE.getFullAppSdkVersion();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpVersionInfoService
    public final String getTTWebviewVersionStr() {
        return C483300Iqb.b.getLoadSoVersionCode();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpVersionInfoService
    public final String getUnisusVersion() {
        return UnisusIniter.getUnisusVersion();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpVersionInfoService
    public final long getCurrentBaseBundle() {
        return MiniAppBaseBundleManager.INSTANCE.getCurrentVersionInfo().getUpdateVersionInt();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpVersionInfoService
    public final String getCurrentBaseBundleStr() {
        String updateVersionStr = MiniAppBaseBundleManager.INSTANCE.getCurrentVersionInfo().getUpdateVersionStr();
        Intrinsics.checkNotNullExpressionValue(updateVersionStr, "MiniAppBaseBundleManager…onInfo().updateVersionStr");
        return updateVersionStr;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpVersionInfoService
    public final long getCurBaseBundleVersionInt() {
        MiniAppBaseBundleManager miniAppBaseBundleManager = MiniAppBaseBundleManager.INSTANCE;
        Application hostApplication = HostAppInfoUtil.getHostApplication();
        Intrinsics.checkNotNullExpressionValue(hostApplication, "getHostApplication()");
        miniAppBaseBundleManager.getClass();
        return MiniAppBaseBundleManager.LIZJ(hostApplication, false).getBaseBundleModel().getVersionInfo().getUpdateVersionInt();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpVersionInfoService
    public final String getCurrentPagePath(Object bdpAppContext) {
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        String str = "";
        if (!(bdpAppContext instanceof MiniAppContext)) {
            return "";
        }
        String currentPagePath = ((MiniAppViewService) ((BdpAppContext) bdpAppContext).getService(MiniAppViewService.class)).getViewWindowRoot().getCurrentPagePath();
        if (currentPagePath != null) {
            str = currentPagePath;
        }
        return AppConfigParser.cutHtmlSuffix(str);
    }
}
