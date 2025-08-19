package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13vp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20210613vp {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (str == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("msg = ");
            sb.append(msg);
            CrashlyticsWrapper.log(6, "ListenAweme", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("aid = ");
        sb2.append(str);
        sb2.append(", msg = ");
        sb2.append(msg);
        CrashlyticsWrapper.log(6, "ListenAweme", StringBuilderCache.release(sb2));
    }
}
