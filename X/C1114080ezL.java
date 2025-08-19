package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.timemanager.TimeManager;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0ezL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1114080ezL {
    @JvmStatic
    public static final long LIZ() {
        TimeManager timeManager = TimeManager.INSTANCE;
        timeManager.LIZ(AppContextManager.INSTANCE.getApplicationContext());
        return timeManager.getCurrentTime();
    }

    @JvmStatic
    public static final long LIZIZ() {
        long jLIZ = LIZ();
        return jLIZ - ((28800000 + jLIZ) % 86400000);
    }
}
