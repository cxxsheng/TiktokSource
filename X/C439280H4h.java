package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0H4h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C439280H4h {
    public static final String LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(StringsKt__StringsJVMKt.replace$default(str, ".", "_", false, 4, (Object) null));
        sb.append("_CukaieClosetFactory");
        return StringBuilderCache.release(sb);
    }
}
