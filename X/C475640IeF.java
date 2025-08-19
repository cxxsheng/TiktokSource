package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IeF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C475640IeF {
    public final C481270InK LIZ;
    public String LIZIZ;
    public String LIZJ;

    public final String LIZ() {
        boolean z;
        String str;
        C481270InK c481270InK = this.LIZ;
        if (c481270InK.LIZ.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            str = "mpid is empty!";
        } else if (c481270InK.LIZJ.length() == 0) {
            str = "deviceid is empty!";
        } else if (c481270InK.LIZLLL.length() == 0) {
            str = "osname is empty!";
        } else {
            if (c481270InK.LJ.length() != 0) {
                return null;
            }
            str = "resourceid is empty!";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("postJson->");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public C475640IeF(C481270InK postData) {
        Intrinsics.checkNotNullParameter(postData, "postData");
        this.LIZ = postData;
    }
}
