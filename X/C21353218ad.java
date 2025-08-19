package X;

import com.ss.android.ad.splash.core.model.AlphaVideoInfo;
import com.ss.android.ad.splash.core.model.SplashAdLiveParam;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.18ad, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21353218ad implements InterfaceC21372518dk, InterfaceC21371018dV {
    public static final /* synthetic */ int LJIIJJI = 0;
    public final int LIZ;
    public final int LIZIZ;
    public final C21353318ae LIZJ;
    public final AlphaVideoInfo LIZLLL;
    public final int LJ;
    public final float LJFF;
    public final float LJI;
    public final AlphaVideoInfo LJII;
    public final long LJIIIIZZ;
    public final boolean LJIIIZ;
    public String LJIIJ = "";

    @Override // X.InterfaceC21371018dV
    public final List<C21342218Xh> LIZ() {
        return null;
    }

    @Override // X.InterfaceC21371018dV
    public final List<C21342518Xk> getVideoInfoList() {
        return null;
    }

    @Override // X.InterfaceC21371018dV
    public final List<C20315714Um> LIZIZ() {
        C21353318ae c21353318ae = this.LIZJ;
        if (c21353318ae != null) {
            return c21353318ae.LIZ;
        }
        return null;
    }

    @Override // X.InterfaceC21371018dV
    public final List<C21342618Xl> LIZJ() {
        C21342618Xl c21342618XlLIZ;
        C21342618Xl c21342618XlLIZ2;
        ArrayList arrayList = new ArrayList();
        AlphaVideoInfo alphaVideoInfo = this.LIZLLL;
        if (alphaVideoInfo != null && (c21342618XlLIZ2 = alphaVideoInfo.LIZ()) != null) {
            arrayList.add(c21342618XlLIZ2);
        }
        AlphaVideoInfo alphaVideoInfo2 = this.LJII;
        if (alphaVideoInfo2 != null && (c21342618XlLIZ = alphaVideoInfo2.LIZ()) != null) {
            arrayList.add(c21342618XlLIZ);
        }
        return arrayList;
    }

    @Override // X.InterfaceC21372518dk
    public final void LIZLLL(SplashAdLiveParam splashAdLiveParam) {
        String strLIZ;
        List<C21353618ah> list;
        Object obj = null;
        if (splashAdLiveParam != null && (strLIZ = splashAdLiveParam.LIZ()) != null) {
            this.LJIIJ = strLIZ;
            AlphaVideoInfo alphaVideoInfo = this.LIZLLL;
            if (alphaVideoInfo != null && (list = alphaVideoInfo.LJI) != null) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((C21353618ah) next).LIZ == 1) {
                        obj = next;
                        break;
                    }
                }
                C21353618ah c21353618ah = (C21353618ah) obj;
                if (c21353618ah != null) {
                    c21353618ah.LIZLLL = strLIZ;
                }
            }
        }
    }

    public C21353218ad(int i, int i2, C21353318ae c21353318ae, AlphaVideoInfo alphaVideoInfo, int i3, float f, float f2, AlphaVideoInfo alphaVideoInfo2, long j, boolean z) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = c21353318ae;
        this.LIZLLL = alphaVideoInfo;
        this.LJ = i3;
        this.LJFF = f;
        this.LJI = f2;
        this.LJII = alphaVideoInfo2;
        this.LJIIIIZZ = j;
        this.LJIIIZ = z;
    }
}
