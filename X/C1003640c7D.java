package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0c7D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1003640c7D {
    public final String LIZ(C1003660c7F c1003660c7F) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c1003660c7F.LIZ);
        sb.append(';');
        sb.append(c1003660c7F.LIZIZ);
        sb.append(';');
        sb.append(c1003660c7F.LIZJ);
        sb.append(';');
        sb.append(c1003660c7F.LIZLLL);
        sb.append(';');
        sb.append(c1003660c7F.LJ);
        return StringBuilderCache.release(sb);
    }

    public final C1003660c7F LIZIZ(String str) {
        if (str != null && str.length() != 0) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new char[]{';'}, false, 0, 6, (Object) null);
            if (listSplit$default.size() < 5) {
                return new C1003660c7F(0);
            }
            return new C1003660c7F((String) listSplit$default.get(0), (String) listSplit$default.get(1), (String) listSplit$default.get(2), (String) listSplit$default.get(3), (String) listSplit$default.get(4));
        }
        return new C1003660c7F(0);
    }
}
