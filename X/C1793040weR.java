package X;

import com.lynx.canvas.recorder.KryptonDefaultMediaRecorder;

/* renamed from: X.0weR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1793040weR {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[KryptonDefaultMediaRecorder.VideoFileManagementPolicy.values().length];
        LIZ = iArr;
        try {
            iArr[KryptonDefaultMediaRecorder.VideoFileManagementPolicy.FORCE_DELETE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            LIZ[KryptonDefaultMediaRecorder.VideoFileManagementPolicy.FORCE_KEEP.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
