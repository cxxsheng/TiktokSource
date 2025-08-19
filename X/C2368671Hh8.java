package X;

import com.lynx.component.svg.parser.PreserveAspectRatio;
import com.lynx.component.svg.parser.SVG;

/* renamed from: X.1Hh8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public /* synthetic */ class C2368671Hh8 {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;
    public static final /* synthetic */ int[] LIZJ;

    static {
        int[] iArr = new int[SVG.Style.LineJoin.values().length];
        LIZJ = iArr;
        try {
            iArr[SVG.Style.LineJoin.Miter.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            LIZJ[SVG.Style.LineJoin.Round.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            LIZJ[SVG.Style.LineJoin.Bevel.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        int[] iArr2 = new int[SVG.Style.LineCap.values().length];
        LIZIZ = iArr2;
        try {
            iArr2[SVG.Style.LineCap.Butt.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            LIZIZ[SVG.Style.LineCap.Round.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            LIZIZ[SVG.Style.LineCap.Square.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
        int[] iArr3 = new int[PreserveAspectRatio.Alignment.values().length];
        LIZ = iArr3;
        try {
            iArr3[PreserveAspectRatio.Alignment.xMidYMin.ordinal()] = 1;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            LIZ[PreserveAspectRatio.Alignment.xMidYMid.ordinal()] = 2;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            LIZ[PreserveAspectRatio.Alignment.xMidYMax.ordinal()] = 3;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            LIZ[PreserveAspectRatio.Alignment.xMaxYMin.ordinal()] = 4;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            LIZ[PreserveAspectRatio.Alignment.xMaxYMid.ordinal()] = 5;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            LIZ[PreserveAspectRatio.Alignment.xMaxYMax.ordinal()] = 6;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            LIZ[PreserveAspectRatio.Alignment.xMinYMid.ordinal()] = 7;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            LIZ[PreserveAspectRatio.Alignment.xMinYMax.ordinal()] = 8;
        } catch (NoSuchFieldError unused14) {
        }
    }
}
