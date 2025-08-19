package X;

import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VOF, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VOF {
    public static boolean LIZ(int i, String url, Map map) {
        Object obj;
        Intrinsics.checkNotNullParameter(url, "url");
        if (i != 2083 && i != 2084) {
            return false;
        }
        if (map == null || (obj = map.get("skip_error_code_handler")) == null) {
            obj = "0";
        }
        return !Intrinsics.areEqual(obj, ProfileManager.VERSION);
    }
}
