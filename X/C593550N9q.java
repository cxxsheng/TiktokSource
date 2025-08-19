package X;

import com.bytedance.ies.abmock.ABManager;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N9q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C593550N9q {
    public static final void LIZ(Map<String, Object> mutableMap) {
        Intrinsics.checkNotNullParameter(mutableMap, "mutableMap");
        if (C593560N9r.LIZ == null) {
            C593560N9r.LIZ = Integer.valueOf(ABManager.getInstance().getIntValue(true, "ec_mall_legou_na_header_card", 31744, 0));
        }
        Integer num = C593560N9r.LIZ;
        if (num != null && num.intValue() == 1) {
            mutableMap.put("is_na_header_card", 1);
        }
    }
}
