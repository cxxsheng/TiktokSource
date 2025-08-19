package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rT6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1593810rT6 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(InterfaceC1593430rSU uiContext) {
        Intrinsics.checkNotNullParameter(uiContext, "uiContext");
        int interactLayerHeight = uiContext.getInteractLayerHeight();
        int videoBottom = uiContext.getVideoBottom();
        if (videoBottom < (interactLayerHeight * 0.2d) + ((C1621630sBy.LJJI() / 4.0d) * 3) && uiContext.isPortraitView() && videoBottom > 0) {
            return true;
        }
        return false;
    }
}
