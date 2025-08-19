package com.bytedance.android.live.misc;

import O.O;
import X.C624702Pa;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.room.api.INavigationService;
import com.bytedance.android.live.room.api.messagewindow.service.ICardInnerService;
import com.bytedance.android.live.room.api.messagewindow.service.IMiddlewareMsgWindowService;
import com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService;
import com.bytedance.android.live.room.api.messagewindow.service.IPlatformCardService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes25.dex */
public class LiveService$$experienceplatform {
    public static void registerP0Service() {
    }

    public static void registerP2Service() {
    }

    public static void registerP1Service() {
        safeRegister(INavigationService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.room.navi.NavigationService"));
        safeRegister(IMsgWindowService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.messagewindow.MsgWindowService"));
        safeRegister(IMiddlewareMsgWindowService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.messagewindow.MsgWindowService"));
        safeRegister(IPlatformCardService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.messagewindow.service.PlatformCardService"));
        safeRegister(ICardInnerService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.messagewindow.framework.CardInnerService"));
    }

    public static void registerService() {
        safeRegister(INavigationService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.room.navi.NavigationService"));
        safeRegister(IMsgWindowService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.messagewindow.MsgWindowService"));
        safeRegister(IMiddlewareMsgWindowService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.messagewindow.MsgWindowService"));
        safeRegister(IPlatformCardService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.messagewindow.service.PlatformCardService"));
        safeRegister(ICardInnerService.class, (IService) safeNewEmptyInstance("com.bytedance.android.live.messagewindow.framework.CardInnerService"));
    }

    public static <T> T safeNewEmptyInstance(String str) {
        try {
            return (T) C624702Pa.LJIIIIZZ(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.mis.liv515", "safneempins1", "java/lang/Exception", ProfileManager.VERSION);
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
