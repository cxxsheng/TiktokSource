package X;

import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.data.EntranceInfoReportConfig;
import com.bytedance.android.ec.core.data.EntranceInfoWriteConfig;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D2A, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D2A {
    public static EntranceInfoWriteConfig LIZ;
    public static EntranceInfoReportConfig LIZIZ;

    public static boolean LIZ() {
        return Intrinsics.areEqual(LIZJ().getEnable(), Boolean.TRUE);
    }

    public static EntranceInfoWriteConfig LIZJ() {
        if (LIZ == null) {
            LIZ = ECSettingKeys.getENTRANCE_INFO_CHECK_CONFIG();
        }
        EntranceInfoWriteConfig entranceInfoWriteConfig = LIZ;
        if (entranceInfoWriteConfig == null) {
            return new EntranceInfoWriteConfig(null, null, Boolean.FALSE, null, null);
        }
        return entranceInfoWriteConfig;
    }

    public static boolean LIZIZ() {
        HashSet<String> whiteList;
        Integer enable = ECSettingKeys.getENTRANCE_INFO_WHITE_LIST().getEnable();
        if (enable == null || enable.intValue() != 1 || (whiteList = ECSettingKeys.getENTRANCE_INFO_WHITE_LIST().getWhiteList()) == null || whiteList.isEmpty()) {
            return false;
        }
        return true;
    }
}
