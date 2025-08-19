package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JV7, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JV7 {
    public final C0JV8 LIZ;

    public final String LIZ() {
        boolean z;
        String str;
        C0JV8 c0jv8 = this.LIZ;
        if (c0jv8.LIZ.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            str = "awemeid is empty!";
        } else if (c0jv8.LIZIZ.length() == 0) {
            str = "appid is empty!";
        } else if (c0jv8.LJ.length() == 0) {
            str = "stronglycheckbc is empty!";
        } else {
            if (c0jv8.LJFF.length() != 0) {
                return null;
            }
            str = "capacityname is empty!";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("postJson->");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public C0JV7(C0JV8 postData) {
        Intrinsics.checkNotNullParameter(postData, "postData");
        this.LIZ = postData;
    }
}
