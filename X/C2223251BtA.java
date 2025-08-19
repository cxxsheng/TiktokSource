package X;

import com.ttreader.tttext.dyreader.TTTextDefinition;

/* renamed from: X.1BtA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public /* synthetic */ class C2223251BtA {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;
    public static final /* synthetic */ int[] LIZJ;

    static {
        int[] iArr = new int[TTTextDefinition.PathType.values().length];
        LIZJ = iArr;
        try {
            iArr[TTTextDefinition.PathType.kLines.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            LIZJ[TTTextDefinition.PathType.kArc.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            LIZJ[TTTextDefinition.PathType.kBezier.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            LIZJ[TTTextDefinition.PathType.kMoveTo.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            LIZJ[TTTextDefinition.PathType.kMultiPath.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        int[] iArr2 = new int[TTTextDefinition.PaintOp.values().length];
        LIZIZ = iArr2;
        try {
            iArr2[TTTextDefinition.PaintOp.kFillStyle.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            LIZIZ[TTTextDefinition.PaintOp.kStrokeWidth.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            LIZIZ[TTTextDefinition.PaintOp.kColor.ordinal()] = 3;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            LIZIZ[TTTextDefinition.PaintOp.kTextSize.ordinal()] = 4;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            LIZIZ[TTTextDefinition.PaintOp.kBold.ordinal()] = 5;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            LIZIZ[TTTextDefinition.PaintOp.kItalic.ordinal()] = 6;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            LIZIZ[TTTextDefinition.PaintOp.kFont.ordinal()] = 7;
        } catch (NoSuchFieldError unused12) {
        }
        int[] iArr3 = new int[TTTextDefinition.CanvasOp.values().length];
        LIZ = iArr3;
        try {
            iArr3[TTTextDefinition.CanvasOp.kStartPaint.ordinal()] = 1;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            LIZ[TTTextDefinition.CanvasOp.kEndPaint.ordinal()] = 2;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            LIZ[TTTextDefinition.CanvasOp.kSave.ordinal()] = 3;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            LIZ[TTTextDefinition.CanvasOp.kRestore.ordinal()] = 4;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            LIZ[TTTextDefinition.CanvasOp.kClear.ordinal()] = 5;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            LIZ[TTTextDefinition.CanvasOp.kTranslate.ordinal()] = 6;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            LIZ[TTTextDefinition.CanvasOp.kScale.ordinal()] = 7;
        } catch (NoSuchFieldError unused19) {
        }
        try {
            LIZ[TTTextDefinition.CanvasOp.kRotate.ordinal()] = 8;
        } catch (NoSuchFieldError unused20) {
        }
        try {
            LIZ[TTTextDefinition.CanvasOp.kSkew.ordinal()] = 9;
        } catch (NoSuchFieldError unused21) {
        }
        try {
            LIZ[TTTextDefinition.CanvasOp.kClipRect.ordinal()] = 10;
        } catch (NoSuchFieldError unused22) {
        }
        try {
            LIZ[TTTextDefinition.CanvasOp.kClearRect.ordinal()] = 11;
        } catch (NoSuchFieldError unused23) {
        }
        try {
            LIZ[TTTextDefinition.CanvasOp.kFillRect.ordinal()] = 12;
        } catch (NoSuchFieldError unused24) {
        }
        try {
            LIZ[TTTextDefinition.CanvasOp.kDrawArc.ordinal()] = 13;
        } catch (NoSuchFieldError unused25) {
        }
        try {
            LIZ[TTTextDefinition.CanvasOp.kDrawLine.ordinal()] = 14;
        } catch (NoSuchFieldError unused26) {
        }
        try {
            LIZ[TTTextDefinition.CanvasOp.kDrawOval.ordinal()] = 15;
        } catch (NoSuchFieldError unused27) {
        }
        try {
            LIZ[TTTextDefinition.CanvasOp.kDrawPath.ordinal()] = 16;
        } catch (NoSuchFieldError unused28) {
        }
        try {
            LIZ[TTTextDefinition.CanvasOp.kDrawRect.ordinal()] = 17;
        } catch (NoSuchFieldError unused29) {
        }
        try {
            LIZ[TTTextDefinition.CanvasOp.kDrawText.ordinal()] = 18;
        } catch (NoSuchFieldError unused30) {
        }
        try {
            LIZ[TTTextDefinition.CanvasOp.kDrawArcTo.ordinal()] = 19;
        } catch (NoSuchFieldError unused31) {
        }
        try {
            LIZ[TTTextDefinition.CanvasOp.kDrawColor.ordinal()] = 20;
        } catch (NoSuchFieldError unused32) {
        }
        try {
            LIZ[TTTextDefinition.CanvasOp.kDrawImage.ordinal()] = 21;
        } catch (NoSuchFieldError unused33) {
        }
        try {
            LIZ[TTTextDefinition.CanvasOp.kDrawCircle.ordinal()] = 22;
        } catch (NoSuchFieldError unused34) {
        }
        try {
            LIZ[TTTextDefinition.CanvasOp.kDrawGlyphs.ordinal()] = 23;
        } catch (NoSuchFieldError unused35) {
        }
        try {
            LIZ[TTTextDefinition.CanvasOp.kDrawImageRect.ordinal()] = 24;
        } catch (NoSuchFieldError unused36) {
        }
        try {
            LIZ[TTTextDefinition.CanvasOp.kDrawRunDelegate.ordinal()] = 25;
        } catch (NoSuchFieldError unused37) {
        }
        try {
            LIZ[TTTextDefinition.CanvasOp.kDrawBackgroundDelegate.ordinal()] = 26;
        } catch (NoSuchFieldError unused38) {
        }
        try {
            LIZ[TTTextDefinition.CanvasOp.kDrawTexture.ordinal()] = 27;
        } catch (NoSuchFieldError unused39) {
        }
    }
}
