package com.bytedance.android.live.player.api;

import X.C0ZZG;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Constructor;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LivePlayer {
    public static final LivePlayer LIZ = new LivePlayer();
    public static ILivePlayerService LIZIZ;
    public static C0ZZG LIZJ;

    @JvmStatic
    public static final ILivePlayerService playerService() {
        Object objLIZ;
        if (LIZIZ == null) {
            LIZ.getClass();
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.livesdk.player.LivePlayerService");
                Intrinsics.checkNotNull(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
                objLIZ = LIZ(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.pl.api.liv633", "safneempins1", "java/lang/Exception", ProfileManager.VERSION);
                objLIZ = null;
            }
            LIZIZ = (ILivePlayerService) objLIZ;
        }
        ILivePlayerService iLivePlayerService = LIZIZ;
        Intrinsics.checkNotNull(iLivePlayerService);
        return iLivePlayerService;
    }

    public static Object LIZ(Class cls) throws SecurityException, ClassNotFoundException {
        Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
        if (declaredConstructors != null && declaredConstructors.length != 0) {
            Constructor<?> constructor = declaredConstructors[0];
            constructor.setAccessible(true);
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            if (parameterTypes != null && parameterTypes.length != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("not found ");
                sb.append(cls.getSimpleName());
                throw new ClassNotFoundException(StringBuilderCache.release(sb));
            }
            return constructor.newInstance(new Object[0]);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Can't get even one available constructor for ");
        sb2.append(cls);
        String strRelease = StringBuilderCache.release(sb2);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }
}
