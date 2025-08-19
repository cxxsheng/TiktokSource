package X;

import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.xlive.XLivePlayerViewConfig;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS988S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aYk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C943830aYk {
    public XLivePlayerViewConfig LIZIZ;
    public InterfaceC943840aYl LIZJ;
    public boolean LJI;
    public boolean LJII;
    public int LJIIIZ;
    public boolean LJIIJ;
    public InterfaceC2386241IMp LJIIL;
    public HashMap<String, Object> LIZ = null;
    public String LIZLLL = "";
    public String LJ = "";
    public String LJFF = "";
    public String LJIIIIZZ = "";
    public String LJIIJJI = "";

    public final void LIZ(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LJ = value;
        XLivePlayerViewConfig xLivePlayerViewConfig = this.LIZIZ;
        if (xLivePlayerViewConfig != null) {
            xLivePlayerViewConfig.LIZIZ = value;
        }
    }

    public final void LIZIZ(C943850aYm c943850aYm) {
        this.LJIIL = c943850aYm;
        XLivePlayerViewConfig xLivePlayerViewConfig = this.LIZIZ;
        if (xLivePlayerViewConfig != null) {
            xLivePlayerViewConfig.LJI = new ALambdaS988S0100000_52(this, 69);
        }
    }

    public final void LJ(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZLLL = value;
        XLivePlayerViewConfig xLivePlayerViewConfig = this.LIZIZ;
        if (xLivePlayerViewConfig != null) {
            xLivePlayerViewConfig.LIZ = value;
        }
    }

    public final void LJI(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LJFF = value;
        XLivePlayerViewConfig xLivePlayerViewConfig = this.LIZIZ;
        if (xLivePlayerViewConfig != null) {
            xLivePlayerViewConfig.LIZJ = value;
        }
    }

    public final void LJII(boolean z) {
        this.LJII = z;
        XLivePlayerViewConfig xLivePlayerViewConfig = this.LIZIZ;
        if (xLivePlayerViewConfig != null) {
            xLivePlayerViewConfig.LJ = z;
        }
    }

    public final void LJIIIIZZ(boolean z) {
        this.LJI = z;
        XLivePlayerViewConfig xLivePlayerViewConfig = this.LIZIZ;
        if (xLivePlayerViewConfig != null) {
            xLivePlayerViewConfig.LIZLLL = z;
        }
    }

    public final void LJIIIZ(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LJIIIIZZ = value;
        XLivePlayerViewConfig xLivePlayerViewConfig = this.LIZIZ;
        if (xLivePlayerViewConfig != null) {
            xLivePlayerViewConfig.LJFF = value;
        }
    }

    public final void LIZLLL(String value) {
        ILivePlayerClient iLivePlayerClientLIZLLL;
        Intrinsics.checkNotNullParameter(value, "value");
        this.LJIIJJI = value;
        XLivePlayerViewConfig xLivePlayerViewConfig = this.LIZIZ;
        if (xLivePlayerViewConfig != null) {
            xLivePlayerViewConfig.LJIIIZ = value;
        }
        InterfaceC943840aYl interfaceC943840aYl = this.LIZJ;
        if (interfaceC943840aYl != null && (iLivePlayerClientLIZLLL = interfaceC943840aYl.LIZLLL()) != null) {
            iLivePlayerClientLIZLLL.switchResolution(value);
        }
    }

    public final void LJFF(int i) {
        this.LJIIIZ = i;
        if (i != 1) {
            if (i != 2) {
                XLivePlayerViewConfig xLivePlayerViewConfig = this.LIZIZ;
                if (xLivePlayerViewConfig != null) {
                    xLivePlayerViewConfig.LJII = 0;
                    return;
                }
                return;
            }
            XLivePlayerViewConfig xLivePlayerViewConfig2 = this.LIZIZ;
            if (xLivePlayerViewConfig2 == null) {
                return;
            }
            xLivePlayerViewConfig2.LJII = 2;
            return;
        }
        XLivePlayerViewConfig xLivePlayerViewConfig3 = this.LIZIZ;
        if (xLivePlayerViewConfig3 == null) {
            return;
        }
        xLivePlayerViewConfig3.LJII = 1;
    }

    public final void LIZJ(boolean z) {
        ILivePlayerClient iLivePlayerClientLIZLLL;
        ILivePlayerClient iLivePlayerClientLIZLLL2;
        this.LJIIJ = z;
        XLivePlayerViewConfig xLivePlayerViewConfig = this.LIZIZ;
        if (xLivePlayerViewConfig != null) {
            xLivePlayerViewConfig.LJIIIIZZ = z;
        }
        if (z) {
            InterfaceC943840aYl interfaceC943840aYl = this.LIZJ;
            if (interfaceC943840aYl != null && (iLivePlayerClientLIZLLL2 = interfaceC943840aYl.LIZLLL()) != null) {
                iLivePlayerClientLIZLLL2.mute();
                return;
            }
            return;
        }
        InterfaceC943840aYl interfaceC943840aYl2 = this.LIZJ;
        if (interfaceC943840aYl2 == null || (iLivePlayerClientLIZLLL = interfaceC943840aYl2.LIZLLL()) == null) {
            return;
        }
        iLivePlayerClientLIZLLL.unmute();
    }
}
