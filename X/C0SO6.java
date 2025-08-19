package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.android.editor.core.settings.SettingsKey;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SO6, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SO6 {
    public static final HashMap<String, Object> LIZ;
    public static final C0SO5 LIZIZ;
    public static final C0SO7 LIZJ;

    static {
        HashMap<String, Object> map = new HashMap<>();
        LIZ = map;
        LIZIZ = new C0SO5(map);
        LIZJ = new C0SO7(map);
    }

    public static Object LIZ(SettingsKey key, Object defaultVal) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultVal, "defaultVal");
        C0SO7 c0so7 = LIZJ;
        c0so7.getClass();
        if (c0so7.LIZ.containsKey(key.name())) {
            try {
                Object obj = c0so7.LIZ.get(key.name());
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of com.ss.ugc.android.editor.core.settings.KVReaderImpl.get");
                return obj;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.ed.co.set1.kvr", "g", "java/lang/Exception", ProfileManager.VERSION);
                C721270SAw.LIZLLL("KVReaderImpl", "get::key=" + key + ", error cause = " + e.getMessage());
                return defaultVal;
            }
        }
        return defaultVal;
    }
}
