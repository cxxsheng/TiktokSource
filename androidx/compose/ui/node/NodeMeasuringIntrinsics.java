package androidx.compose.ui.node;

import X.C0F11;
import X.C0F42;
import X.C0F4Z;
import X.C388130F3o;
import X.C391760FHn;
import X.InterfaceC391830FHu;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* loaded from: classes54.dex */
public final class NodeMeasuringIntrinsics {

    public enum IntrinsicMinMax {
        Min,
        Max
    }

    public enum IntrinsicWidthHeight {
        Width,
        Height
    }

    public static int LIZ(InterfaceC391830FHu interfaceC391830FHu, C0F11 c0f11, C0F4Z c0f4z, int i) {
        return interfaceC391830FHu.LIZ(new C388130F3o(c0f11, c0f11.getLayoutDirection()), new C391760FHn(c0f4z, IntrinsicMinMax.Max, IntrinsicWidthHeight.Height), C0F42.LIZ(0, i, 0, UserPublishActiveness.INVALID_VALUE)).getHeight();
    }

    public static int LIZIZ(InterfaceC391830FHu interfaceC391830FHu, C0F11 c0f11, C0F4Z c0f4z, int i) {
        return interfaceC391830FHu.LIZ(new C388130F3o(c0f11, c0f11.getLayoutDirection()), new C391760FHn(c0f4z, IntrinsicMinMax.Max, IntrinsicWidthHeight.Width), C0F42.LIZ(0, UserPublishActiveness.INVALID_VALUE, 0, i)).getWidth();
    }

    public static int LIZJ(InterfaceC391830FHu interfaceC391830FHu, C0F11 c0f11, C0F4Z c0f4z, int i) {
        return interfaceC391830FHu.LIZ(new C388130F3o(c0f11, c0f11.getLayoutDirection()), new C391760FHn(c0f4z, IntrinsicMinMax.Min, IntrinsicWidthHeight.Height), C0F42.LIZ(0, i, 0, UserPublishActiveness.INVALID_VALUE)).getHeight();
    }

    public static int LIZLLL(InterfaceC391830FHu interfaceC391830FHu, C0F11 c0f11, C0F4Z c0f4z, int i) {
        return interfaceC391830FHu.LIZ(new C388130F3o(c0f11, c0f11.getLayoutDirection()), new C391760FHn(c0f4z, IntrinsicMinMax.Min, IntrinsicWidthHeight.Width), C0F42.LIZ(0, UserPublishActiveness.INVALID_VALUE, 0, i)).getWidth();
    }
}
