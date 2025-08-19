package X;

import com.google.archivepatcher.shared.PatchConstants$DeltaFormat;

/* renamed from: X.0vgy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1756170vgy {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PatchConstants$DeltaFormat.values().length];
        LIZ = iArr;
        try {
            iArr[PatchConstants$DeltaFormat.BSDIFF.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            LIZ[PatchConstants$DeltaFormat.FILE_BY_FILE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            LIZ[PatchConstants$DeltaFormat.HDIFF.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
