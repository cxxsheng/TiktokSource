package X;

import android.graphics.Bitmap;
import com.facebook.common.logging.FLog;
import com.facebook.common.references.CloseableReference;
import com.facebook.imageformat.ImageFormat;
import com.facebook.imagepipeline.animated.impl.AnimatedImageCompositor;

/* renamed from: X.0zAe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1889890zAe implements InterfaceC1890440zBX {
    public static final Class<?> LJ = C1889890zAe.class;
    public final InterfaceC1890070zAw LIZ;
    public InterfaceC1890100zAz LIZIZ;
    public AnimatedImageCompositor LIZJ;
    public final C1889900zAf LIZLLL;

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0zAf, X.0zBE] */
    public C1889890zAe(InterfaceC1890070zAw interfaceC1890070zAw, InterfaceC1890100zAz interfaceC1890100zAz) {
        ?? r1 = new InterfaceC1890250zBE() { // from class: X.0zAf
            @Override // X.InterfaceC1890250zBE
            public final void onIntermediateResult(int i, Bitmap bitmap) {
            }

            @Override // X.InterfaceC1890250zBE
            public final CloseableReference<Bitmap> getCachedBitmap(int i, ImageFormat imageFormat, boolean z) {
                return this.LIZ.LIZ.LIZLLL(i, imageFormat, z);
            }
        };
        this.LIZLLL = r1;
        this.LIZ = interfaceC1890070zAw;
        this.LIZIZ = interfaceC1890100zAz;
        this.LIZJ = new AnimatedImageCompositor(interfaceC1890100zAz, r1);
    }

    public final boolean LIZ(int i, Bitmap bitmap) {
        try {
            this.LIZJ.renderFrame(i, bitmap);
            return true;
        } catch (IllegalStateException e) {
            FLog.e(LJ, e, "Rendering of frame unsuccessful. Frame number: %d", Integer.valueOf(i));
            return false;
        }
    }
}
