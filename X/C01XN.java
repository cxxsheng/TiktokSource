package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.01XN, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01XN {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str) {
        if (str == null || !C01XM.LIZ(str)) {
            return str;
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"."}, false, 0, 6, (Object) null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append((String) listSplit$default.get(0));
        sb.append('.');
        sb.append((String) listSplit$default.get(1));
        return StringBuilderCache.release(sb);
    }
}
