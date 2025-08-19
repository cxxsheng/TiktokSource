package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ie3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C475520Ie3 {
    public final C475530Ie4 LIZ;

    public final String LIZ() {
        boolean z;
        String str;
        C475530Ie4 c475530Ie4 = this.LIZ;
        if (c475530Ie4.LIZ.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            str = "mpid is empty!";
        } else if (c475530Ie4.LIZIZ.length() == 0) {
            str = "appid is empty!";
        } else if (c475530Ie4.LIZJ.length() == 0) {
            str = "appversion is empty!";
        } else if (c475530Ie4.LJ.length() == 0) {
            str = "mppageinfo is empty!";
        } else {
            if (c475530Ie4.LJI.length() != 0) {
                return null;
            }
            str = "mpschema is empty!";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("postJson->");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public C475520Ie3(C475530Ie4 postData) {
        Intrinsics.checkNotNullParameter(postData, "postData");
        this.LIZ = postData;
    }
}
