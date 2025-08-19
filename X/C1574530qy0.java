package X;

import java.io.File;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qy0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1574530qy0 extends AbstractC1574610qy8 {
    public final InterfaceC1574630qyA LIZIZ;

    @Override // X.AbstractC1574610qy8
    public final byte[] LIZIZ() {
        String str;
        String str2;
        String str3;
        InterfaceC1574630qyA interfaceC1574630qyA = this.LIZIZ;
        C1574520qxz c1574520qxz = this.LIZ;
        if (c1574520qxz != null) {
            str = c1574520qxz.LIZIZ;
            str2 = c1574520qxz.LJ;
            str3 = c1574520qxz.LJFF;
        } else {
            str = null;
            str2 = null;
            str3 = null;
        }
        File fileLIZIZ = interfaceC1574630qyA.LIZIZ(str, str2, str3);
        if (fileLIZIZ == null) {
            return null;
        }
        return FilesKt__FileReadWriteKt.readBytes(fileLIZIZ);
    }

    @Override // X.AbstractC1574610qy8
    public final boolean LIZ() {
        String str;
        String str2;
        String str3;
        C1574520qxz c1574520qxz = this.LIZ;
        String str4 = null;
        if (c1574520qxz != null) {
            str = c1574520qxz.LIZIZ;
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            return false;
        }
        InterfaceC1574630qyA interfaceC1574630qyA = this.LIZIZ;
        C1574520qxz c1574520qxz2 = this.LIZ;
        if (c1574520qxz2 != null) {
            str2 = c1574520qxz2.LIZIZ;
            str3 = c1574520qxz2.LJ;
            str4 = c1574520qxz2.LJFF;
        } else {
            str2 = null;
            str3 = null;
        }
        File fileLIZIZ = interfaceC1574630qyA.LIZIZ(str2, str3, str4);
        if (fileLIZIZ == null || !fileLIZIZ.exists()) {
            return false;
        }
        return true;
    }

    public C1574530qy0(InterfaceC1574630qyA resourceLoader) {
        Intrinsics.checkNotNullParameter(resourceLoader, "resourceLoader");
        this.LIZIZ = resourceLoader;
    }

    @Override // X.AbstractC1574610qy8
    public final void LIZJ(byte[] bArr) {
        String str;
        C1791940wcf<String, byte[]> c1791940wcf = C1574590qy6.LIZ;
        C1574520qxz c1574520qxz = this.LIZ;
        if (c1574520qxz != null) {
            str = c1574520qxz.LIZIZ;
        } else {
            str = null;
        }
        C1574590qy6.LIZ(str, bArr);
    }
}
