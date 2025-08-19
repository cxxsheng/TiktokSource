package X;

import android.content.Context;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecordGray;
import com.ss.android.ugc.aweme.setting.ImBottomUiConfigConfig;
import com.ss.android.ugc.aweme.setting.ImEditPageBottomUiSettingExperiment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QeB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C679440QeB {
    public static final int LIZ(Context context) {
        int iIntValue;
        int iIntValue2;
        Intrinsics.checkNotNullParameter(context, "context");
        ImBottomUiConfigConfig data = ImEditPageBottomUiSettingExperiment.INSTANCE.getData();
        Integer noNavBottomSize = data.getNoNavBottomSize();
        if (noNavBottomSize != null) {
            iIntValue = noNavBottomSize.intValue();
        } else {
            iIntValue = 4;
        }
        int iLIZ = C739390Ssg.LIZ(iIntValue);
        Integer hasNavBottomSize = data.getHasNavBottomSize();
        if (hasNavBottomSize != null) {
            iIntValue2 = hasNavBottomSize.intValue();
        } else {
            iIntValue2 = 10;
        }
        int iLIZ2 = C739390Ssg.LIZ(iIntValue2);
        if (StudioCreateCameraSpecificationsRecordGray.LIZ() && !C2276541Dwv.LIZLLL(context)) {
            return iLIZ;
        }
        return iLIZ2;
    }
}
