package X;

import com.ss.android.ugc.aweme.qrcode.experiment.ShootScanOtherEntrance;
import com.ss.android.ugc.aweme.qrcode.experiment.ShootScanOtherEntranceBlockList;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yzV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1882980yzV {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (((Boolean) ShootScanOtherEntrance.LIZ.getValue()).booleanValue()) {
            String[] strArr = ShootScanOtherEntranceBlockList.LIZ;
            if (!ArraysKt___ArraysKt.contains((String[]) ShootScanOtherEntranceBlockList.LIZIZ.getValue(), enterFrom)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
