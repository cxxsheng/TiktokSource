package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.TTVideoEngine;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MZC, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MZC {
    public static final C0MZB LIZIZ = new Object() { // from class: X.0MZB
    };
    public static C0MZC LIZJ;
    public boolean LIZ;

    public final synchronized void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.roo.storyvideo.imv3", "stdloa1", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (this.LIZ) {
            return;
        }
        TTVideoEngine.setIntValue(3, 10);
        TTVideoEngine.setIntValue(2, 10);
        TTVideoEngine.setIntValue(1, 104857600);
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context), "im_story_video");
        if (!file.exists()) {
            file.mkdirs();
        }
        TTVideoEngine.setStringValue(0, file.getAbsolutePath());
        TTVideoEngine.startDataLoader(context.getApplicationContext());
        this.LIZ = true;
    }
}
