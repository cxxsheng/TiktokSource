package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jBH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1275240jBH {
    public final String LIZ;
    public int LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public InterfaceC1275300jBN<Number> LJ;
    public boolean LJFF;
    public boolean LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public volatile boolean LJIIJ;

    public void LIZ() {
        this.LJIIJ = false;
        if (!this.LJIIJ) {
            this.LJII = 0;
        }
        if (!this.LJIIJ) {
            this.LJIIIIZZ = 0;
        }
        if (!this.LJIIJ) {
            this.LJFF = true;
        }
        if (!this.LJIIJ) {
            this.LIZIZ = 0;
        }
        this.LIZJ = 0L;
        this.LIZLLL = 0L;
        if (!this.LJIIJ) {
            this.LJI = false;
        }
        C1275260jBJ value = C1275260jBJ.LIZ;
        Intrinsics.checkNotNullParameter(value, "value");
        if (!this.LJIIJ) {
            this.LJ = value;
        }
        if (!this.LJIIJ) {
            this.LJIIIZ = 0;
        }
    }

    public final String toString() {
        return "SBaseProbeEvent(probeName='" + this.LIZ + "', probeId=" + this.LIZIZ + ", probeBegin=" + this.LIZJ + ", probeEnd=" + this.LIZLLL + ", opertator=" + this.LJ + ", isNormalEvent=" + this.LJFF + ", extraInfo=null, isSlowEventCheck=" + this.LJI + ", terminalState=" + this.LJIIIIZZ + ", tempState=" + this.LJIIIZ + ", using=" + this.LJIIJ + ')';
    }

    public C1275240jBH(String probeName) {
        Intrinsics.checkNotNullParameter(probeName, "probeName");
        this.LIZ = probeName;
        this.LJ = C1275260jBJ.LIZ;
        this.LJFF = true;
        this.LJI = true;
    }
}
