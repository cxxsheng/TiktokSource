package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Eo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2126308Eo {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tag);
        sb.append(": ");
        sb.append(msg);
        ALog.e("dito_container", StringBuilderCache.release(sb));
    }
}
