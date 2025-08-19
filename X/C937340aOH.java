package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IMiddlewareHostAction;

/* renamed from: X.0aOH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C937340aOH {
    public static void LIZ(int i, int i2) {
        if (C918000Zt5.LIZ.getValue().LIZ) {
            ((IMiddlewareHostAction) ServiceManager.getService(IMiddlewareHostAction.class)).startVBoost(i, i2);
        }
    }
}
