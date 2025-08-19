package X;

import android.util.Pair;
import com.bytedance.applog.IBDAccountCallback;

/* renamed from: X.19jY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21663319jY implements InterfaceC21672719l4 {
    public final /* synthetic */ C21661919jK LIZ;

    @Override // X.InterfaceC21672719l4
    public final String LIZIZ() {
        return this.LIZ.LIZIZ.c.getDid();
    }

    @Override // X.InterfaceC21672719l4
    public final String LIZLLL() {
        return this.LIZ.LIZIZ.c.LJIIIIZZ;
    }

    @Override // X.InterfaceC21672719l4
    public final String LIZ() {
        IBDAccountCallback iBDAccountCallback = this.LIZ.LIZIZ.c.LJJJJZI;
        if (iBDAccountCallback != null) {
            Pair<Integer, Long> odinUserInfo = iBDAccountCallback.getOdinUserInfo();
            if (((Long) odinUserInfo.second).longValue() > 0) {
                return String.valueOf(odinUserInfo.first);
            }
            if (this.LIZ.LIZIZ.k.LIZLLL == 0) {
                return String.valueOf(this.LIZ.LIZIZ.k.LIZJ);
            }
            return null;
        }
        return null;
    }

    @Override // X.InterfaceC21672719l4
    public final String LIZJ() {
        IBDAccountCallback iBDAccountCallback = this.LIZ.LIZIZ.c.LJJJJZI;
        if (iBDAccountCallback != null) {
            Pair<Integer, Long> odinUserInfo = iBDAccountCallback.getOdinUserInfo();
            if (((Long) odinUserInfo.second).longValue() > 0) {
                return String.valueOf(odinUserInfo.second);
            }
            if (this.LIZ.LIZIZ.k.LIZLLL == 0) {
                return String.valueOf(this.LIZ.LIZIZ.k.LIZIZ);
            }
            return null;
        }
        if (this.LIZ.LIZIZ.k.LIZ > 0) {
            return String.valueOf(this.LIZ.LIZIZ.k.LIZ);
        }
        return null;
    }

    public C21663319jY(C21661919jK c21661919jK) {
        this.LIZ = c21661919jK;
    }
}
