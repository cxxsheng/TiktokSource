package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;

/* renamed from: X.0W9C, reason: invalid class name */
/* loaded from: classes14.dex */
public class C0W9C {
    public volatile List<C0W9B> LIZ;

    public final String LIZ(Uri uri) {
        if (this.LIZ == null) {
            synchronized (this) {
                if (this.LIZ == null) {
                    this.LIZ = new ArrayList();
                    throw null;
                }
            }
        }
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (true) {
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.webx.addr.AddressParam$UriMatcher", "mat", "java/lang/Exception", ProfileManager.VERSION);
                e.toString();
                C0H2Q.LIZ("AddressParam");
            }
            if (it.hasNext()) {
                C0W9B c0w9b = (C0W9B) it.next();
                if (c0w9b.LIZ == null) {
                    c0w9b.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(null);
                }
                Matcher matcher = c0w9b.LIZ.matcher(uri.toString());
                while (matcher.find()) {
                    matcher.group();
                    matcher.start();
                    C0H2Q.LIZ("AddressParam");
                    if (matcher.start() == 0) {
                        return null;
                    }
                }
            } else if (!it.hasNext()) {
                return null;
            }
        }
    }
}
