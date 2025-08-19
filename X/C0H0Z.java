package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.videoshop.log.VideoTraceState;
import java.text.SimpleDateFormat;
import java.util.Date;

/* renamed from: X.0H0Z, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H0Z {
    public static final SimpleDateFormat LJ = new SimpleDateFormat("HH:mm:ss.SSS");
    public final VideoTraceState LIZ;
    public final String LIZIZ;
    public final Date LIZJ = new Date();
    public final Object LIZLLL;

    public final String toString() {
        String str;
        String strRelease;
        StringBuilder sb = StringBuilderCache.get();
        try {
            str = LJ.format(this.LIZJ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.videoshop.log.TraceItem", "formatMs", "java/lang/Exception", ProfileManager.VERSION);
            str = null;
        }
        sb.append(str);
        sb.append(" ");
        sb.append(this.LIZ.name().toLowerCase());
        if (TextUtils.isEmpty(this.LIZIZ)) {
            strRelease = "";
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(", extra='");
            sb2.append(this.LIZIZ);
            strRelease = StringBuilderCache.release(sb2);
        }
        sb.append(strRelease);
        return StringBuilderCache.release(sb);
    }

    public C0H0Z(VideoTraceState videoTraceState, String str, Object obj) {
        this.LIZ = videoTraceState;
        this.LIZIZ = str;
        this.LIZLLL = obj;
    }
}
