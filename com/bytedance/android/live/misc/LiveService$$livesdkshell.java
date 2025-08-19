package com.bytedance.android.live.misc;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes.dex */
public class LiveService$$livesdkshell {
    public static final String[] CLASS_FQ_NAMES = {"com.bytedance.android.livesdk.chatroom.AudienceSDKServiceImpl", "com.bytedance.android.livesdk.chatroom.broadcast.BroadcastSDKServiceImpl"};

    public static void registerService() throws IllegalAccessException, InstantiationException {
        for (String str : CLASS_FQ_NAMES) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str).newInstance();
            } catch (ClassNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.mis.liv166", "regser", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            } catch (IllegalAccessException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.l.mis.liv166", "regser", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                throw new RuntimeException(e2);
            } catch (InstantiationException e3) {
                CatcherTrace.reportThrowable(e3, "c.b.a.l.mis.liv166", "regser", "java/lang/InstantiationException", ProfileManager.VERSION);
                throw new RuntimeException(e3);
            }
        }
    }
}
