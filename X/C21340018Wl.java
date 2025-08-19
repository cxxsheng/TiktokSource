package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;

/* renamed from: X.18Wl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21340018Wl {
    public static volatile C21340018Wl LIZJ;
    public volatile C18YD LIZ;
    public long LIZIZ;

    public static C21340018Wl LIZIZ() {
        if (LIZJ == null) {
            synchronized (C21340018Wl.class) {
                if (LIZJ == null) {
                    LIZJ = new C21340018Wl();
                }
            }
        }
        return LIZJ;
    }

    public final C18YD LIZ() {
        if (Math.abs(System.currentTimeMillis() - this.LIZIZ) <= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            return this.LIZ;
        }
        this.LIZ = null;
        return null;
    }
}
