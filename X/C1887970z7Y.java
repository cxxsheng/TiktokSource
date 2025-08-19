package X;

import com.facebook.common.internal.Closeables;
import com.facebook.common.internal.Preconditions;
import com.facebook.imagepipeline.image.EncodedImage;
import java.io.IOException;

/* renamed from: X.0z7Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1887970z7Y {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public boolean LJI;
    public final InterfaceC1889000z9D LJII;

    public int getBestScanEndOffset() {
        return this.LJFF;
    }

    public int getBestScanNumber() {
        return this.LJ;
    }

    public boolean isEndMarkerRead() {
        return this.LJI;
    }

    public C1887970z7Y(InterfaceC1889000z9D interfaceC1889000z9D) {
        Preconditions.checkNotNull(interfaceC1889000z9D);
        this.LJII = interfaceC1889000z9D;
        this.LIZJ = 0;
        this.LIZIZ = 0;
        this.LIZLLL = 0;
        this.LJFF = 0;
        this.LJ = 0;
        this.LIZ = 0;
    }

    public boolean parseMoreData(EncodedImage encodedImage) {
        if (this.LIZ == 6 || encodedImage.getSize() <= this.LIZJ) {
            return false;
        }
        C1888000z7b c1888000z7b = new C1888000z7b(encodedImage.getInputStream(), this.LJII.get(16384), this.LJII);
        try {
            try {
                C1887990z7a.LIZ(c1888000z7b, this.LIZJ);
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
        int i2 = this.LJ;
        while (this.LIZ != 6 && (i = c1888000z7b.read()) != -1) {
            try {
                int i3 = this.LIZJ + 1;
                this.LIZJ = i3;
                if (this.LJI) {
                    this.LIZ = 6;
                    this.LJI = false;
                    return false;
                }
                int i4 = this.LIZ;
                if (i4 != 0) {
                    if (i4 != 1) {
                        if (i4 != 2) {
                            if (i4 != 3) {
                                if (i4 != 4) {
                                    if (i4 != 5) {
                                        Preconditions.checkState(false);
                                    } else {
                                        int i5 = ((this.LIZIZ << 8) + i) - 2;
                                        C1887990z7a.LIZ(c1888000z7b, i5);
                                        this.LIZJ += i5;
                                        this.LIZ = 2;
                                    }
                                } else {
                                    this.LIZ = 5;
                                }
                            } else if (i == 255) {
                                this.LIZ = 3;
                            } else if (i == 0) {
                                this.LIZ = 2;
                            } else if (i == 217) {
                                this.LJI = true;
                                int i6 = i3 - 2;
                                int i7 = this.LIZLLL;
                                if (i7 > 0) {
                                    this.LJFF = i6;
                                }
                                this.LIZLLL = i7 + 1;
                                this.LJ = i7;
                                this.LIZ = 2;
                            } else {
                                if (i != 218) {
                                    if (i == 1 || (i >= 208 && (i <= 215 || i == 217 || i == 216))) {
                                        this.LIZ = 2;
                                    }
                                } else {
                                    int i8 = i3 - 2;
                                    int i9 = this.LIZLLL;
                                    if (i9 > 0) {
                                        this.LJFF = i8;
                                    }
                                    this.LIZLLL = i9 + 1;
                                    this.LJ = i9;
                                }
                                this.LIZ = 4;
                            }
                        } else if (i == 255) {
                            this.LIZ = 3;
                        }
                    } else if (i == 216) {
                        this.LIZ = 2;
                    } else {
                        this.LIZ = 6;
                    }
                } else if (i == 255) {
                    this.LIZ = 1;
                } else {
                    this.LIZ = 6;
                }
                this.LIZIZ = i;
            } catch (IOException e) {
                C1785210wRo.LIZIZ(e);
                throw null;
            }
        }
        if (this.LIZ != 6 && this.LJ != i2) {
            return true;
        }
        return false;
    }
}
