package X;

import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.1BgJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2215281BgJ {
    public final String LIZ;
    public final CharSequence LIZIZ;
    public final String LIZJ;
    public final List<C2220891BpM> LIZLLL;

    public C2215281BgJ(NotificationChannelGroup notificationChannelGroup) {
        this(notificationChannelGroup, Collections.emptyList());
    }

    public final List<C2220891BpM> LIZ(List<NotificationChannel> list) {
        ArrayList arrayList = new ArrayList();
        for (NotificationChannel notificationChannel : list) {
            if (this.LIZ.equals(C2215301BgL.LIZJ(notificationChannel))) {
                arrayList.add(new C2220891BpM(notificationChannel));
            }
        }
        return arrayList;
    }

    public C2215281BgJ(NotificationChannelGroup notificationChannelGroup, List<NotificationChannel> list) {
        String strLIZLLL = C2215301BgL.LIZLLL(notificationChannelGroup);
        this.LIZLLL = Collections.emptyList();
        strLIZLLL.getClass();
        this.LIZ = strLIZLLL;
        this.LIZIZ = C2215301BgL.LJ(notificationChannelGroup);
        if (Build.VERSION.SDK_INT >= 28) {
            this.LIZJ = C2215321BgN.LIZ(notificationChannelGroup);
            C2215321BgN.LIZIZ(notificationChannelGroup);
            this.LIZLLL = LIZ(C2215301BgL.LIZIZ(notificationChannelGroup));
            return;
        }
        this.LIZLLL = LIZ(list);
    }
}
