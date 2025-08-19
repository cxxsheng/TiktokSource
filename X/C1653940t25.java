package X;

import android.view.View;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("view_hw_layer_opt_ab")
/* renamed from: X.0t25, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1653940t25 {
    public static final C1653950t26 LIZ;

    static {
        C1653950t26 c1653950t26 = new C1653950t26();
        C1653950t26 c1653950t262 = (C1653950t26) ABManager.getInstance().getValueSafely(true, "view_hw_layer_opt_ab", 31744, C1653950t26.class, c1653950t26);
        if (c1653950t262 != null) {
            c1653950t26 = c1653950t262;
        }
        LIZ = c1653950t26;
    }

    @JvmStatic
    public static final boolean LIZJ() {
        C1653950t26 c1653950t26 = LIZ;
        if (c1653950t26.LIZJ() && c1653950t26.LIZLLL()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZLLL() {
        C1653950t26 c1653950t26 = LIZ;
        if (c1653950t26.LIZJ() && c1653950t26.LJ()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJ() {
        C1653950t26 c1653950t26 = LIZ;
        if (c1653950t26.LIZJ() && c1653950t26.LJFF()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void LIZ(View view) {
        if (!C358401Kp.LIZ() && view != null && 2 == view.getLayerType()) {
            view.setLayerType(0, null);
        }
    }

    @JvmStatic
    public static final void LIZIZ(View view) {
        if (!C358401Kp.LIZ() && view != null && 2 != view.getLayerType()) {
            view.setLayerType(2, null);
        }
    }
}
