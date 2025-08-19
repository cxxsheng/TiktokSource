package com.bef.avatarsdk;

import X.C1766450vxY;
import java.util.Collections;

/* loaded from: classes8.dex */
public class AvatarEnv {
    public static boolean LIZ;

    public static native int nativeInitialize();

    static {
        C1766450vxY.LIZ(Collections.singletonList("effect"));
        LIZ();
    }

    public static void LIZ() {
        boolean z;
        if (!LIZ) {
            if (nativeInitialize() == 0) {
                z = true;
            } else {
                z = false;
            }
            LIZ = z;
        }
    }
}
