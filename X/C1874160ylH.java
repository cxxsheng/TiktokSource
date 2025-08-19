package X;

import android.util.LruCache;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0ylH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1874160ylH implements InterfaceC1869930yeS {
    public static final C1874160ylH LIZ = new C1874160ylH();
    public static final LruCache<String, C1GIV> LIZIZ = new LruCache<>(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);

    @Override // X.InterfaceC1869930yeS
    public final C1GIV find(String expr) {
        Intrinsics.checkNotNullParameter(expr, "expr");
        return LIZIZ.get(StringsKt__StringsKt.trim((CharSequence) expr).toString());
    }

    @Override // X.InterfaceC1869930yeS
    public final void LIZ(String expr, C1GIV exprProgram) {
        Intrinsics.checkNotNullParameter(expr, "expr");
        Intrinsics.checkNotNullParameter(exprProgram, "exprProgram");
        LIZIZ.put(StringsKt__StringsKt.trim((CharSequence) expr).toString(), exprProgram);
    }
}
