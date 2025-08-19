package X;

import com.ss.android.ttvecamera.cameraalgorithm.TEOneKeyProcessParams;

/* renamed from: X.0Ofj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C629440Ofj extends AbstractC629150OfG {
    public boolean LIZ = false;
    public boolean LIZIZ = false;
    public boolean LIZJ = false;
    public boolean LIZLLL = true;
    public boolean LJ = false;
    public boolean LJFF = true;
    public boolean LJI = true;
    public boolean LJII = false;
    public boolean LJIIIIZZ = false;
    public final int LJIIIZ = 3;
    public int LJIIJ = 0;
    public int LJIIJJI = 0;
    public int LJIIL = 0;
    public String LJIILIIL = "luma_trigger_float=37.8 & over_trigger_float=1 & under_trigger_float=16";

    @Override // X.AbstractC629150OfG
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public final TEOneKeyProcessParams LIZ() {
        TEOneKeyProcessParams tEOneKeyProcessParams = new TEOneKeyProcessParams();
        tEOneKeyProcessParams.enableHDR = this.LIZ;
        tEOneKeyProcessParams.enableDenoise = this.LIZIZ;
        tEOneKeyProcessParams.enableAfs = this.LIZJ;
        tEOneKeyProcessParams.enableHdrV2 = this.LIZLLL;
        tEOneKeyProcessParams.enableAsyncProcess = this.LJ;
        tEOneKeyProcessParams.enableDayScene = this.LJFF;
        tEOneKeyProcessParams.enableNightScene = this.LJI;
        tEOneKeyProcessParams.algParams = this.LJIILIIL;
        tEOneKeyProcessParams.isFirstFrame = this.LJII;
        tEOneKeyProcessParams.enableAlgoConfig = this.LJIIIIZZ;
        tEOneKeyProcessParams.cvdetectFrames = this.LJIIIZ;
        tEOneKeyProcessParams.iso = this.LJIIJ;
        tEOneKeyProcessParams.maxIso = this.LJIIJJI;
        tEOneKeyProcessParams.minIso = this.LJIIL;
        return tEOneKeyProcessParams;
    }
}
