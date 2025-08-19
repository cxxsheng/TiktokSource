package X;

import com.ss.android.portrait.api.IAppPortraitInitialize;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ml.feature.portrait.infra.AppPortraitInitializeImpl;

/* renamed from: X.12s8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19932912s8 {
    public static InterfaceC19929512ra LIZ;
    public static boolean LIZIZ;

    public static InterfaceC19929512ra LIZ() {
        IAppPortraitInitialize iAppPortraitInitializeLIZ;
        if (LIZ == null && !LIZIZ) {
            synchronized (C19932912s8.class) {
                if (!LIZIZ) {
                    LIZIZ = true;
                    Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAppPortraitInitialize.class, false);
                    if (serviceFromMap != null) {
                        iAppPortraitInitializeLIZ = (IAppPortraitInitialize) serviceFromMap;
                    } else {
                        iAppPortraitInitializeLIZ = AppPortraitInitializeImpl.LIZ();
                    }
                    if (iAppPortraitInitializeLIZ != null) {
                        iAppPortraitInitializeLIZ.tryInit();
                    }
                }
            }
        }
        return LIZ;
    }
}
