package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YJ5, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YJ5 {
    public final Map<String, C0YJ9> LIZ = new HashMap();

    public final void LIZ(C898520Z6p patchData) {
        Intrinsics.checkNotNullParameter(patchData, "patchData");
        List<Aweme> list = patchData.LIZ;
        if (list != null) {
            for (Aweme aweme : list) {
                C0YJ9 c0yj9 = (C0YJ9) ((HashMap) this.LIZ).get(aweme.fp);
                if (c0yj9 != null) {
                    c0yj9.LLZILL(aweme);
                    ((HashMap) this.LIZ).remove(aweme.fp);
                }
            }
        }
    }
}
