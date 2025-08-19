package X;

import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.gamecp.cloudgame_impl.provider.CloudGameInternalDataProvider;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1240, reason: invalid class name */
/* loaded from: classes35.dex */
public final class AnonymousClass1240 {
    public static boolean LIZ(CloudGameInternalDataProvider cloudGameInternalDataProvider) {
        Integer numLJIL;
        Intrinsics.checkNotNullParameter(cloudGameInternalDataProvider, "<this>");
        if ((Intrinsics.areEqual(cloudGameInternalDataProvider.r.LIZ(cloudGameInternalDataProvider, CloudGameInternalDataProvider.V[16]), Boolean.TRUE) && (numLJIL = cloudGameInternalDataProvider.LJIL()) != null && numLJIL.intValue() == 1) || new SettingKey<List<String>>() { // from class: X.0Fpt
            {
                new ArrayList();
                new ArrayList();
            }
        }.getValue().contains(cloudGameInternalDataProvider.LJI())) {
            return true;
        }
        return false;
    }
}
