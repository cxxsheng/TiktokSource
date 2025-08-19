package X;

import com.bytedance.android.live.recharge.panel.RechargeBizScene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17iu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21149717iu {
    public static final RechargeBizScene LIZ(C21155217jn entranceParams) {
        Intrinsics.checkNotNullParameter(entranceParams, "entranceParams");
        int i = C21149317iq.LIZ[C21160317kc.LJFF(C21163017l3.LIZIZ()).LJJIIJ(entranceParams).ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                return RechargeBizScene.SCENE_NORMAL;
            }
            return RechargeBizScene.SCENE_FANS_NOPASSWORD;
        }
        return RechargeBizScene.SCENE_PK_NOPASSWORD;
    }
}
