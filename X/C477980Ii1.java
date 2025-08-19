package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ii1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C477980Ii1 {
    public final C477990Ii2 LIZ;

    public final String LIZ() {
        boolean z;
        String str;
        C477990Ii2 c477990Ii2 = this.LIZ;
        if (c477990Ii2.LIZ.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            str = "sharechannel is empty!";
        } else if (c477990Ii2.LIZIZ.length() == 0) {
            str = "token is empty!";
        } else {
            if (c477990Ii2.LIZJ.length() != 0) {
                return null;
            }
            str = "path is empty!";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("postJson->");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public C477980Ii1(C477990Ii2 postData) {
        Intrinsics.checkNotNullParameter(postData, "postData");
        this.LIZ = postData;
    }
}
