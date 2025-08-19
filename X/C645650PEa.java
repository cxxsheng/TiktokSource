package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PEa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C645650PEa {
    public static final void LIZ(String msg, String params) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(msg);
        sb.append(" invoke params: ");
        sb.append(params);
        C1EWE.LIZIZ(4, "AnnieXJSB", StringBuilderCache.release(sb));
    }
}
