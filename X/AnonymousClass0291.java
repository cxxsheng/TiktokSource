package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0291, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0291 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final String str, final Function0 function0) {
        ThreadPoolHelper.getBackgroundExecutor().submit(new Runnable() { // from class: X.01i2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C13WO.LIZ("GReportV2------>" + str + ',' + function0.invoke());
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3(str, function0.invoke(), "com.ss.android.ugc.aweme.feed.cache.goldhouse.GReporterV2", "com.ss.android.ugc.aweme.feed.cache.goldhouse.GReporterV2$postEvent$2", "run", "()V", "0");
            }
        });
    }
}
