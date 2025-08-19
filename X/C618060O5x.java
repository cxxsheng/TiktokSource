package X;

import O.O;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0O5x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C618060O5x {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        C616070NzG c616070NzG = C616070NzG.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getStackOffset failed since ");
        sb.append(e.getMessage());
        c616070NzG.LIZIZ(6, "LogUtils", StringBuilderCache.release(sb));
        C612330NtE c612330NtE = C612330NtE.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getStackOffset failed since ");
        sb2.append(e.getMessage());
        c612330NtE.LIZIZ(6, "LogUtils", StringBuilderCache.release(sb2));
    }

    public static String LIZ(StackTraceElement stackTraceElement) {
        String strSubstring = "";
        if (stackTraceElement == null) {
            return "";
        }
        new StringBuilder();
        String className = stackTraceElement.getClassName();
        if (className != null) {
            strSubstring = className.substring(StringsKt__StringsKt.lastIndexOf$default((CharSequence) className, ".", 0, false, 6, (Object) null) + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        String strC = O.C(strSubstring, ".", stackTraceElement.getMethodName(), "  (", stackTraceElement.getFileName(), Constants.COLON_SEPARATOR, Integer.valueOf(stackTraceElement.getLineNumber()), ")");
        Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
        return strC;
    }
}
