package X;

import android.content.Context;
import com.bytedance.lighten.core.config.ILightenConfigOutService;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.net.LightenConfigService;

/* renamed from: X.0zDh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1891780zDh {
    public static Context LIZ;

    public static Context LIZ() {
        ILightenConfigOutService iLightenConfigOutServiceLIZIZ;
        if (C1891750zDe.LIZ) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILightenConfigOutService.class, false);
            if (serviceFromMap != null) {
                iLightenConfigOutServiceLIZIZ = (ILightenConfigOutService) serviceFromMap;
            } else {
                iLightenConfigOutServiceLIZIZ = LightenConfigService.LIZIZ();
            }
            return iLightenConfigOutServiceLIZIZ.getContext();
        }
        return LIZ;
    }
}
