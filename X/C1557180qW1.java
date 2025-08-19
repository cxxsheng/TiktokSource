package X;

import android.text.TextUtils;
import java.util.List;

/* renamed from: X.0qW1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1557180qW1 {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ = null;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public List<String> LJI;
    public long LJII;
    public InterfaceC900103Wy LJIIIIZZ;
    public InterfaceC1557240qW7 LJIIIZ;
    public InterfaceC1557250qW8 LJIIJ;
    public InterfaceC1274130j9U LJIIJJI;

    public final String LIZ() {
        InterfaceC1557240qW7 interfaceC1557240qW7;
        if (TextUtils.isEmpty(this.LIZJ) && (interfaceC1557240qW7 = this.LJIIIZ) != null) {
            this.LIZJ = interfaceC1557240qW7.deviceId();
        }
        return this.LIZJ;
    }

    public C1557180qW1(C1557190qW2 c1557190qW2) {
        this.LJII = 1000L;
        this.LIZ = c1557190qW2.LIZ;
        this.LIZIZ = c1557190qW2.LIZIZ;
        this.LIZLLL = c1557190qW2.LIZJ;
        this.LJ = c1557190qW2.LIZLLL;
        LIZIZ(c1557190qW2.LJ);
        this.LJI = null;
        this.LJII = 1000L;
        this.LJIIIIZZ = c1557190qW2.LJII;
        this.LJIIIZ = c1557190qW2.LJIIIIZZ;
        this.LJIIJJI = c1557190qW2.LJFF;
        this.LJIIJ = c1557190qW2.LJI;
    }

    public final void LIZIZ(String str) {
        if (!TextUtils.isEmpty(str) && str.length() > 0 && str.endsWith("/")) {
            str = str.substring(0, str.length() - 1);
        }
        this.LJFF = str;
    }
}
