package X;

import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.model.ECCacheMonitorStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CnU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C328490CnU {
    public static final C328490CnU LIZ = new C328490CnU();
    public static final ECCacheMonitorStruct LIZIZ = ECSettingKeys.getEC_GOODS_DETAIL_CACHE();

    public static boolean LIZ(Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return false;
        }
        return LIZIZ.getOptimizeOn();
    }
}
