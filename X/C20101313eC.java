package X;

import androidx.collection.RenamedLruCache;
import com.ss.android.ugc.playerkit.injector.InjectedConfigManager;
import com.ss.android.ugc.playerkit.log.IVideoLog;
import java.util.List;

/* renamed from: X.13eC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20101313eC {
    public static volatile RenamedLruCache<String, List<Object>> LIZ = new RenamedLruCache<>(4);
    public static IVideoLog LIZIZ = (IVideoLog) InjectedConfigManager.getConfig(IVideoLog.class, IVideoLog.DEF);

    public static void LIZ(String str, String str2) {
        IVideoLog iVideoLog = LIZIZ;
        if (iVideoLog != null) {
            iVideoLog.printLogInfo(str, str2);
        }
    }
}
