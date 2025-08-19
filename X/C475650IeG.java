package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IeG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C475650IeG {
    public final C481260InJ LIZ;
    public String LIZIZ;
    public String LIZJ;

    public final String LIZ() {
        boolean z;
        String str;
        C481260InJ c481260InJ = this.LIZ;
        if (c481260InJ.LIZ.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            str = "mpid is empty!";
        } else if (c481260InJ.LIZJ.length() == 0) {
            str = "deviceid is empty!";
        } else {
            if (c481260InJ.LIZLLL.length() != 0) {
                return null;
            }
            str = "osname is empty!";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("postJson->");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public C475650IeG(C481260InJ postData) {
        Intrinsics.checkNotNullParameter(postData, "postData");
        this.LIZ = postData;
    }
}
