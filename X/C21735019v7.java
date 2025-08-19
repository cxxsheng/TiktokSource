package X;

import android.content.res.AssetManager;

/* renamed from: X.19v7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21735019v7 implements InterfaceC21735519vC {
    public InterfaceC21734419v1 LIZ;
    public InterfaceC21734119uy LIZIZ;
    public InterfaceC21735419vB LIZJ;

    public final void LIZJ(String str, Throwable th) {
        InterfaceC21734419v1 interfaceC21734419v1 = this.LIZ;
        if (interfaceC21734419v1 != null) {
            interfaceC21734419v1.LIZ(str, th);
        }
    }

    public final boolean LIZIZ(AssetManager assetManager, String str) {
        InterfaceC21734119uy interfaceC21734119uy = this.LIZIZ;
        if (interfaceC21734119uy != null && interfaceC21734119uy.LIZ(assetManager, str)) {
            return true;
        }
        return false;
    }
}
