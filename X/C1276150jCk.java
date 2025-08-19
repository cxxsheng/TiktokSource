package X;

import com.bytedance.apm.util.ListUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ConcurrentModificationException;
import java.util.HashSet;

/* renamed from: X.0jCk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1276150jCk {
    public static final HashSet<String> LIZ = new HashSet<>();
    public static String LIZIZ = "";
    public static boolean LIZJ = true;

    public static String LIZ() {
        if (LIZJ) {
            try {
                LIZIZ = ListUtils.listToString(LIZ, Constants.ACCEPT_TIME_SEPARATOR_SP);
                LIZJ = false;
            } catch (ConcurrentModificationException e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.blo.FluencySceneManager", "getInjectScene", "java/util/ConcurrentModificationException", ProfileManager.VERSION);
            }
        }
        return LIZIZ;
    }
}
