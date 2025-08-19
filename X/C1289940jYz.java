package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.Display;
import android.view.WindowManager;
import androidx.fragment.app.Fragment;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.core.ActivityLifeObserver;
import com.bytedance.services.apm.api.IActivityLifeObserver;

/* renamed from: X.0jYz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1289940jYz {
    public static float LIZ;
    public static int LIZIZ;
    public static int LIZJ;
    public static boolean LIZLLL;
    public static int LJ;

    static {
        Context context = ApmContext.getContext();
        ActivityLifeObserver.getInstance().register(new IActivityLifeObserver() { // from class: X.0jYy
            @Override // com.bytedance.services.apm.api.IActivityLifeObserver
            public final void onActivityCreated(Activity activity, Bundle bundle) {
            }

            @Override // com.bytedance.services.apm.api.IActivityLifeObserver
            public final void onActivityPause(Activity activity) {
            }

            @Override // com.bytedance.services.apm.api.IActivityLifeObserver
            public final void onActivityResume(Activity activity) {
            }

            @Override // com.bytedance.services.apm.api.IActivityLifeObserver
            public final void onActivityStarted(Activity activity) {
            }

            @Override // com.bytedance.services.apm.api.IActivityLifeObserver
            public final void onBackground(Activity activity) {
            }

            @Override // com.bytedance.services.apm.api.IActivityLifeObserver
            public final void onChange(Activity activity, Fragment fragment) {
            }

            @Override // com.bytedance.services.apm.api.IActivityLifeObserver
            public final void onFront(Activity activity) {
                boolean z;
                float refreshRate = activity.getWindowManager().getDefaultDisplay().getRefreshRate();
                C1289940jYz.LIZ(refreshRate);
                if (ApmContext.supportMultiFrameRate()) {
                    int iLIZ = C1289940jYz.LIZ(refreshRate);
                    C1289940jYz.LIZIZ = iLIZ;
                    if (iLIZ == C1289940jYz.LIZJ) {
                        z = true;
                    } else {
                        z = false;
                    }
                    C1289940jYz.LIZLLL = z;
                    C1289940jYz.LIZ = 1000.0f / iLIZ;
                }
            }
        });
        boolean z = true;
        float f = 0.0f;
        if (ApmContext.supportMultiFrameRate() && context != null) {
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            float refreshRate = defaultDisplay.getRefreshRate();
            for (Display.Mode mode : defaultDisplay.getSupportedModes()) {
                float refreshRate2 = mode.getRefreshRate();
                if (refreshRate2 > f) {
                    f = refreshRate2;
                }
            }
            LIZIZ = LIZ(refreshRate);
            int iLIZ = LIZ(f);
            LIZJ = iLIZ;
            int i = LIZIZ;
            if (i != iLIZ) {
                z = false;
            }
            LIZLLL = z;
            LIZ = 1000.0f / i;
            return;
        }
        LIZJ = 60;
        LIZIZ = 60;
        LIZLLL = true;
        LIZ = 1000.0f / 60;
        LJ = 60;
        if (context != null) {
            Display defaultDisplay2 = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            LIZ(defaultDisplay2.getRefreshRate());
            for (Display.Mode mode2 : defaultDisplay2.getSupportedModes()) {
                float refreshRate3 = mode2.getRefreshRate();
                if (refreshRate3 > f) {
                    f = refreshRate3;
                }
            }
            LJ = LIZ(f);
        }
    }

    public static int LIZ(float f) {
        if (Math.abs(f - 60.0f) < 5.1f) {
            return 60;
        }
        if (Math.abs(f - 90.0f) < 5.1f) {
            return 90;
        }
        if (Math.abs(f - 120.0f) < 5.1f) {
            return 120;
        }
        return (int) f;
    }
}
