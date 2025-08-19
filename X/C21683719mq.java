package X;

import android.content.Context;
import com.ss.android.common.applog.AppLog;
import com.ss.android.statistic.Configuration;

/* renamed from: X.19mq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21683719mq extends C18GN {
    public static boolean LIZ;

    @Override // X.C18GO
    public final void getId() {
    }

    public final void LIZIZ(Context context, Configuration configuration) {
        AppLog.setAppId(configuration.LIZIZ);
        AppLog.setChannel(configuration.LIZ);
        AppLog.init(context, false, configuration.LIZJ);
    }
}
