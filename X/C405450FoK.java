package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FoK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405450FoK {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tag);
        sb.append(' ');
        sb.append(msg);
        CrashlyticsWrapper.log(i, "TEEN_PLUGIN", StringBuilderCache.release(sb));
    }
}
