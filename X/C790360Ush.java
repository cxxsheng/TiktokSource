package X;

import android.net.Uri;
import com.bytedance.android.anniex.utils.UrlExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ush, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C790360Ush {
    public static final Pair<String, String> LIZ(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        try {
            Uri uri = Uri.parse(string);
            if (!Intrinsics.areEqual(uri.getScheme(), "http") && !Intrinsics.areEqual(uri.getScheme(), "https")) {
                Uri uri2 = Uri.parse(UrlExtKt.getSubUrl(uri));
                if (uri2.getHost() != null && uri2.getPath() != null) {
                    return TuplesKt.to(uri2.getHost(), uri2.getPath());
                }
                return null;
            }
            if (uri.getHost() != null && uri.getPath() != null) {
                return TuplesKt.to(uri.getHost(), uri.getPath());
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann1.sce.ut.UrlUtilsKt", "getSceneHostAndPath", "java/lang/Exception", ProfileManager.VERSION);
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getSceneHostAndPath error: ");
            sb.append(e.getMessage());
            hybridLogger.e("UrlUsageTracker", StringBuilderCache.release(sb), null, null);
            return null;
        }
    }
}
