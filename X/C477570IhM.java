package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IhM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C477570IhM {
    public final C477580IhN LIZ;

    public final String LIZ() {
        boolean z;
        String str;
        C477580IhN c477580IhN = this.LIZ;
        if (c477580IhN.LIZ.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            str = "dataset is empty!";
        } else if (c477580IhN.LIZIZ.length() == 0) {
            str = "ttcode is empty!";
        } else if (c477580IhN.LIZJ.length() == 0) {
            str = "stronglycheckbc is empty!";
        } else {
            if (c477580IhN.LIZLLL.length() != 0) {
                return null;
            }
            str = "capacityname is empty!";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("postJson->");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public C477570IhM(C477580IhN postData) {
        Intrinsics.checkNotNullParameter(postData, "postData");
        this.LIZ = postData;
    }
}
