package X;

import com.bytedance.android.live.revlink.api.ILinkService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16hC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20884316hC {
    public static final boolean LIZ() {
        return ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getPerfManager().LJFF();
    }

    public static final boolean LIZIZ() {
        Integer num = (Integer) ((InterfaceC1640850sgy) C658270Pl8.LIZ(InterfaceC1640850sgy.class)).Ve0(0);
        if (num == null || num.intValue() != 1) {
            return false;
        }
        return true;
    }

    public static final void LIZJ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getPerfManager().LIZJ(scene);
    }
}
