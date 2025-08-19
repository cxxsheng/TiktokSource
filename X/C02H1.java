package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.02H1, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02H1 {
    public final String LIZ;
    public final List<C2376871HuM> LIZIZ;

    public final String toString() {
        return LIZ();
    }

    public final String LIZ() {
        if (((ArrayList) this.LIZIZ).isEmpty()) {
            return this.LIZ;
        }
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            C2376871HuM c2376871HuM = (C2376871HuM) it.next();
            String str = this.LIZ;
            String str2 = c2376871HuM.a;
            Intrinsics.checkNotNullExpressionValue(str2, "getName(...)");
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) str2, false, 2, (Object) null)) {
                it.remove();
            }
        }
        String strLIZIZ = C603502Gw.LIZIZ(this.LIZIZ, "UTF-8");
        if (this.LIZ.length() == 0) {
            Intrinsics.checkNotNull(strLIZIZ);
            return strLIZIZ;
        }
        if (StringsKt__StringsKt.indexOf$default((CharSequence) this.LIZ, '?', 0, false, 6, (Object) null) >= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ);
            sb.append('&');
            sb.append(strLIZIZ);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LIZ);
        sb2.append('?');
        sb2.append(strLIZIZ);
        return StringBuilderCache.release(sb2);
    }

    public C02H1(String mUrl) {
        Intrinsics.checkNotNullParameter(mUrl, "mUrl");
        this.LIZ = mUrl;
        this.LIZIZ = new ArrayList();
    }
}
