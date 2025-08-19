package X;

import android.graphics.Bitmap;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.experiment.FeedVerticalColouringExperiment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Hhz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2369201Hhz {
    public final Bitmap LIZ;
    public final InterfaceC2369211Hi0 LIZIZ;
    public final InterfaceC2369181Hhx LIZJ;

    public final Bitmap LIZ() {
        int width = this.LIZ.getWidth() * this.LIZ.getHeight();
        int[] iArr = new int[width];
        Bitmap bitmap = this.LIZ;
        int i = 0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixels(bitmap, iArr, 0, bitmap.getWidth(), 0, 0, this.LIZ.getWidth(), this.LIZ.getHeight());
        int iLIZJ = this.LIZIZ.LIZJ();
        for (int i2 = 0; i2 < width; i2++) {
            if (i2 % this.LIZ.getWidth() == 0) {
                iLIZJ = this.LIZIZ.LIZ(this.LIZJ.LIZ(this.LIZIZ.LIZIZ(i)));
                i++;
            }
            iArr[i2] = (iLIZJ << 24) | (iArr[i2] & ViewCompat.MEASURED_SIZE_MASK);
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iArr, this.LIZ.getWidth(), this.LIZ.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public C2369201Hhz(Bitmap sourceImg, final int i, final int i2, boolean z, int i3) {
        InterfaceC2369211Hi0 interfaceC2369211Hi0;
        InterfaceC2369181Hhx interfaceC2369181Hhx;
        i = (i3 & 2) != 0 ? 0 : i;
        i2 = (i3 & 4) != 0 ? sourceImg.getHeight() : i2;
        Intrinsics.checkNotNullParameter(sourceImg, "sourceImg");
        this.LIZ = sourceImg;
        if (z) {
            interfaceC2369211Hi0 = new InterfaceC2369211Hi0(i, i2) { // from class: X.1Hi2
                public final int LIZ;
                public final double LIZIZ;

                @Override // X.InterfaceC2369211Hi0
                public final int LIZ(double d) {
                    double d2 = 255;
                    return (int) (d2 - (d * d2));
                }

                @Override // X.InterfaceC2369211Hi0
                public final int LIZJ() {
                    return 255;
                }

                @Override // X.InterfaceC2369211Hi0
                public final double LIZIZ(int i4) {
                    if (i4 <= this.LIZ) {
                        return 0.0d;
                    }
                    return (i4 - r0) / this.LIZIZ;
                }

                {
                    this.LIZ = i;
                    this.LIZIZ = i2 - i;
                }
            };
        } else {
            interfaceC2369211Hi0 = new InterfaceC2369211Hi0(i, i2) { // from class: X.1Hi3
                public final int LIZ;
                public final int LIZIZ;
                public final double LIZJ;

                @Override // X.InterfaceC2369211Hi0
                public final int LIZ(double d) {
                    return (int) (d * 255);
                }

                @Override // X.InterfaceC2369211Hi0
                public final int LIZJ() {
                    return 0;
                }

                @Override // X.InterfaceC2369211Hi0
                public final double LIZIZ(int i4) {
                    if (i4 >= this.LIZIZ) {
                        return 1.0d;
                    }
                    return (i4 - this.LIZ) / this.LIZJ;
                }

                {
                    this.LIZ = i;
                    this.LIZIZ = i2;
                    this.LIZJ = i2 - i;
                }
            };
        }
        this.LIZIZ = interfaceC2369211Hi0;
        int verticalTransparencyType = FeedVerticalColouringExperiment.LIZ().getVerticalTransparencyType();
        if (verticalTransparencyType != 1) {
            if (verticalTransparencyType != 2) {
                if (verticalTransparencyType != 3) {
                    interfaceC2369181Hhx = new InterfaceC2369181Hhx() { // from class: X.1Hhw
                        @Override // X.InterfaceC2369181Hhx
                        public final double LIZ(double d) {
                            if (d >= 1.0d) {
                                return 1.0d;
                            }
                            if (d <= 0.0d) {
                                return 0.0d;
                            }
                            return (Math.cos((d + 1) * 3.141592653589793d) / 2.0d) + 0.5d;
                        }
                    };
                } else {
                    interfaceC2369181Hhx = new InterfaceC2369181Hhx() { // from class: X.1Hi1
                        @Override // X.InterfaceC2369181Hhx
                        public final double LIZ(double d) {
                            return d;
                        }
                    };
                }
            } else {
                interfaceC2369181Hhx = new InterfaceC2369181Hhx() { // from class: X.1Hhy
                    @Override // X.InterfaceC2369181Hhx
                    public final double LIZ(double d) {
                        if (d >= 1.0d) {
                            return 1.0d;
                        }
                        return Math.pow(d, 3.0d);
                    }
                };
            }
        } else {
            interfaceC2369181Hhx = new InterfaceC2369181Hhx() { // from class: X.1Hhw
                @Override // X.InterfaceC2369181Hhx
                public final double LIZ(double d) {
                    if (d >= 1.0d) {
                        return 1.0d;
                    }
                    if (d <= 0.0d) {
                        return 0.0d;
                    }
                    return (Math.cos((d + 1) * 3.141592653589793d) / 2.0d) + 0.5d;
                }
            };
        }
        this.LIZJ = interfaceC2369181Hhx;
    }
}
