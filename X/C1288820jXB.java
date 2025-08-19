package X;

import android.content.Context;
import android.os.Build;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.sysoptimizer.JemallocAllocatorOptimizer;
import com.bytedance.sysoptimizer.JemallocSettingResult;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jXB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1288820jXB {
    public static final int LIZ = Build.VERSION.SDK_INT;
    public static int LIZIZ = Integer.MIN_VALUE;
    public static int LIZJ = Integer.MIN_VALUE;
    public static int LIZLLL = Integer.MIN_VALUE;
    public static int LJ = Integer.MIN_VALUE;

    public static void LIZ(int i, int i2, int i3, int i4, String scene) {
        boolean z;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!C01C4.LIZ.contains(scene)) {
            return;
        }
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        int i5 = LIZ;
        if (29 <= i5 && i5 < 34) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (i != Integer.MIN_VALUE) {
                JemallocSettingResult jemallocSettingResultDoJemallocArenasDirtyDecayMs = JemallocAllocatorOptimizer.doJemallocArenasDirtyDecayMs(applicationContext, i);
                if (LIZIZ == Integer.MIN_VALUE) {
                    String rawValue = jemallocSettingResultDoJemallocArenasDirtyDecayMs.rawValue;
                    Intrinsics.checkNotNullExpressionValue(rawValue, "rawValue");
                    LIZIZ = Integer.parseInt(rawValue);
                }
            }
            if (i2 != Integer.MIN_VALUE) {
                JemallocSettingResult jemallocSettingResultDoJemallocArenasMuzzyDecayMs = JemallocAllocatorOptimizer.doJemallocArenasMuzzyDecayMs(applicationContext, i2);
                if (LIZJ == Integer.MIN_VALUE) {
                    String rawValue2 = jemallocSettingResultDoJemallocArenasMuzzyDecayMs.rawValue;
                    Intrinsics.checkNotNullExpressionValue(rawValue2, "rawValue");
                    LIZJ = Integer.parseInt(rawValue2);
                }
            }
        }
        if (23 <= i5 && i5 < 29) {
            if (i3 != Integer.MIN_VALUE) {
                JemallocSettingResult jemallocSettingResultDoJemallocArenasLgDirtyMult = JemallocAllocatorOptimizer.doJemallocArenasLgDirtyMult(applicationContext, i3);
                if (LIZLLL == Integer.MIN_VALUE) {
                    String rawValue3 = jemallocSettingResultDoJemallocArenasLgDirtyMult.rawValue;
                    Intrinsics.checkNotNullExpressionValue(rawValue3, "rawValue");
                    LIZLLL = Integer.parseInt(rawValue3);
                }
            }
            if (24 <= i5 && i5 < 29 && i4 != Integer.MIN_VALUE) {
                JemallocSettingResult jemallocSettingResultDoJemallocArenasDecayTime = JemallocAllocatorOptimizer.doJemallocArenasDecayTime(applicationContext, i4);
                if (LJ == Integer.MIN_VALUE) {
                    String rawValue4 = jemallocSettingResultDoJemallocArenasDecayTime.rawValue;
                    Intrinsics.checkNotNullExpressionValue(rawValue4, "rawValue");
                    LJ = Integer.parseInt(rawValue4);
                }
            }
        }
    }
}
