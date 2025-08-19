package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.158b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C205122158b {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("condition check error for ");
        sb.append(info);
        IMLog.i("LivePushTracer", StringBuilderCache.release(sb));
    }
}
