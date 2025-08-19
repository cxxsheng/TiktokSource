package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lzg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C565370Lzg {
    public static C565360Lzf LIZ(Map params) {
        long jLongValue;
        int iIntValue;
        Integer num;
        Long l;
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params.get("play_duration");
        if ((obj instanceof Long) && (l = (Long) obj) != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        Object obj2 = params.get("loop_status");
        if ((obj2 instanceof Integer) && (num = (Integer) obj2) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        return new C565360Lzf(jLongValue, iIntValue);
    }
}
