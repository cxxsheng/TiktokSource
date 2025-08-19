package X;

import com.bytedance.android.live.uikit.base.LiveFlavorUtils;

/* renamed from: X.17nX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21178417nX {
    public static final boolean LIZ = LiveFlavorUtils.isDouyin;
    public static final boolean LIZIZ = LiveFlavorUtils.isDouyinOnly;
    public static final boolean LIZJ = LiveFlavorUtils.isDylite;

    public static final AbstractC21185717oi LIZ() {
        if (LIZIZ) {
            return C21188917pE.LIZ;
        }
        if (LIZJ) {
            return C21188717pC.LIZ;
        }
        return C21189117pG.LIZ;
    }
}
