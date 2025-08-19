package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.02iI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C704702iI {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZ(String methodName, String prefix) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("com.bytedance.xbridge.cn.gen.");
        String str = String.format("%s_Creator_%s", Arrays.copyOf(new Object[]{prefix, StringsKt__StringsJVMKt.replace$default(methodName, ".", "_", false, 4, (Object) null)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }
}
