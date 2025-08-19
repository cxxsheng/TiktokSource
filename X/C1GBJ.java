package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pia.core.utils.StreamUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.1GBJ, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GBJ {
    public static final String LIZ;

    static {
        String andClose;
        Context context = C1GBB.LIZ;
        String str = null;
        if (context != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                andClose = StreamUtils.readAndClose(context.getResources().openRawResource(R.raw.pia_worker_polyfill));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pi.co.wo.Polyfill", "buildPolyfill", "java/lang/Throwable", ProfileManager.VERSION);
                C1GBK.LIZJ("[Worker] load worker polyfill error:", th);
                andClose = null;
            }
            C1GBK.LJFF("[Worker] load worker polyfill success, cost: " + (System.currentTimeMillis() - jCurrentTimeMillis));
            if (!TextUtils.isEmpty(andClose)) {
                str = andClose;
            }
        }
        LIZ = str;
    }
}
