package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.storage.util.SceneType;
import java.util.NoSuchElementException;

/* renamed from: X.115M, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C115M {
    public static SceneType LIZ(int i) {
        try {
            for (SceneType sceneType : SceneType.values()) {
                if (sceneType.getValue() == i) {
                    return sceneType;
                }
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fra1.sto1.uti.sce16", "c", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
