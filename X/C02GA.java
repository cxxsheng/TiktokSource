package X;

import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02GA, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02GA {
    public static final long LIZ(String key, Bundle bundle) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (bundle == null) {
            return 0L;
        }
        Object obj = bundle.get(key);
        try {
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mix1.ext2.mix32", "glonsaf1", "java/lang/NumberFormatException", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
        if (obj instanceof Long) {
            return ((Number) obj).longValue();
        }
        if (obj instanceof String) {
            if (((String) obj).length() <= 0) {
                obj = null;
            }
            String str = (String) obj;
            if (str != null) {
                return Long.parseLong(str);
            }
        }
        return 0L;
    }
}
