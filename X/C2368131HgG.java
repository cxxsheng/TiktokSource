package X;

import com.airbnb.lottie.model.content.ShapeStroke;

/* renamed from: X.1HgG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public /* synthetic */ class C2368131HgG {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[ShapeStroke.LineJoinType.values().length];
        LIZIZ = iArr;
        try {
            iArr[ShapeStroke.LineJoinType.Bevel.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            LIZIZ[ShapeStroke.LineJoinType.Miter.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            LIZIZ[ShapeStroke.LineJoinType.Round.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        int[] iArr2 = new int[ShapeStroke.LineCapType.values().length];
        LIZ = iArr2;
        try {
            iArr2[ShapeStroke.LineCapType.Butt.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            LIZ[ShapeStroke.LineCapType.Round.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            LIZ[ShapeStroke.LineCapType.Unknown.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
