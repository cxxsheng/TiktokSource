package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Xn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21342818Xn {
    public static final /* synthetic */ int LJI = 0;
    public final int LIZ;
    public final List<C21342518Xk> LIZIZ;
    public final List<C14OY> LIZJ;
    public final List<C21342218Xh> LIZLLL;
    public final List<C14OY> LJ;
    public final List<C18YJ> LJFF;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21342818Xn) {
            return CheckNpe.checkEqual(((C21342818Xn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SplashAdModuleInfo:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final boolean LIZIZ() {
        String strLJIJI;
        Iterator<C21342218Xh> it = this.LIZLLL.iterator();
        loop0: while (true) {
            boolean z = true;
            while (true) {
                String str = "";
                if (it.hasNext()) {
                    C21342218Xh next = it.next();
                    if (!z) {
                        break loop0;
                    }
                    String strLJIILLIIL = C21342318Xi.LJIILLIIL(next);
                    if (strLJIILLIIL != null) {
                        str = strLJIILLIIL;
                    }
                    if (str.length() <= 0 || !new File(str).exists()) {
                        z = false;
                    }
                } else if (z) {
                    Iterator<C21342518Xk> it2 = this.LIZIZ.iterator();
                    loop2: while (true) {
                        boolean z2 = true;
                        while (true) {
                            if (it2.hasNext()) {
                                C21342518Xk next2 = it2.next();
                                if (!z2) {
                                    break loop2;
                                }
                                if (next2.LJIIIZ) {
                                    strLJIJI = C21342318Xi.LJIIIIZZ(next2);
                                } else {
                                    strLJIJI = C21342318Xi.LJIJI(next2);
                                }
                                if (strLJIJI == null) {
                                    strLJIJI = "";
                                }
                                if (strLJIJI.length() <= 0 || !new File(strLJIJI).exists()) {
                                    z2 = false;
                                }
                            } else if (z2) {
                                int i = this.LIZ;
                                if (((i == 0 || i == 2 || i == 5 || i == 4 || i == 6) && this.LIZLLL.size() == this.LJ.size()) || ((this.LIZ == 1 && this.LIZIZ.size() == this.LIZJ.size()) || (!this.LJFF.isEmpty()))) {
                                    return true;
                                }
                                return false;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C21342818Xn(int i, List<? extends C21342518Xk> videoList, List<C14OY> videoExtraInfoList, List<? extends C21342218Xh> imageList, List<C14OY> imageExtraInfoList, List<C18YJ> titleList) {
        Intrinsics.checkNotNullParameter(videoList, "videoList");
        Intrinsics.checkNotNullParameter(videoExtraInfoList, "videoExtraInfoList");
        Intrinsics.checkNotNullParameter(imageList, "imageList");
        Intrinsics.checkNotNullParameter(imageExtraInfoList, "imageExtraInfoList");
        Intrinsics.checkNotNullParameter(titleList, "titleList");
        this.LIZ = i;
        this.LIZIZ = videoList;
        this.LIZJ = videoExtraInfoList;
        this.LIZLLL = imageList;
        this.LJ = imageExtraInfoList;
        this.LJFF = titleList;
    }
}
