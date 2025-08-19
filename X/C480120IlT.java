package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IlT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C480120IlT {
    public final C480130IlU LIZ;

    public final String LIZ() {
        boolean z;
        String str;
        C480130IlU c480130IlU = this.LIZ;
        if (c480130IlU.LIZ.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            str = "aid is empty!";
        } else if (c480130IlU.LIZIZ.length() == 0) {
            str = "appid is empty!";
        } else {
            if (c480130IlU.LIZJ.length() != 0) {
                return null;
            }
            str = "auditurl is empty!";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("postJson->");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public C480120IlT(C480130IlU postData) {
        Intrinsics.checkNotNullParameter(postData, "postData");
        this.LIZ = postData;
    }
}
