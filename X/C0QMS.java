package X;

import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QMS, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QMS {
    public static final void LIZ(EventMapBuilder builder, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        builder.appendParam("status", str);
    }

    public static final void LIZIZ(EventMapBuilder builder, Long l) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        long jUptimeMillis = 0;
        if (l.longValue() != 0) {
            jUptimeMillis = SystemClock.uptimeMillis() - l.longValue();
        }
        builder.appendParam("duration", jUptimeMillis);
    }
}
