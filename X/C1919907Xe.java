package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Xe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1919907Xe implements InterfaceC1920907Xo {
    public InterfaceC1920907Xo LIZIZ;
    public final int LIZJ;

    @Override // X.InterfaceC1920907Xo
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC1920907Xo
    public final boolean LIZJ() {
        return false;
    }

    @Override // X.InterfaceC1920907Xo
    public final int LJ() {
        return 8;
    }

    @Override // X.InterfaceC1920907Xo
    public final int LJFF() {
        return 8;
    }

    @Override // X.InterfaceC1920907Xo
    public final String LJI() {
        return "#00FFFFFF";
    }

    @Override // X.InterfaceC1920907Xo
    public final int LJII() {
        return 0;
    }

    @Override // X.InterfaceC1920907Xo
    public final int LJIIIIZZ() {
        return 4;
    }

    @Override // X.InterfaceC1920907Xo
    public final int LJIIJ() {
        return 0;
    }

    @Override // X.InterfaceC1920907Xo
    public final int LJIIJJI() {
        return 1;
    }

    @Override // X.InterfaceC1920907Xo
    public final String LJIIL() {
        return "";
    }

    @Override // X.InterfaceC1920907Xo
    public final Integer LJIILJJIL() {
        return null;
    }

    @Override // X.InterfaceC1920907Xo
    public final int LJIILL() {
        return 8;
    }

    @Override // X.InterfaceC1920907Xo
    public final int LJIILLIIL() {
        return 0;
    }

    @Override // X.InterfaceC1920907Xo
    public final ImageModel LJIIZILJ() {
        return null;
    }

    @Override // X.InterfaceC1920907Xo
    public final ImageModel LJIJ() {
        return null;
    }

    @Override // X.InterfaceC1920907Xo
    public final String LJIJI() {
        return "#80FFFFFF";
    }

    @Override // X.InterfaceC1920907Xo
    public final String getBgColor() {
        return "#3d000000";
    }

    @Override // X.InterfaceC1920907Xo
    public final String getDescription() {
        return "已开启声卡音质优化";
    }

    @Override // X.InterfaceC1920907Xo
    public final int getPriority() {
        return 0;
    }

    @Override // X.InterfaceC1920907Xo
    public final String getSchema() {
        return "";
    }

    @Override // X.InterfaceC1920907Xo
    public final String getTextColor() {
        return "#ffffff";
    }

    @Override // X.InterfaceC1920907Xo
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC1920907Xo
    public final int LJIIIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1920907Xo
    public final int LIZ() {
        InterfaceC1920907Xo.LIZ.getClass();
        return 1;
    }

    @Override // X.InterfaceC1920907Xo
    public final Map<String, String> getLogParams() {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("suggest_key", "sound_card"), TuplesKt.to("suggest_type", "optimize"));
    }

    public C1919907Xe(InterfaceC1920907Xo interfaceC1920907Xo) {
        this.LIZIZ = interfaceC1920907Xo;
        C2400541IrR c2400541IrR = C2400541IrR.LIZ;
        this.LIZJ = R.drawable.__res_0x7f0871ee;
    }

    @Override // X.InterfaceC1920907Xo
    public final InterfaceC1920907Xo LJIILIIL(C06B8 event) {
        InterfaceC1920907Xo interfaceC1920907XoLJIILIIL;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C07XM) {
            return ((C07XM) event).LIZJ(this);
        }
        if (event instanceof C1919507Xa) {
            InterfaceC1920907Xo interfaceC1920907Xo = this.LIZIZ;
            if (interfaceC1920907Xo == null) {
                return new C1920107Xg();
            }
            return interfaceC1920907Xo;
        }
        if (!(event instanceof C07XE) && !(event instanceof C07XC) && !(event instanceof C07XD) && !(event instanceof C07XG) && !(event instanceof C07XF) && !(event instanceof C07XH) && !(event instanceof C07XJ) && !(event instanceof C07XI) && !(event instanceof C07XK)) {
            if ((event instanceof C07XR) || (event instanceof C2400481IrL) || (event instanceof C07XT) || (event instanceof C07XV) || (event instanceof C07XX) || (event instanceof C07XZ)) {
                C2400541IrR c2400541IrR = C2400541IrR.LIZ;
                InterfaceC1920907Xo interfaceC1920907Xo2 = C2400541IrR.LIZIZ.get(event.getClass());
                if (interfaceC1920907Xo2 == null) {
                    return this;
                }
                return interfaceC1920907Xo2;
            }
        } else {
            InterfaceC1920907Xo interfaceC1920907Xo3 = this.LIZIZ;
            if (interfaceC1920907Xo3 != null) {
                interfaceC1920907XoLJIILIIL = interfaceC1920907Xo3.LJIILIIL(event);
            } else {
                interfaceC1920907XoLJIILIIL = null;
            }
            this.LIZIZ = interfaceC1920907XoLJIILIIL;
        }
        return this;
    }
}
