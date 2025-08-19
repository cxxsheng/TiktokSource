package X;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import com.bytedance.android.annie.service.appruntime.DegradeStatus;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oah, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class ComponentCallbacks2C1483200oah implements ComponentCallbacks2 {
    public static int b;
    public static final ComponentCallbacks2C1483200oah a = new ComponentCallbacks2C1483200oah();
    public static final Object c = new Object();

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        C1415780mpx.LIZ(DegradeStatus.lowMemory, 0, 6);
    }

    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        synchronized (c) {
            int i = b;
            if (i <= 0) {
                return;
            }
            int i2 = i - 1;
            b = i2;
            if (i2 == 0) {
                context.unregisterComponentCallbacks(this);
            }
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        if (i != 10) {
            if (i == 15) {
                C1415780mpx.LIZ(DegradeStatus.lowMemory, 0, 6);
            }
        } else {
            Boolean boolLIZ = AnnieConfigSettingKeys.ANNIE_LOW_MEMORY_USE_LEVEL_NORMAL.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ, "ANNIE_LOW_MEMORY_USE_LEVEL_NORMAL.value");
            if (!boolLIZ.booleanValue()) {
                return;
            }
            C1415780mpx.LIZ(DegradeStatus.lowMemory, 0, 6);
        }
    }
}
