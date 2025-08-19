package X;

import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02eO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C680502eO {
    public static void LIZ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            TTNetInit.preconnectUrl(url);
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ECNetHelper");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("url preconnect success, url = ");
            sb.append(url);
            eCLoggerTag.i(StringBuilderCache.release(sb));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.ut.ecn4", "urpre17", "java/lang/Exception", ProfileManager.VERSION);
            ECLogService.ECLogger eCLoggerTag2 = ECLogService.INSTANCE.tag("ECNetHelper");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("url preconnect failed, exception = ");
            sb2.append(e);
            ILogger.DefaultImpls.e$default(eCLoggerTag2, StringBuilderCache.release(sb2), null, 2, null);
        }
    }
}
