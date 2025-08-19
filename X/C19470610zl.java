package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.10zl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19470610zl {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZ(long j) {
        String str = C142J.LIZ;
        int i = C142J.LIZIZ;
        if (i < 0) {
            i = 99;
        }
        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "$", false, 2, (Object) null)) {
            if (j > i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i);
                sb.append('+');
                return StringsKt__StringsJVMKt.replace$default(str, "$", StringBuilderCache.release(sb), false, 4, (Object) null);
            }
            return StringsKt__StringsJVMKt.replace$default(str, "$", String.valueOf(j), false, 4, (Object) null);
        }
        return str;
    }
}
