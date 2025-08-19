package X;

import com.ss.ttvideoengine.IPreLoaderItemCallBackListener;
import java.util.Objects;

/* renamed from: X.13Rk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20052913Rk {
    public String LIZ;
    public String LIZIZ;
    public long LIZJ;
    public String LIZLLL;
    public IPreLoaderItemCallBackListener LJ;

    public int hashCode() {
        return Objects.hash(this.LIZ, this.LIZIZ, this.LJ);
    }

    public boolean equals(Object obj) {
        boolean z;
        if (obj == null) {
            return false;
        }
        if (super.equals(obj)) {
            return true;
        }
        if (!(obj instanceof C20052913Rk)) {
            return false;
        }
        C20052913Rk c20052913Rk = (C20052913Rk) obj;
        if (this.LIZJ == c20052913Rk.LIZJ && this.LIZ.equals(c20052913Rk.LIZ)) {
            z = true;
        } else {
            z = false;
        }
        IPreLoaderItemCallBackListener iPreLoaderItemCallBackListener = this.LJ;
        if (iPreLoaderItemCallBackListener == null) {
            if (c20052913Rk.LJ == null) {
                return z;
            }
        } else if (c20052913Rk.LJ != null) {
            if (!z) {
                return z;
            }
            if (iPreLoaderItemCallBackListener != c20052913Rk.LJ) {
                return false;
            }
            return true;
        }
        return false;
    }
}
