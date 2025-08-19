package com.bytedance.android.live.misc;

import O.O;
import X.C09T2;
import X.C624702Pa;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.api.IAnchorAsrService;
import com.bytedance.android.livesdk.interactivity.api.IBarrageService;
import com.bytedance.android.livesdk.interactivity.api.IBaseDiggService;
import com.bytedance.android.livesdk.interactivity.api.ICommentService;
import com.bytedance.android.livesdk.interactivity.api.IDiggService;
import com.bytedance.android.livesdk.interactivity.api.IEnterAnimService;
import com.bytedance.android.livesdk.interactivity.api.IHighlightService;
import com.bytedance.android.livesdk.interactivity.api.IIMService;
import com.bytedance.android.livesdk.interactivity.api.IImageRecognitionService;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityDegradeService;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityPlatformService;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityService;
import com.bytedance.android.livesdk.interactivity.api.IMultiCameraService;
import com.bytedance.android.livesdk.interactivity.api.INotifyService;
import com.bytedance.android.livesdk.interactivity.api.IPSTopContainerService;
import com.bytedance.android.livesdk.interactivity.api.IPinService;
import com.bytedance.android.livesdk.interactivity.api.IPublicScreenPluginService;
import com.bytedance.android.livesdk.interactivity.api.IPublicScreenService;
import com.bytedance.android.livesdk.interactivity.api.IQuickCommentService;
import com.bytedance.android.livesdk.interactivity.api.IRoomChannelService;
import com.bytedance.android.livesdk.interactivity.api.IRoomIntroService;
import com.bytedance.android.livesdk.interactivity.api.IRoomNoticeService;
import com.bytedance.android.livesdk.interactivity.api.ITextAudioService;
import com.bytedance.android.livesdk.interactivity.api.IVirtualInteractService;
import com.bytedance.android.livesdk.interactivity.service.textrender.inject.IFansClubMemberUser;
import com.bytedance.android.livesdk.interactivity.service.textrender.inject.IGiftImageGetter;
import com.bytedance.android.livesdk.vscore_api.IEpisodeInteractiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes27.dex */
public class LiveService$$interactivityimpl {
    public static void postRegister() {
        C09T2.LIZ();
    }

    public static void registerP0Service() {
        safeRegister(IInteractivityService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.InteractivityService"));
        safeRegister(ITextAudioService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.api.TextAudioService"));
        safeRegister(IIMService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.api.IMService"));
        safeRegister(IHighlightService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.api.HighlightService"));
    }

    public static void registerP2Service() {
        safeRegister(INotifyService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.api.NotifyService"));
        safeRegister(IRoomIntroService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.api.RoomIntroService"));
        safeRegister(IRoomNoticeService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.api.RoomNoticeService"));
        safeRegister(IVirtualInteractService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.api.VirtualInteractService"));
        safeRegister(IMultiCameraService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.api.MultiCameraService"));
    }

    public static void registerP1Service() {
        safeRegister(IBarrageService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.api.BarrageService"));
        safeRegister(ICommentService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.api.CommentService"));
        safeRegister(IEnterAnimService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.api.EnterAnimService"));
        safeRegister(IDiggService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.api.DiggService"));
        safeRegister(IPinService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.api.PinService"));
        safeRegister(IPublicScreenService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.api.PublicScreenService"));
        safeRegister(IPublicScreenPluginService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.api.PublicScreenPluginService"));
        safeRegister(IQuickCommentService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.api.QuickCommentService"));
        safeRegister(IPSTopContainerService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.api.PSTopContainerService"));
        safeRegister(IRoomNoticeService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.api.RoomNoticeService"));
        safeRegister(IEpisodeInteractiveService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.api.EpisodeInteractiveService"));
        safeRegister(IInteractivityDegradeService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.api.InteractivityDegradeService"));
        safeRegister(IAnchorAsrService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.api.AnchorAsrService"));
        safeRegister(IImageRecognitionService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.api.ImageRecognitionService"));
    }

    public static void registerService() {
        safeRegister(IInteractivityService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.InteractivityService"));
        safeRegister(IMultiCameraService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.api.MultiCameraService"));
        safeRegister(IInteractivityPlatformService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.InteractivityPlatformService"));
        safeRegister(IGiftImageGetter.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.GiftImageGetter"));
        safeRegister(IFansClubMemberUser.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.FansClubMemberUser"));
        safeRegister(IBarrageService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.api.BarrageService"));
        safeRegister(ICommentService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.api.CommentService"));
        safeRegister(IInteractivityInjectService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.InteractivityInjectService"));
        safeRegister(IEnterAnimService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.api.EnterAnimService"));
        safeRegister(IDiggService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.api.DiggService"));
        safeRegister(IBaseDiggService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.api.DiggService"));
        safeRegister(INotifyService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.api.NotifyService"));
        safeRegister(IPinService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.api.PinService"));
        safeRegister(IPublicScreenService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.api.PublicScreenService"));
        safeRegister(IPublicScreenPluginService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.api.PublicScreenPluginService"));
        safeRegister(IQuickCommentService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.api.QuickCommentService"));
        safeRegister(IPSTopContainerService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.api.PSTopContainerService"));
        safeRegister(IAnchorAsrService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.api.AnchorAsrService"));
        safeRegister(IImageRecognitionService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.api.ImageRecognitionService"));
        safeRegister(IRoomChannelService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.api.RoomChannelService"));
        safeRegister(IRoomIntroService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.api.RoomIntroService"));
        safeRegister(IRoomNoticeService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.api.RoomNoticeService"));
        safeRegister(ITextAudioService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.api.TextAudioService"));
        safeRegister(IIMService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.api.IMService"));
        safeRegister(IEpisodeInteractiveService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.api.EpisodeInteractiveService"));
        safeRegister(IHighlightService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.api.HighlightService"));
        safeRegister(IVirtualInteractService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.api.VirtualInteractService"));
        safeRegister(IInteractivityDegradeService.class, (IService) safeNewEmptyInstance("com.bytedance.android.livesdk.interactivity.api.InteractivityDegradeService"));
    }

    public static <T> T safeNewEmptyInstance(String str) {
        try {
            return (T) C624702Pa.LJIIIIZZ(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.mis.liv738", "safneempins1", "java/lang/Exception", ProfileManager.VERSION);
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
        sb.append("[interactivity-impl]-");
        sb.append(str);
        SafetyGuard.ensureNotReachHere(exc, StringBuilderCache.release(sb));
    }
}
