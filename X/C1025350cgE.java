package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cgE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1025350cgE {
    public static boolean LIZ;
    public static final String LIZIZ = String.valueOf(AppContextManager.INSTANCE.getAppId());

    public static void LIZ(Object message) {
        Intrinsics.checkNotNullParameter(message, "message");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FamiliarPitayaCenter");
        sb.append("#onMessage: ");
        sb.append(message);
        CrashlyticsWrapper.log(4, "FamiliarPitayaCenter", StringBuilderCache.release(sb));
    }
}
