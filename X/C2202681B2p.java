package X;

import android.content.Context;
import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B2p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2202681B2p {
    public static final /* synthetic */ int LJI = 0;
    public final Context LIZ;
    public long LIZIZ;
    public final long LIZJ;
    public Bundle LIZLLL;
    public Bundle LJ;
    public Long LJFF;

    public final Bundle LIZ() {
        long jCurrentTimeMillis;
        Bundle bundle = new Bundle();
        long j = this.LIZIZ;
        if (j >= 0) {
            bundle.putLong("format_id", j);
        }
        Bundle bundle2 = this.LJ;
        if (bundle2 != null) {
            bundle.putBundle("format_mob_param", bundle2);
        }
        Bundle bundle3 = this.LIZLLL;
        if (bundle3 != null) {
            bundle.putBundle("format_extra_param", bundle3);
        }
        Long l = this.LJFF;
        if (l != null) {
            jCurrentTimeMillis = l.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        bundle.putLong("enter_click_time", jCurrentTimeMillis);
        return bundle;
    }

    public C2202681B2p(Context context, long j, long j2) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = j;
        this.LIZJ = j2;
    }
}
