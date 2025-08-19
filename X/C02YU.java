package X;

import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.sdk.ECSdk;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02YU, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02YU {
    public static final <T extends C404280FmR> List<T> LIZ(List<? extends T> list) {
        Object value;
        Object value2;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                C404280FmR c404280FmR = (C404280FmR) obj;
                Boolean boolLIZLLL = c404280FmR.LIZLLL();
                if (Intrinsics.areEqual(boolLIZLLL, Boolean.TRUE)) {
                    String strLIZIZ = c404280FmR.LIZIZ();
                    if (strLIZIZ != null && strLIZIZ.length() != 0) {
                        String strLIZIZ2 = c404280FmR.LIZIZ();
                        Object hostSettings = 0;
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue(strLIZIZ2, hostSettings, false)) == null) {
                                value2 = hostSettings;
                            }
                            hostSettings = OptSettingManager.getHostSettings(strLIZIZ2, value2, hostSettings);
                        } else {
                            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue(strLIZIZ2, hostSettings, false)) != null) {
                                hostSettings = value;
                            }
                        }
                        if (((Number) hostSettings).intValue() == 1) {
                            arrayList.add(obj);
                        }
                    }
                } else if (Intrinsics.areEqual(boolLIZLLL, Boolean.FALSE)) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return null;
    }
}
