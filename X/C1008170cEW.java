package X;

import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cEW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1008170cEW {
    public static final String LIZ(BaseDitoView view, String str, String str2) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (StringUtilKt.isNotNullOrEmpty(str) && StringUtilKt.isNotNullOrEmpty(str2)) {
            Intrinsics.checkNotNull(str);
            Intrinsics.checkNotNull(str2);
            return C1008860cFd.LIZ(view, str, str2, null);
        }
        return str;
    }
}
