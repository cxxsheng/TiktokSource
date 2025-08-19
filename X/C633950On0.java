package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0On0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C633950On0 {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean LIZ() {
        String str;
        String str2 = this.LIZ;
        if (str2 == null || StringsKt__StringsKt.isBlank(str2) || (str = this.LIZIZ) == null || StringsKt__StringsKt.isBlank(str)) {
            return false;
        }
        return true;
    }

    public C633950On0(String str) {
        List listSplit$default;
        if (str != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new char[]{'.'}, false, 0, 6, (Object) null)) != null) {
            if (listSplit$default.size() == 2) {
                this.LIZ = (String) listSplit$default.get(0);
                this.LIZIZ = (String) listSplit$default.get(1);
            } else {
                if (listSplit$default.size() != 3) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append((String) listSplit$default.get(0));
                sb.append('.');
                sb.append((String) listSplit$default.get(1));
                this.LIZ = StringBuilderCache.release(sb);
                this.LIZIZ = String.valueOf(listSplit$default.get(2));
            }
        }
    }
}
