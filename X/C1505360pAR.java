package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.interaction.game.api.settings.IInteractiveSettingsService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pAR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1505360pAR implements IInteractiveSettingsService {
    public static final C1505360pAR LIZ = new C1505360pAR();
    public static final Map<Class<?>, Object> LIZIZ = new ConcurrentHashMap();

    @Override // com.bytedance.interaction.game.api.settings.IInteractiveSettingsService
    public final <T> T getSettings(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        T t2 = (T) ((ConcurrentHashMap) LIZIZ).get(clazz);
        if (t2 == null) {
            return null;
        }
        return t2;
    }

    public static void LIZ(Class clazz, Object obj) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        try {
            Map<Class<?>, Object> map = LIZIZ;
            if (((ConcurrentHashMap) map).get(clazz) == null) {
                ((ConcurrentHashMap) map).put(clazz, obj);
            } else {
                ((ConcurrentHashMap) map).put(clazz, obj);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.int1.gam.ba.set1.SettingsProvider", "setSettings", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setSettings error ");
            sb.append(e.getMessage());
            C1501000p3P.LIZIZ("interactive_settings", StringBuilderCache.release(sb), null);
        }
    }
}
