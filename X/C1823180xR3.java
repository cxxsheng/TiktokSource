package X;

import com.bytedance.android.xr.fusion.resource.XrEffectResourceManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xR3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1823180xR3 {
    public final XrEffectResourceManager LIZ() {
        if (XrEffectResourceManager.LJFF == null) {
            synchronized (this) {
                if (XrEffectResourceManager.LJFF == null) {
                    XrEffectResourceManager.LJFF = new XrEffectResourceManager();
                }
            }
        }
        XrEffectResourceManager xrEffectResourceManager = XrEffectResourceManager.LJFF;
        Intrinsics.checkNotNull(xrEffectResourceManager);
        return xrEffectResourceManager;
    }
}
