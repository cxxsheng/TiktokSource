package X;

import com.bytedance.android.live.gift.GiftType;
import java.util.HashMap;

/* renamed from: X.0ZcD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C907540ZcD {
    public InterfaceC20989816yD LIZ;
    public boolean LIZIZ;
    public InterfaceC671950QHe LIZJ;

    public static C0QHB LIZ() {
        C907560ZcF c907560ZcFLIZ = C907560ZcF.LIZ();
        return (C0QHB) ((HashMap) c907560ZcFLIZ.LIZ).get(GiftType.STICKER_GIFT);
    }

    public final boolean LIZIZ() {
        boolean z;
        InterfaceC907550ZcE interfaceC907550ZcELJIJ;
        InterfaceC907550ZcE interfaceC907550ZcELJIJ2;
        InterfaceC20989816yD interfaceC20989816yD = this.LIZ;
        if (interfaceC20989816yD != null && (interfaceC907550ZcELJIJ2 = interfaceC20989816yD.LJIJ()) != null && interfaceC907550ZcELJIJ2.getStatus() == 1) {
            z = true;
        } else {
            z = false;
        }
        String.valueOf(z);
        InterfaceC20989816yD interfaceC20989816yD2 = this.LIZ;
        if (interfaceC20989816yD2 != null && (interfaceC907550ZcELJIJ = interfaceC20989816yD2.LJIJ()) != null && interfaceC907550ZcELJIJ.getStatus() == 1) {
            return true;
        }
        return false;
    }
}
