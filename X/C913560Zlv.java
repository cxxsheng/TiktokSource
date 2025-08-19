package X;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zlv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public class C913560Zlv extends AbstractC913620Zm1 {
    public static final int d;
    public static final int e;

    @Override // X.AbstractC913620Zm1
    public final boolean LJ() {
        return false;
    }

    @Override // X.AbstractC913620Zm1
    public final void LJI() {
        super.LJI();
    }

    @Override // X.AbstractC913620Zm1
    public final C913610Zm0 LIZIZ() {
        return new C913610Zm0(d, e);
    }

    static {
        C913510Zlq value = C911940ZjJ.LIZ.getValue();
        d = value.LJIJI();
        e = value.LJIJJ();
    }

    @Override // X.AbstractC913620Zm1
    public final InterfaceRunnableC436830Gxq LJFF(int i, Bitmap bitmap, C913630Zm2 callback, byte[] bArr) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        return new C913790ZmI(i, bitmap, callback, bArr);
    }
}
