package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19MZ, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19MZ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aid = ");
        sb.append(str);
        sb.append(", msg = ");
        sb.append(msg);
        CrashlyticsWrapper.log(6, "GeneralVideoScaling", StringBuilderCache.release(sb));
    }
}
