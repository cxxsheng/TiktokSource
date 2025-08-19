package X;

import androidx.loader.content.ModernAsyncTask;

/* renamed from: X.1EAE, reason: invalid class name */
/* loaded from: classes46.dex */
public /* synthetic */ class C1EAE {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ModernAsyncTask.Status.values().length];
        LIZ = iArr;
        try {
            iArr[ModernAsyncTask.Status.RUNNING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            LIZ[ModernAsyncTask.Status.FINISHED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
