package X;

import com.bytedance.locallife.dito.utils.ApplicationUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BrU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C305490BrU {
    public static final int LIZ(Number number, boolean z) {
        if (Intrinsics.areEqual((Object) number, (Object) 0)) {
            return 0;
        }
        if (z) {
            return (int) ((number.floatValue() / ApplicationUtil.LIZ().getResources().getDisplayMetrics().density) + 0.5f);
        }
        return number.intValue();
    }
}
