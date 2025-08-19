package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.02Hi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C604702Hi {
    public String LIZ;
    public final List<C2376871HuM> LIZIZ;

    public final String toString() {
        return LIZIZ();
    }

    public final String LIZIZ() {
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
                String strReplace = this.LIZ;
                String str3 = c2376871HuM.a;
                Intrinsics.checkNotNullExpressionValue(str3, "getName(...)");
                String str4 = c2376871HuM.b;
                if (!TextUtils.isEmpty(strReplace) && !TextUtils.isEmpty(str3)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('(');
                    sb.append(str3);
                    sb.append("=[^&]*)");
                    Regex regex = new Regex(StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str3);
                    sb2.append('=');
                    sb2.append(str4);
                    strReplace = regex.replace(strReplace, StringBuilderCache.release(sb2));
                }
                this.LIZ = strReplace;
                it.remove();
            }
        }
        String strLIZIZ = C603502Gw.LIZIZ(this.LIZIZ, "UTF-8");
        if (this.LIZ.length() == 0) {
            Intrinsics.checkNotNull(strLIZIZ);
            return strLIZIZ;
        }
        if (StringsKt__StringsKt.indexOf$default((CharSequence) this.LIZ, '?', 0, false, 6, (Object) null) >= 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(this.LIZ);
            sb3.append('&');
            sb3.append(strLIZIZ);
            return StringBuilderCache.release(sb3);
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(this.LIZ);
        sb4.append('?');
        sb4.append(strLIZIZ);
        return StringBuilderCache.release(sb4);
    }

    public C604702Hi(String mUrl) {
        Intrinsics.checkNotNullParameter(mUrl, "mUrl");
        this.LIZ = mUrl;
        this.LIZIZ = new ArrayList();
    }

    public final void LIZ(String str, String str2) {
        ((ArrayList) this.LIZIZ).add(new C2376871HuM(str, str2));
    }
}
