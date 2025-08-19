package com.bytedance.android.live.misc;

import O.O;
import X.C624702Pa;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.profile.api.service.ILiveProfileProxyService;
import com.bytedance.android.live.room.api.IAudienceRankService;
import com.bytedance.android.live.room.api.IDiscoveryService;
import com.bytedance.android.live.room.api.ILiveExperienceProxyService;
import com.bytedance.android.live.room.api.ILiveShareService;
import com.bytedance.android.live.room.api.IReportService;
import com.bytedance.android.live.room.api.ISoundCardService;
import com.bytedance.android.live.room.api.IVisibilityControlBrickService;
import com.bytedance.android.live.room.api.IVisibilityControlService;
import com.bytedance.android.live.room.api.draggablecomponent.IDraggableComponentService;
import com.bytedance.android.live.room.api.login.ILoginGuideService;
import com.bytedance.android.live.room.api.messagewindow.service.dependenceproxy.IMsgWindowProxyService;
import com.bytedance.android.live.room.api.panel.IPanelService;
import com.bytedance.android.live.room.api.report.IMiddlewareReportService;
import com.bytedance.android.live.room.api.screenrotation.api.IScreenRotateService;
import com.bytedance.android.live.room.api.share.ILiveMiddlewareShareService;
import com.bytedance.android.live.room.api.userinfo.INavigationProxyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.experience.service.IExperienceProjectModeService;
import com.bytedance.android.livesdk.toolbarservice.api.IToolbarPlatformService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes25.dex */
public class LiveService$$roomimpl {
    public static void registerP0Service() {
    }

    public static void registerP2Service() {
        safeRegister(IReportService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.room.report.ReportService"));
        safeRegister(IMiddlewareReportService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.room.report.ReportService"));
        safeRegister(ILiveShareService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.room.share.LiveShareService"));
        safeRegister(ILiveMiddlewareShareService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.room.share.LiveShareService"));
        safeRegister(IPanelService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.panel.PanelService"));
    }

    public static void registerP1Service() {
        safeRegister(IDiscoveryService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.room.discovery.DiscoveryService"));
        safeRegister(IDraggableComponentService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.draggablecomponent.DraggableComponentService"));
        safeRegister(IAudienceRankService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.room.AudienceRankService"));
        safeRegister(IVisibilityControlService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.room.VisibilityControlService"));
        safeRegister(IVisibilityControlBrickService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.room.VisibilityControlBrickService"));
        safeRegister(IScreenRotateService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.screenrotate.ScreenRotateService"));
        safeRegister(ILoginGuideService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.login.LoginGuideService"));
        safeRegister(IToolbarPlatformService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.service.ToolbarPlatformService"));
        safeRegister(ILiveProfileProxyService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.service.LiveProfileProxyService"));
        safeRegister(ILiveExperienceProxyService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.LiveExperienceProxyService"));
        safeRegister(IExperienceProjectModeService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.projectmode.ExperienceProjectModeService"));
        safeRegister(IMsgWindowProxyService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.MsgWindowProxyService"));
        safeRegister(INavigationProxyService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.NavigationProxyService"));
    }

    public static void registerService() {
        safeRegister(IDiscoveryService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.room.discovery.DiscoveryService"));
        safeRegister(IReportService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.room.report.ReportService"));
        safeRegister(IMiddlewareReportService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.room.report.ReportService"));
        safeRegister(ILiveShareService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.room.share.LiveShareService"));
        safeRegister(ILiveMiddlewareShareService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.room.share.LiveShareService"));
        safeRegister(IVisibilityControlService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.room.VisibilityControlService"));
        safeRegister(IVisibilityControlBrickService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.room.VisibilityControlBrickService"));
        safeRegister(IDraggableComponentService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.draggablecomponent.DraggableComponentService"));
        safeRegister(IAudienceRankService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.room.AudienceRankService"));
        safeRegister(IScreenRotateService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.screenrotate.ScreenRotateService"));
        safeRegister(ILoginGuideService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.login.LoginGuideService"));
        safeRegister(IToolbarPlatformService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.service.ToolbarPlatformService"));
        safeRegister(ILiveProfileProxyService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.service.LiveProfileProxyService"));
        safeRegister(ILiveExperienceProxyService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.LiveExperienceProxyService"));
        safeRegister(IExperienceProjectModeService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.projectmode.ExperienceProjectModeService"));
        safeRegister(IPanelService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.panel.PanelService"));
        safeRegister(ISoundCardService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.room.discovery.SoundCardService"));
        safeRegister(IMsgWindowProxyService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.MsgWindowProxyService"));
        safeRegister(INavigationProxyService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.NavigationProxyService"));
    }

    public static <T> T safeNewEmptyInstance(String str) {
        try {
            return (T) C624702Pa.LJIIIIZZ(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.mis.liv366", "safneempins1", "java/lang/Exception", ProfileManager.VERSION);
            handleComponentInitException(O.C("safeNewEmptyInstance ", str), e);
            return null;
        }
    }

    public static <T extends IService> void safeRegister(Class<T> cls, T t2) {
        if (t2 != null) {
            ServiceManager.registerService(cls, t2);
        }
    }

    public static void handleComponentInitException(String str, Exception exc) {
        Throwable targetException;
        if (exc instanceof InvocationTargetException) {
            targetException = ((InvocationTargetException) exc).getTargetException();
        } else {
            targetException = exc;
        }
        ALogger.e("TTLiveSDKContext", str, targetException);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[room-impl]-");
        sb.append(str);
        SafetyGuard.ensureNotReachHere(exc, StringBuilderCache.release(sb));
    }
}
