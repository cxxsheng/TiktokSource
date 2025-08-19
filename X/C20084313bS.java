package X;

import java.util.Objects;

/* renamed from: X.13bS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final /* synthetic */ class C20084313bS {
    public static boolean LIZ(InterfaceC20089313cG interfaceC20089313cG, InterfaceC20089313cG interfaceC20089313cG2) {
        if (interfaceC20089313cG == interfaceC20089313cG2) {
            return true;
        }
        if (interfaceC20089313cG2 != null && interfaceC20089313cG.isPlayLoop() == interfaceC20089313cG2.isPlayLoop() && Objects.equals(interfaceC20089313cG.getPrepareKey(), interfaceC20089313cG2.getPrepareKey()) && Objects.equals(interfaceC20089313cG.getFirstFrameKey(), interfaceC20089313cG2.getFirstFrameKey())) {
            return true;
        }
        return false;
    }
}
