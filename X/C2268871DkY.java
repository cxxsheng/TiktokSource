package X;

import com.bytedance.scene.Scene;

/* renamed from: X.1DkY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2268871DkY implements InterfaceC2268921Dkd<Scene> {
    public int LIZ;

    public C2268871DkY(int i) {
        this.LIZ = i;
    }

    @Override // X.InterfaceC2268921Dkd
    public final boolean LIZ(Scene scene) {
        int i = this.LIZ;
        if (i <= 0) {
            return false;
        }
        this.LIZ = i - 1;
        return true;
    }
}
