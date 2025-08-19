package X;

import com.bytedance.ilasdk.jni.Asset;
import com.bytedance.ilasdk.jni.ScanResult;
import com.bytedance.ilasdk.jni.StringIntMap;
import com.bytedance.ilasdk.jni.StringVector;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QYm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public class C676450QYm implements InterfaceC676470QYo {
    public InterfaceC676470QYo LIZ;

    @Override // X.InterfaceC676470QYo
    public void LIZ() {
        InterfaceC676470QYo interfaceC676470QYo = this.LIZ;
        if (interfaceC676470QYo != null) {
            interfaceC676470QYo.LIZ();
        }
    }

    @Override // X.InterfaceC676470QYo
    public void LIZJ() {
        InterfaceC676470QYo interfaceC676470QYo = this.LIZ;
        if (interfaceC676470QYo != null) {
            interfaceC676470QYo.LIZJ();
        }
    }

    @Override // X.InterfaceC676470QYo
    public void LIZLLL() {
        InterfaceC676470QYo interfaceC676470QYo = this.LIZ;
        if (interfaceC676470QYo != null) {
            interfaceC676470QYo.LIZLLL();
        }
    }

    @Override // X.InterfaceC676470QYo
    public void LJFF() {
        InterfaceC676470QYo interfaceC676470QYo = this.LIZ;
        if (interfaceC676470QYo != null) {
            interfaceC676470QYo.LJFF();
        }
    }

    public C676450QYm(InterfaceC676470QYo interfaceC676470QYo) {
        this.LIZ = interfaceC676470QYo;
    }

    @Override // X.InterfaceC676470QYo
    public void LIZIZ(int i, StringVector result, StringIntMap failed) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(failed, "failed");
        InterfaceC676470QYo interfaceC676470QYo = this.LIZ;
        if (interfaceC676470QYo != null) {
            interfaceC676470QYo.LIZIZ(i, result, failed);
        }
        this.LIZ = null;
    }

    @Override // X.InterfaceC676470QYo
    public void LJ(int i, int i2, int i3, Asset asset, ScanResult scanResult, boolean z, boolean z2) {
        InterfaceC676470QYo interfaceC676470QYo = this.LIZ;
        if (interfaceC676470QYo != null) {
            interfaceC676470QYo.LJ(i, i2, i3, asset, scanResult, z, z2);
        }
    }
}
