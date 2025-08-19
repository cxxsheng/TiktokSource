package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.familiar.IAVInternalFamiliarUtilImpl;
import com.ss.android.ugc.aweme.port.internal.IAVInternalFamiliarUtil;

/* renamed from: X.0Qtu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C689190Qtu {
    public static final IAVInternalFamiliarUtil LIZ;

    static {
        IAVInternalFamiliarUtil iAVInternalFamiliarUtilLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAVInternalFamiliarUtil.class, false);
        if (serviceFromMap != null) {
            iAVInternalFamiliarUtilLIZIZ = (IAVInternalFamiliarUtil) serviceFromMap;
        } else {
            iAVInternalFamiliarUtilLIZIZ = IAVInternalFamiliarUtilImpl.LIZIZ();
        }
        LIZ = iAVInternalFamiliarUtilLIZIZ;
    }
}
