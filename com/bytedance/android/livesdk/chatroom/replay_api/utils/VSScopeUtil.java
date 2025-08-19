package com.bytedance.android.livesdk.chatroom.replay_api.utils;

import X.C21234017wV;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.replay_api.service.VSApplicationScope;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class VSScopeUtil {
    public static volatile boolean LIZ;
    public static VSApplicationScope LIZJ;
    public static final VSScopeUtil INSTANCE = new VSScopeUtil();
    public static final Object LIZIZ = new Object();

    public final VSApplicationScope getScope() {
        LIZ();
        if (LIZJ == null) {
            synchronized (LIZIZ) {
                if (LIZJ == null) {
                    ScopeManager.LIZ.getClass();
                    VSApplicationScope.__ScopeImpl __scopeimpl = new VSApplicationScope.__ScopeImpl(ScopeManager.LJ);
                    __scopeimpl.__buildScope();
                    C21234017wV.LIZ(__scopeimpl);
                    LIZJ = __scopeimpl;
                }
            }
        }
        VSApplicationScope vSApplicationScope = LIZJ;
        Intrinsics.checkNotNull(vSApplicationScope);
        return vSApplicationScope;
    }

    public final synchronized void LIZ() {
        if (!LIZ) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.livesdk.chatroom.replay.base.VSFlexModelInitializer").newInstance();
                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.livesdk.chatroom.vs_host.VSHostScopeInitializer").newInstance();
                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.livesdk.chatroom.replay.base.VSScopeInitializer").newInstance();
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.livesdk.chatroom.vs.VSMainScopeInitializer").newInstance();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.ch.rep29.ut.vss1", "vsini4", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
                LIZ = true;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.li.ch.rep29.ut.vss1", "vsini4", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
            }
        }
    }

    public final <T> T provideService(Class<?> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        ScopeManager scopeManager = ScopeManager.LIZ;
        VSApplicationScope scope = getScope();
        scopeManager.getClass();
        T t2 = (T) ScopeManager.LJFF(scope, clazz);
        if (t2 == null) {
            return null;
        }
        return t2;
    }
}
