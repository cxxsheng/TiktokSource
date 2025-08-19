package X;

import O.O;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.net.URI;
import java.util.regex.Pattern;

/* renamed from: X.19s1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21715819s1 {
    public Pattern LIZ;

    public final boolean LIZ(URI uri) {
        if (uri != null && !TextUtils.isEmpty(uri.getHost()) && this.LIZ != null) {
            String host = uri.getHost();
            if (!TextUtils.isEmpty(uri.getPath())) {
                new StringBuilder();
                host = O.C(host, uri.getPath());
            }
            try {
                return this.LIZ.matcher(host).matches();
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.b.ttn.ut.CdnCacheVerifyUtils$Regex", "matcher", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            }
        }
        return false;
    }
}
