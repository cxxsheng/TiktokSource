package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0ITl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471300ITl {
    public static final String LIZ(String nodePath) {
        Intrinsics.checkNotNullParameter(nodePath, "nodePath");
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) nodePath, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
        if (listSplit$default.size() < 2) {
            return nodePath;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append((String) listSplit$default.get(0));
        sb.append(':');
        sb.append((String) listSplit$default.get(1));
        return StringBuilderCache.release(sb);
    }
}
