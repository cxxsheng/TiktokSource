package X;

import android.content.Context;
import com.ss.android.pushmanager.setting.PushMultiProcessSharedProvider;

/* renamed from: X.0HBa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C441030HBa {
    public static volatile C441030HBa LIZIZ;
    public final C441110HBi LIZ;

    public C441030HBa(Context context) {
        this.LIZ = PushMultiProcessSharedProvider.getMultiprocessShared(context.getApplicationContext());
    }

    public final void LIZIZ(long j) {
        C441100HBh c441100HBhLIZ = this.LIZ.LIZ();
        c441100HBhLIZ.LIZJ(j, "red_badge_last_request_time");
        c441100HBhLIZ.LIZ();
    }

    public static synchronized C441030HBa LIZ(Context context) {
        if (LIZIZ == null) {
            LIZIZ = new C441030HBa(context);
        }
        return LIZIZ;
    }
}
