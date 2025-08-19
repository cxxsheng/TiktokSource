package X;

import android.os.FileObserver;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.hybrid.resource.config.IHybridResourceLoader;
import com.bytedance.lynx.hybrid.resource.config.TaskConfig;
import com.bytedance.lynx.hybrid.resource.model.ResourceFrom;
import com.bytedance.lynx.hybrid.resource.model.ResourceInfo;
import com.bytedance.lynx.hybrid.resource.pipeline.ResourceLoaderChain;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.0qeR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562400qeR {
    public static final List<Class<? extends IHybridResourceLoader>> LIZ = new ArrayList();
    public static final List<Class<? extends IHybridResourceLoader>> LIZIZ = new ArrayList();
    public static final Map<C1563540qgH, ResourceLoaderChain> LIZJ = new LinkedHashMap();

    public static void LIZ(C1563240qfn c1563240qfn, C1562850qfA c1562850qfA, TaskConfig taskConfig) {
        String filePath;
        if (c1563240qfn.LIZ.getFrom() == ResourceFrom.GECKO && c1562850qfA.LJIILL != null && taskConfig.getEnableCached()) {
            final String strLIZ = C1562210qe8.LIZ(taskConfig);
            final C1562370qeO c1562370qeO = C1563460qg9.LIZ;
            ResourceInfo resourceInfo = c1563240qfn.LIZ;
            c1562370qeO.getClass();
            if (strLIZ.length() != 0 && (filePath = resourceInfo.getFilePath()) != null && filePath.length() != 0) {
                try {
                    final String filePath2 = resourceInfo.getFilePath();
                    FileObserver fileObserver = new FileObserver(filePath2) { // from class: X.0qeQ
                        @Override // android.os.FileObserver
                        public void onEvent(int i, String str) {
                            if (i == 512 || i == 1024) {
                                C1562370qeO c1562370qeO2 = c1562370qeO;
                                String str2 = strLIZ;
                                c1562370qeO2.getClass();
                                if (str2.length() != 0) {
                                    c1562370qeO2.LIZIZ.remove(str2);
                                    C1562380qeP c1562380qeP = c1562370qeO2.LIZ;
                                    if (c1562380qeP != null) {
                                        c1562380qeP.remove(str2);
                                    }
                                    FileObserver fileObserver2 = c1562370qeO2.LIZJ.get(str2);
                                    if (fileObserver2 != null) {
                                        fileObserver2.stopWatching();
                                    }
                                    c1562370qeO2.LIZJ.remove(str2);
                                }
                            }
                        }
                    };
                    c1562370qeO.LIZIZ.put(strLIZ, resourceInfo);
                    FileObserver fileObserver2 = c1562370qeO.LIZJ.get(strLIZ);
                    if (fileObserver2 != null) {
                        fileObserver2.stopWatching();
                    }
                    fileObserver.startWatching();
                    c1562370qeO.LIZJ.put(strLIZ, fileObserver);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ly.hy.res2.mem.mem19", "ures2i", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        }
    }
}
