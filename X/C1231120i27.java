package X;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.listen.v2.util.MonitorError;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i27, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1231120i27 {
    public final String LIZ;
    public long LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public int LJI;

    public C1231120i27(String api) {
        Intrinsics.checkNotNullParameter(api, "api");
        this.LIZ = api;
        this.LIZIZ = -1L;
        this.LIZJ = "";
        this.LJFF = "0";
    }

    public final void LIZ(FeedItemList response) {
        boolean z;
        int code;
        String message;
        String imprId;
        Intrinsics.checkNotNullParameter(response, "response");
        List<Aweme> items = response.getItems();
        int size = 0;
        if (items != null && !items.isEmpty()) {
            z = false;
            code = response.status_code;
        } else {
            z = true;
            code = MonitorError.EMPTY_LIST_ERROR.getCode();
        }
        String str = "";
        if (z) {
            message = MonitorError.EMPTY_LIST_ERROR.getMessage();
        } else {
            message = response.status_msg;
            if (message == null) {
                message = "";
            }
        }
        this.LJI++;
        String str2 = this.LJ;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = this.LIZLLL;
        if (str3 != null) {
            str = str3;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.LIZIZ;
        String str4 = this.LIZJ;
        String str5 = this.LIZ;
        LogPbBean logPb = response.getLogPb();
        if (logPb != null) {
            imprId = logPb.getImprId();
        } else {
            imprId = null;
        }
        int i = this.LJI;
        List<Aweme> items2 = response.getItems();
        if (items2 != null) {
            size = items2.size();
        }
        C20139813kP.LJIILJJIL(code, i, size, jElapsedRealtime, str2, str, str4, message, str5, imprId, this.LJFF);
    }

    public final void LIZJ(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(" crashed when requesting data");
        CrashlyticsWrapper.log("LAApiMonitor", StringBuilderCache.release(sb));
        CrashlyticsWrapper.logException(throwable);
        C0IQP c0iqpLIZ = C1231130i28.LIZ(throwable, true);
        String str = this.LJ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = this.LIZLLL;
        if (str3 != null) {
            str2 = str3;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZIZ;
        String str4 = this.LIZJ;
        C20139813kP.LJIILJJIL(c0iqpLIZ.LIZ, this.LJI, 0, jCurrentTimeMillis, str, str2, str4, c0iqpLIZ.LIZIZ, this.LIZ, null, this.LJFF);
    }

    public final void LIZIZ(String type, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, "refresh")) {
            this.LJI = 0;
        }
        this.LIZJ = type;
        this.LIZLLL = str;
        this.LJ = str2;
        if (str3 == null) {
            str3 = "0";
        }
        this.LJFF = str3;
        this.LIZIZ = SystemClock.elapsedRealtime();
    }
}
