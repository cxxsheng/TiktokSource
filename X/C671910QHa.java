package X;

import com.bytedance.android.live.gift.IGiftService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QHa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C671910QHa {
    public static final void LIZ(String scene, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        InterfaceC671950QHe interfaceC671950QHe = new InterfaceC671950QHe() { // from class: X.0QHc
            @Override // X.InterfaceC671950QHe
            public final void onMessageReceived(int i, long j, long j2, String str) {
            }
        };
        InterfaceC907490Zc8 interfaceC907490Zc8 = new InterfaceC907490Zc8() { // from class: X.0QHb
            @Override // X.InterfaceC907490Zc8
            public final void onResult(int i) {
            }
        };
        C0QGH giftRenderFilterWrapper = ((IGiftService) C1486800ogV.LIZ(IGiftService.class)).getGiftRenderFilterWrapper();
        if (giftRenderFilterWrapper != null) {
            giftRenderFilterWrapper.LJII(z2, interfaceC671950QHe, interfaceC907490Zc8, z, scene, z3);
        }
        if (!z2 && giftRenderFilterWrapper != null && giftRenderFilterWrapper.LJIIJ(z)) {
            giftRenderFilterWrapper.LJIIIZ(scene, false, z, z3);
        }
    }
}
