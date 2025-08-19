package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: X.0IMZ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IMZ {
    public static final C0IMZ LIZLLL = new C0IMZ();
    public final HashMap<Long, WeakReference<TTVideoEngine>> LIZ = new HashMap<>();
    public long LIZIZ;
    public long LIZJ;

    public final synchronized long LIZ() {
        long j;
        j = this.LIZIZ;
        this.LIZIZ = 0L;
        try {
            Iterator<WeakReference<TTVideoEngine>> it = this.LIZ.values().iterator();
            while (it.hasNext()) {
                TTVideoEngine tTVideoEngine = it.next().get();
                if (tTVideoEngine != null) {
                    long longOption = tTVideoEngine.getLongOption(81);
                    if (longOption > 0) {
                        j += longOption;
                    }
                }
            }
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.d("VideoInfoCollecor", "get play waste data size: " + j);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.vid69", "gplwasdsi", "java/lang/Exception", ProfileManager.VERSION);
            return j;
        }
        return j;
    }
}
