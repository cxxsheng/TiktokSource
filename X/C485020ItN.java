package X;

import com.bytedance.bdp.app.interactgame.biz.auth.InteractAuthServiceImpl;
import com.bytedance.bdp.app.interactgame.biz.control.InteractControlService;
import com.bytedance.bdp.app.interactgame.biz.control.InteractControlServiceImpl;
import com.bytedance.bdp.app.interactgame.biz.debug.InteractPerformanceService;
import com.bytedance.bdp.app.interactgame.biz.debug.InteractVConsoleService;
import com.bytedance.bdp.app.interactgame.biz.device.InteractDeviceInfoServiceImpl;
import com.bytedance.bdp.app.interactgame.biz.externalaccess.ExternalAccessService;
import com.bytedance.bdp.app.interactgame.biz.externalaccess.ExternalAccessServiceImpl;
import com.bytedance.bdp.app.interactgame.biz.forebackground.InteractForeBackgroundServiceImpl;
import com.bytedance.bdp.app.interactgame.biz.hostmethod.InteractHostMethodServiceImpl;
import com.bytedance.bdp.app.interactgame.biz.ime.ImeServiceImpl;
import com.bytedance.bdp.app.interactgame.biz.ime.InteractShareServiceImpl;
import com.bytedance.bdp.app.interactgame.biz.jsruntime.GameJsCoreService;
import com.bytedance.bdp.app.interactgame.biz.jsruntime.InteractJsRuntimeService;
import com.bytedance.bdp.app.interactgame.biz.launch.InteractLaunchAppServiceImpl;
import com.bytedance.bdp.app.interactgame.biz.launch.InteractLaunchSchedulerService;
import com.bytedance.bdp.app.interactgame.biz.launch.InteractLaunchSchedulerServiceImpl;
import com.bytedance.bdp.app.interactgame.biz.lifecycle.LifeCycleServiceImpl;
import com.bytedance.bdp.app.interactgame.biz.pay.PayDiamondsService;
import com.bytedance.bdp.app.interactgame.biz.pay.PayDiamondsServiceImpl;
import com.bytedance.bdp.app.interactgame.biz.render.InteractViewService;
import com.bytedance.bdp.app.interactgame.biz.render.InteractViewServiceImpl;
import com.bytedance.bdp.app.interactgame.biz.render.sonic.SonicRenderService;
import com.bytedance.bdp.app.interactgame.biz.render.sonic.SonicRenderServiceImpl;
import com.bytedance.bdp.app.interactgame.biz.setting.InteractSettingServiceImpl;
import com.bytedance.bdp.app.interactgame.biz.ui.InteractGameBasicUiService;
import com.bytedance.bdp.app.interactgame.biz.ui.button.NativeViewManager;
import com.bytedance.bdp.app.interactgame.biz.ui.container.menu.InteractMenuService;
import com.bytedance.bdp.app.interactgame.event.InteractEventService;
import com.bytedance.bdp.app.interactgame.inner.InteractInnerService;
import com.bytedance.bdp.app.interactgame.pkg.InteractPkgSourceImpl;
import com.bytedance.bdp.app.interactgame.webview.WebViewManager;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher;
import com.bytedance.bdp.appbase.event.CoreEventService;
import com.bytedance.bdp.appbase.lifecycle.contextservice.LifecycleService;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceInfoService;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.appbase.service.protocol.host.method.HostMethodCtxService;
import com.bytedance.bdp.appbase.service.protocol.ime.ImeService;
import com.bytedance.bdp.appbase.service.protocol.inner.InnerService;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchAppService;
import com.bytedance.bdp.appbase.service.protocol.setting.SettingService;
import com.bytedance.bdp.appbase.service.protocol.share.ShareService;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import java.util.HashMap;

