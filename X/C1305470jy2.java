package X;

import java.util.Calendar;

/* renamed from: X.0jy2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1305470jy2 {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        return (calendar.get(1) * 1000) + calendar.get(6);
    }
}
