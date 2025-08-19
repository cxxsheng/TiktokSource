package X;

import com.facebook.common.internal.Closeables;
import com.facebook.common.internal.Preconditions;
import com.facebook.imagepipeline.image.EncodedImage;
import java.io.IOException;

/* renamed from: X.0z7Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1887980z7Z {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public final InterfaceC1889000z9D LJ;

    public int getBestScanEndOffset() {
        return this.LIZLLL;
    }

    public int getBestScanNumber() {
        return this.LIZJ;
    }

    public C1887980z7Z(InterfaceC1889000z9D interfaceC1889000z9D) {
        Preconditions.checkNotNull(interfaceC1889000z9D);
        this.LJ = interfaceC1889000z9D;
        this.LIZ = 0;
        this.LIZJ = -1;
    }

    public boolean parseMoreData(EncodedImage encodedImage) {
        if (this.LIZ == -1 || encodedImage.getSize() <= this.LIZIZ) {
            return false;
        }
        C1888000z7b c1888000z7b = new C1888000z7b(encodedImage.getInputStream(), this.LJ.get(16384), this.LJ);
        try {
            try {
                C1887990z7a.LIZ(c1888000z7b, this.LIZIZ);
                return LIZ(c1888000z7b);
            } catch (IOException e) {
                C1785210wRo.LIZIZ(e);
                throw null;
            }
        } finally {
            Closeables.closeQuietly(c1888000z7b);
        }
    }

    public final boolean LIZ(C1888000z7b c1888000z7b) throws Throwable {
        int i;
        int i2;
        int i3 = this.LIZJ;
        while (this.LIZ != -1 && (i2 = c1888000z7b.read()) != -1) {
            try {
                int i4 = this.LIZIZ + 1;
                this.LIZIZ = i4;
                switch (this.LIZ) {
                    case 0:
                    case 4:
                    case 6:
                        if (i4 == 13) {
                            if (i2 == 86) {
                                break;
                            } else {
                                this.LIZ = -1;
                                break;
                            }
                        } else if (i4 == 14) {
                            if (i2 == 80) {
                                break;
                            } else {
                                this.LIZ = -1;
                                break;
                            }
                        } else if (i4 == 15) {
                            if (i2 == 56) {
                                break;
                            } else {
                                this.LIZ = -1;
                                break;
                            }
                        } else if (i4 == 16) {
                            if (i2 == 88) {
                                break;
                            } else {
                                this.LIZ = -1;
                                break;
                            }
                        } else if (i4 == 21 && (i2 & 2) != 2) {
                            this.LIZ = -1;
                            break;
                        } else if (i2 != 65) {
                            break;
                        } else {
                            this.LIZ = 1;
                            break;
                        }
                        break;
                    case 1:
                        if (i2 == 78) {
                            this.LIZ = 2;
                            break;
                        } else {
                            this.LIZ = 0;
                            break;
                        }
                    case 2:
                        if (i2 == 73) {
                            this.LIZ = 3;
                            break;
                        } else if (i2 == 77) {
                            this.LIZ = 5;
                            break;
                        } else {
                            this.LIZ = 0;
                            break;
                        }
                    case 3:
                        if (i2 == 77) {
                            this.LIZ = 4;
                            break;
                        } else {
                            this.LIZ = 0;
                            break;
                        }
                    case 5:
                        if (i2 == 70) {
                            this.LIZ = 6;
                            this.LIZLLL = i4;
                            this.LIZJ++;
                            break;
                        } else {
                            this.LIZ = 0;
                            break;
                        }
                }
            } catch (IOException e) {
                C1785210wRo.LIZIZ(e);
                throw null;
            }
        }
        if (this.LIZ != -1 && (i = this.LIZJ) != i3 && i > 0) {
            return true;
        }
        return false;
    }
}
