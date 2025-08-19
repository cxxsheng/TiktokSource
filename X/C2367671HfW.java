package X;

import com.airbnb.lottie.model.content.Mask;
import com.airbnb.lottie.model.layer.Layer;

/* renamed from: X.1HfW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public /* synthetic */ class C2367671HfW {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[Mask.MaskMode.values().length];
        LIZIZ = iArr;
        try {
            iArr[Mask.MaskMode.MaskModeSubtract.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            LIZIZ[Mask.MaskMode.MaskModeIntersect.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            LIZIZ[Mask.MaskMode.MaskModeAdd.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        int[] iArr2 = new int[Layer.LayerType.values().length];
        LIZ = iArr2;
        try {
            iArr2[Layer.LayerType.Shape.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            LIZ[Layer.LayerType.PreComp.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            LIZ[Layer.LayerType.Solid.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            LIZ[Layer.LayerType.Image.ordinal()] = 4;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            LIZ[Layer.LayerType.Null.ordinal()] = 5;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            LIZ[Layer.LayerType.Text.ordinal()] = 6;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            LIZ[Layer.LayerType.Unknown.ordinal()] = 7;
        } catch (NoSuchFieldError unused10) {
        }
    }
}