/* renamed from: X.0ItN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C485020ItN extends AbsContextServiceFetcher {
    public static final /* synthetic */ int LIZ = 0;

    @Override // com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher
    public final HashMap getContextServiceImplClassMap() {
        HashMap map = new HashMap();
        map.put(AuthorizationService.class, InteractAuthServiceImpl.class);
        map.put(InteractControlService.class, InteractControlServiceImpl.class);
        map.put(InteractPerformanceService.class, InteractPerformanceService.class);
        map.put(InteractVConsoleService.class, InteractVConsoleService.class);
        map.put(DeviceInfoService.class, InteractDeviceInfoServiceImpl.class);
        map.put(ExternalAccessService.class, ExternalAccessServiceImpl.class);
        map.put(ForeBackgroundService.class, InteractForeBackgroundServiceImpl.class);
        map.put(HostMethodCtxService.class, InteractHostMethodServiceImpl.class);
        map.put(ImeService.class, ImeServiceImpl.class);
        map.put(ShareService.class, InteractShareServiceImpl.class);
        map.put(GameJsCoreService.class, GameJsCoreService.class);
        map.put(JsRuntimeService.class, InteractJsRuntimeService.class);
        map.put(LaunchAppService.class, InteractLaunchAppServiceImpl.class);
        map.put(InteractLaunchSchedulerService.class, InteractLaunchSchedulerServiceImpl.class);
        map.put(LifecycleService.class, LifeCycleServiceImpl.class);
        map.put(PayDiamondsService.class, PayDiamondsServiceImpl.class);
        map.put(InteractViewService.class, InteractViewServiceImpl.class);
        map.put(SonicRenderService.class, SonicRenderServiceImpl.class);
        map.put(SettingService.class, InteractSettingServiceImpl.class);
        map.put(BasicUiService.class, InteractGameBasicUiService.class);
        map.put(NativeViewManager.class, NativeViewManager.class);
        map.put(InteractMenuService.class, InteractMenuService.class);
        map.put(CoreEventService.class, InteractEventService.class);
        map.put(InnerService.class, InteractInnerService.class);
        map.put(AbsPkgSource.class, InteractPkgSourceImpl.class);
        map.put(WebViewManager.class, WebViewManager.class);
        return map;
    }

    @Override // com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher
    public final Class getContextServiceImplClass(String str) {
        str.getClass();
        switch (str.hashCode()) {
            case -2132729425:
                if (!str.equals("com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource")) {
                    return null;
                }
                return InteractPkgSourceImpl.class;
            case -2116847534:
                if (!str.equals("com.bytedance.bdp.app.interactgame.webview.WebViewManager")) {
                    return null;
                }
                return WebViewManager.class;
            case -2101441142:
                if (!str.equals("com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService")) {
                    return null;
                }
                return InteractAuthServiceImpl.class;
            case -2051568442:
                if (!str.equals("com.bytedance.bdp.app.interactgame.biz.render.InteractViewService")) {
                    return null;
                }
                return InteractViewServiceImpl.class;
            case -1990348769:
                if (!str.equals("com.bytedance.bdp.app.interactgame.biz.debug.InteractVConsoleService")) {
                    return null;
                }
                return InteractVConsoleService.class;
            case -1853308309:
                if (!str.equals("com.bytedance.bdp.app.interactgame.biz.ui.button.NativeViewManager")) {
                    return null;
                }
                return NativeViewManager.class;
            case -1558935229:
                if (!str.equals("com.bytedance.bdp.app.interactgame.biz.control.InteractControlService")) {
                    return null;
                }
                return InteractControlServiceImpl.class;
            case -1452597800:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService")) {
                    return null;
                }
                return InteractForeBackgroundServiceImpl.class;
            case -1210581004:
                if (!str.equals("com.bytedance.bdp.app.interactgame.biz.ui.container.menu.InteractMenuService")) {
                    return null;
                }
                return InteractMenuService.class;
            case -1113168963:
                if (!str.equals("com.tt.miniapp.jsbridge.JsRuntimeService")) {
                    return null;
                }
                return InteractJsRuntimeService.class;
            case -1029046310:
                if (!str.equals("com.bytedance.bdp.appbase.event.CoreEventService")) {
                    return null;
                }
                return InteractEventService.class;
            case -949971822:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.ime.ImeService")) {
                    return null;
                }
                return ImeServiceImpl.class;
            case -925750988:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.setting.SettingService")) {
                    return null;
                }
                return InteractSettingServiceImpl.class;
            case -918429736:
                if (!str.equals("com.bytedance.bdp.app.interactgame.biz.jsruntime.GameJsCoreService")) {
                    return null;
                }
                return GameJsCoreService.class;
            case -865198246:
                if (!str.equals("com.bytedance.bdp.app.interactgame.biz.launch.InteractLaunchSchedulerService")) {
                    return null;
                }
                return InteractLaunchSchedulerServiceImpl.class;
            case -858410135:
                if (!str.equals("com.bytedance.bdp.app.interactgame.biz.render.sonic.SonicRenderService")) {
                    return null;
                }
                return SonicRenderServiceImpl.class;
            case -821246856:
                if (!str.equals("com.bytedance.bdp.app.interactgame.biz.pay.PayDiamondsService")) {
                    return null;
                }
                return PayDiamondsServiceImpl.class;
            case -153897457:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.host.method.HostMethodCtxService")) {
                    return null;
                }
                return InteractHostMethodServiceImpl.class;
            case -85084310:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.device.DeviceInfoService")) {
                    return null;
                }
                return InteractDeviceInfoServiceImpl.class;
            case 240061131:
                if (!str.equals("com.bytedance.bdp.app.interactgame.biz.externalaccess.ExternalAccessService")) {
                    return null;
                }
                return ExternalAccessServiceImpl.class;
            case 285972520:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.inner.InnerService")) {
                    return null;
                }
                return InteractInnerService.class;
            case 656408470:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.share.ShareService")) {
                    return null;
                }
                return InteractShareServiceImpl.class;
            case 932304355:
                if (!str.equals("com.bytedance.bdp.appbase.lifecycle.contextservice.LifecycleService")) {
                    return null;
                }
                return LifeCycleServiceImpl.class;
            case 1471304685:
                if (!str.equals("com.bytedance.bdp.appbase.ui.contextservice.BasicUiService")) {
                    return null;
                }
                return InteractGameBasicUiService.class;
            case 1779934170:
                if (!str.equals("com.bytedance.bdp.app.interactgame.biz.debug.InteractPerformanceService")) {
                    return null;
                }
                return InteractPerformanceService.class;
            case 1865675025:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.launch.LaunchAppService")) {
                    return null;
                }
                return InteractLaunchAppServiceImpl.class;
            default:
                return null;
        }
    }
}
