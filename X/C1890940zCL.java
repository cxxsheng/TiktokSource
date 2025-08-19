package X;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import com.facebook.fresco.animation.backend.AnimationBackend;
import com.facebook.fresco.animation.backend.AnimationBackendDelegate;
import com.facebook.fresco.animation.bitmap.BitmapAnimationBackend;
import com.facebook.imageformat.ImageFormat;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0zCL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1890940zCL<T extends AnimationBackend> extends AnimationBackendDelegate<T> {
    public final InterfaceC1885000z2l LIZ;
    public final ScheduledExecutorService LIZIZ;
    public boolean LIZJ;
    public long LIZLLL;
    public final long LJ;
    public final long LJFF;
    public final InterfaceC1890360zBP LJI;
    public final RunnableC1890950zCM LJII;

    public final synchronized void LIZ() {
        if (!this.LIZJ) {
            this.LIZJ = true;
            this.LIZIZ.schedule(this.LJII, this.LJFF, TimeUnit.MILLISECONDS);
        }
    }

    @Override // com.facebook.fresco.animation.backend.AnimationBackendDelegate, com.facebook.fresco.animation.backend.AnimationBackend
    public final boolean drawFrame(Drawable drawable, Canvas canvas, int i) {
        this.LIZLLL = this.LIZ.now();
        boolean zDrawFrame = super.drawFrame(drawable, canvas, i);
        LIZ();
        return zDrawFrame;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0zCM] */
    public C1890940zCL(BitmapAnimationBackend bitmapAnimationBackend, BitmapAnimationBackend bitmapAnimationBackend2, InterfaceC1885000z2l interfaceC1885000z2l, ScheduledExecutorService scheduledExecutorService) {
        super(bitmapAnimationBackend);
        this.LJ = 2000L;
        this.LJFF = 1000L;
        this.LJII = new Runnable() { // from class: X.0zCM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                synchronized (this.a) {
                    C1890940zCL c1890940zCL = this.a;
                    c1890940zCL.LIZJ = false;
                    if (c1890940zCL.LIZ.now() - c1890940zCL.LIZLLL > c1890940zCL.LJ) {
                        InterfaceC1890360zBP interfaceC1890360zBP = this.a.LJI;
                        if (interfaceC1890360zBP != null) {
                            interfaceC1890360zBP.LIZ();
                        }
                    } else {
                        this.a.LIZ();
                    }
                }
            }
        };
        this.LJI = bitmapAnimationBackend2;
        this.LIZ = interfaceC1885000z2l;
        this.LIZIZ = scheduledExecutorService;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0zCM] */
    public C1890940zCL(ImageFormat imageFormat, BitmapAnimationBackend bitmapAnimationBackend, BitmapAnimationBackend bitmapAnimationBackend2, InterfaceC1885000z2l interfaceC1885000z2l, ScheduledExecutorService scheduledExecutorService) {
        super(bitmapAnimationBackend, imageFormat);
        this.LJ = 2000L;
        this.LJFF = 1000L;
        this.LJII = new Runnable() { // from class: X.0zCM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                synchronized (this.a) {
                    C1890940zCL c1890940zCL = this.a;
                    c1890940zCL.LIZJ = false;
                    if (c1890940zCL.LIZ.now() - c1890940zCL.LIZLLL > c1890940zCL.LJ) {
                        InterfaceC1890360zBP interfaceC1890360zBP = this.a.LJI;
                        if (interfaceC1890360zBP != null) {
                            interfaceC1890360zBP.LIZ();
                        }
                    } else {
                        this.a.LIZ();
                    }
                }
            }
        };
        this.LJI = bitmapAnimationBackend2;
        this.LIZ = interfaceC1885000z2l;
        this.LIZIZ = scheduledExecutorService;
    }
}
