package X;

import com.bytedance.android.live.base.model.ImageModel;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07XL, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07XL implements InterfaceC1920907Xo {
    public final ImageModel LIZIZ;
    public final Map<String, String> LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public InterfaceC1920907Xo LJFF;
    public final String LJI;
    public final int LJII;
    public final ImageModel LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final int LJIILIIL;
    public final boolean LJIILJJIL;
    public final int LJIILL;
    public final int LJIILLIIL;

    @Override // X.InterfaceC1920907Xo
    public final void LIZIZ() {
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
    public final int LJII() {
        return 0;
    }

    @Override // X.InterfaceC1920907Xo
    public final int LJIIIZ() {
        return 0;
    }

    @Override // X.InterfaceC1920907Xo
    public final int LJIIJ() {
        return 8;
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
        return 0;
    }

    @Override // X.InterfaceC1920907Xo
    public final int LJIILLIIL() {
        return 0;
    }

    @Override // X.InterfaceC1920907Xo
    public final String getSchema() {
        return "";
    }

    @Override // X.InterfaceC1920907Xo
    public final boolean LIZJ() {
        return this.LJIILJJIL;
    }

    @Override // X.InterfaceC1920907Xo
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC1920907Xo
    public final String LJI() {
        return this.LJIIL;
    }

    @Override // X.InterfaceC1920907Xo
    public final int LJIIIIZZ() {
        return this.LJIILIIL;
    }

    @Override // X.InterfaceC1920907Xo
    public final int LJIIJJI() {
        return this.LJIILLIIL;
    }

    @Override // X.InterfaceC1920907Xo
    public final ImageModel LJIIZILJ() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC1920907Xo
    public final ImageModel LJIJ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1920907Xo
    public final String LJIJI() {
        return this.LJIIJJI;
    }

    @Override // X.InterfaceC1920907Xo
    public final String getBgColor() {
        return this.LJIIIZ;
    }

    @Override // X.InterfaceC1920907Xo
    public final String getDescription() {
        return this.LJ;
    }

    @Override // X.InterfaceC1920907Xo
    public final Map<String, String> getLogParams() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1920907Xo
    public final int getPriority() {
        return this.LJIILL;
    }

    @Override // X.InterfaceC1920907Xo
    public final String getTextColor() {
        return this.LJIIJ;
    }

    @Override // X.InterfaceC1920907Xo
    public final int LIZ() {
        InterfaceC1920907Xo.LIZ.getClass();
        return 1;
    }

    @Override // X.InterfaceC1920907Xo
    public final InterfaceC1920907Xo LJIILIIL(C06B8 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C07XM) {
            return ((C07XM) event).LIZJ(this.LJFF);
        }
        if (event instanceof C06B7) {
            InterfaceC1920907Xo interfaceC1920907Xo = this.LJFF;
            if (interfaceC1920907Xo == null) {
                return new C1920107Xg();
            }
            return interfaceC1920907Xo;
        }
        if (!(event instanceof C07XE) && !(event instanceof C07XC) && !(event instanceof C07XD) && !(event instanceof C07XG) && !(event instanceof C07XF) && !(event instanceof C07XH) && !(event instanceof C07XJ) && !(event instanceof C07XI) && !(event instanceof C07XK) && !(event instanceof C07XQ) && !(event instanceof C2400491IrM) && !(event instanceof C07XS) && !(event instanceof C07XU) && !(event instanceof C07XW) && !(event instanceof C07XY)) {
            if ((event instanceof C07XR) || (event instanceof C2400481IrL) || (event instanceof C07XT) || (event instanceof C07XV) || (event instanceof C07XX) || (event instanceof C07XZ)) {
                C2400541IrR c2400541IrR = C2400541IrR.LIZ;
                InterfaceC1920907Xo interfaceC1920907Xo2 = C2400541IrR.LIZIZ.get(event.getClass());
                if (interfaceC1920907Xo2 == null) {
                    return this;
                }
                return interfaceC1920907Xo2;
            }
        } else {
            InterfaceC1920907Xo interfaceC1920907Xo3 = this.LJFF;
            if (interfaceC1920907Xo3 == null) {
                C2400541IrR c2400541IrR2 = C2400541IrR.LIZ;
                this.LJFF = C2400541IrR.LIZIZ.get(event.getClass());
            } else {
                this.LJFF = interfaceC1920907Xo3.LJIILIIL(event);
                return this;
            }
        }
        return this;
    }

    public C07XL(ImageModel imageModel, Map<String, String> map, String suggestId, String description, String entranceType, InterfaceC1920907Xo interfaceC1920907Xo, String schemaUrl, int i, ImageModel imageModel2, String bgColor, String textColor, String frameBegin, String frameEnd, int i2) {
        Intrinsics.checkNotNullParameter(suggestId, "suggestId");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(entranceType, "entranceType");
        Intrinsics.checkNotNullParameter(schemaUrl, "schemaUrl");
        Intrinsics.checkNotNullParameter(bgColor, "bgColor");
        Intrinsics.checkNotNullParameter(textColor, "textColor");
        Intrinsics.checkNotNullParameter(frameBegin, "frameBegin");
        Intrinsics.checkNotNullParameter(frameEnd, "frameEnd");
        this.LIZIZ = imageModel;
        this.LIZJ = map;
        this.LIZLLL = suggestId;
        this.LJ = description;
        this.LJFF = interfaceC1920907Xo;
        this.LJI = schemaUrl;
        this.LJII = i;
        this.LJIIIIZZ = imageModel2;
        this.LJIIIZ = bgColor;
        this.LJIIJ = textColor;
        this.LJIIJJI = frameBegin;
        this.LJIIL = frameEnd;
        this.LJIILIIL = i2;
        this.LJIILJJIL = true;
        C2400541IrR c2400541IrR = C2400541IrR.LIZ;
        this.LJIILL = C2400541IrR.LIZLLL;
        this.LJIILLIIL = 1;
    }
}
