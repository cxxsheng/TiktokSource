package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uc5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C780060Uc5 {
    @JvmStatic
    public static final void LIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tag);
        sb.append(',');
        sb.append(msg);
        ALog.i("contacts_log", StringBuilderCache.release(sb));
    }
}
