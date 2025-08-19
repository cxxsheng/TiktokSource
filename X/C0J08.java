package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0J08, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J08 {
    public final C0J09 LIZ;

    public final String LIZ() {
        boolean z;
        String str;
        C0J09 c0j09 = this.LIZ;
        if (c0j09.LIZIZ.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            str = "schema is empty!";
        } else if (c0j09.LIZJ.length() == 0) {
            str = "bdpos is empty!";
        } else {
            if (c0j09.LIZLLL.length() != 0) {
                return null;
            }
            str = "bdpversion is empty!";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("postJson->");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public C0J08(C0J09 postData) {
        Intrinsics.checkNotNullParameter(postData, "postData");
        this.LIZ = postData;
    }
}
