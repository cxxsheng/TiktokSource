package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Igm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C477210Igm {
    public final C477220Ign LIZ;

    public final String LIZ() {
        boolean z;
        String str;
        C477220Ign c477220Ign = this.LIZ;
        if (c477220Ign.LIZ.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            str = "ttcode is empty!";
        } else if (c477220Ign.LIZIZ.length() == 0) {
            str = "capacityname is empty!";
        } else if (c477220Ign.LIZJ.length() == 0) {
            str = "awemeid is empty!";
        } else {
            if (c477220Ign.LIZLLL.length() != 0) {
                return null;
            }
            str = "stronglycheckbc is empty!";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("postJson->");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public C477210Igm(C477220Ign postData) {
        Intrinsics.checkNotNullParameter(postData, "postData");
        this.LIZ = postData;
    }
}
