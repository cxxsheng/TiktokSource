package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.095f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23568095f {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tag);
        sb.append(", ");
        sb.append(msg);
        RelationLog.i("NPP", StringBuilderCache.release(sb));
    }
}
