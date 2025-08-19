package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18d8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21368718d8 implements InterfaceC21371018dV {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final C21342218Xh LIZLLL;
    public final C21342218Xh LJ;
    public final C21342218Xh LJFF;
    public final C21342218Xh LJI;
    public String LJII;

    @Override // X.InterfaceC21371018dV
    public final List<C20315714Um> LIZIZ() {
        return null;
    }

    @Override // X.InterfaceC21371018dV
    public final List<C21342618Xl> LIZJ() {
        return null;
    }

    @Override // X.InterfaceC21371018dV
    public final List<C21342518Xk> getVideoInfoList() {
        return null;
    }

    @Override // X.InterfaceC21371018dV
    public final List<C21342218Xh> LIZ() {
        ArrayList arrayList = new ArrayList();
        C21342218Xh c21342218Xh = this.LJI;
        if (c21342218Xh != null) {
            arrayList.add(c21342218Xh);
        }
        C21342218Xh c21342218Xh2 = this.LJFF;
        if (c21342218Xh2 != null) {
            arrayList.add(c21342218Xh2);
        }
        C21342218Xh c21342218Xh3 = this.LJ;
        if (c21342218Xh3 != null) {
            arrayList.add(c21342218Xh3);
        }
        C21342218Xh c21342218Xh4 = this.LIZLLL;
        if (c21342218Xh4 != null) {
            arrayList.add(c21342218Xh4);
        }
        return arrayList;
    }

    public C21368718d8(int i, int i2, String showText, C21342218Xh c21342218Xh, C21342218Xh c21342218Xh2, C21342218Xh c21342218Xh3, C21342218Xh c21342218Xh4) {
        Intrinsics.checkNotNullParameter(showText, "showText");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = showText;
        this.LIZLLL = c21342218Xh;
        this.LJ = c21342218Xh2;
        this.LJFF = c21342218Xh3;
        this.LJI = c21342218Xh4;
    }
}
