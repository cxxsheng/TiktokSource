package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ib6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C473690Ib6 {
    public final C473680Ib5 LIZ;

    public final String LIZ() {
        boolean z;
        String str;
        C473680Ib5 c473680Ib5 = this.LIZ;
        if (c473680Ib5.LIZ.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            str = "taskId is empty!";
        } else if (c473680Ib5.LIZIZ.length() == 0) {
            str = "caseId is empty!";
        } else if (c473680Ib5.LIZJ.length() == 0) {
            str = "executionId is empty!";
        } else {
            if (c473680Ib5.LIZLLL.length() != 0) {
                return null;
            }
            str = "mpCaseId is empty!";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("postJson->");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public C473690Ib6(C473680Ib5 postData) {
        Intrinsics.checkNotNullParameter(postData, "postData");
        this.LIZ = postData;
    }
}
