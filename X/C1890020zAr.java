package X;

import android.graphics.Bitmap;
import android.util.SparseArray;
import com.facebook.common.logging.FLog;
import com.facebook.common.references.CloseableReference;
import com.facebook.fresco.animation.backend.AnimationBackend;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ExecutorService;

/* renamed from: X.0zAr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1890020zAr implements InterfaceC1890450zBY {
    public static final Class<?> LJFF = C1890020zAr.class;
    public final PlatformBitmapFactory LIZ;
    public final InterfaceC1890440zBX LIZIZ;
    public final Bitmap.Config LIZJ;
    public final ExecutorService LIZLLL;
    public final SparseArray<Runnable> LJ = new SparseArray<>();

    public final void LIZ(final InterfaceC1890070zAw interfaceC1890070zAw, final AnimationBackend animationBackend, final int i) {
        final int iHashCode = (animationBackend.hashCode() * 31) + i;
        synchronized (this.LJ) {
            if (this.LJ.get(iHashCode) != null) {
                FLog.v(LJFF, "Already scheduled decode job for frame %d", Integer.valueOf(i));
            } else {
                if (interfaceC1890070zAw.LJI(i, animationBackend.getImageFormat(), animationBackend.isAnimatedHeifIndividualCacheEnabled())) {
                    FLog.v(LJFF, "Frame %d is cached already.", Integer.valueOf(i));
                    return;
                }
                Runnable runnable = new Runnable(animationBackend, interfaceC1890070zAw, i, iHashCode) { // from class: X.0zAq
                    public CallbackRunnable _d_p;
                    public final InterfaceC1890070zAw a;
                    public final AnimationBackend b;
                    public final int c;
                    public final int d;

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            if (this.a.LJI(this.c, this.b.getImageFormat(), this.b.isAnimatedHeifIndividualCacheEnabled())) {
                                FLog.v(C1890020zAr.LJFF, "Frame %d is cached already.", Integer.valueOf(this.c));
                                synchronized (this.e.LJ) {
                                    this.e.LJ.remove(this.d);
                                }
                                return;
                            }
                            if (LIZ(this.c, 1)) {
                                FLog.v(C1890020zAr.LJFF, "Prepared frame frame %d.", Integer.valueOf(this.c));
                            } else {
                                FLog.e(C1890020zAr.LJFF, "Could not prepare frame %d.", Integer.valueOf(this.c));
                            }
                            synchronized (this.e.LJ) {
                                this.e.LJ.remove(this.d);
                            }
                        } catch (Throwable th) {
                            synchronized (this.e.LJ) {
                                this.e.LJ.remove(this.d);
                                throw th;
                            }
                        }
                    }

                    public final boolean LIZ(int i2, int i3) {
                        int i4 = 2;
                        boolean zLIZIZ = false;
                        CloseableReference closeableReferenceLJFF = null;
                        try {
                            if (i3 != 1) {
                                if (i3 != 2) {
                                    return false;
                                }
                                try {
                                    closeableReferenceLJFF = this.e.LIZ.createBitmap(this.b.getIntrinsicWidth(), this.b.getIntrinsicHeight(), this.e.LIZJ);
                                    i4 = -1;
                                } catch (RuntimeException e) {
                                    FLog.w(C1890020zAr.LJFF, "Failed to create frame bitmap", e);
                                    return false;
                                }
                            } else {
                                InterfaceC1890070zAw interfaceC1890070zAw2 = this.a;
                                this.b.getIntrinsicWidth();
                                this.b.getIntrinsicHeight();
                                closeableReferenceLJFF = interfaceC1890070zAw2.LJFF(this.b.getImageFormat(), this.b.isAnimatedHeifIndividualCacheEnabled());
                            }
                            zLIZIZ = LIZIZ(i2, closeableReferenceLJFF, i3);
                            if (!zLIZIZ && i4 != -1) {
                                return LIZ(i2, i4);
                            }
                        } catch (OutOfMemoryError e2) {
                            AbstractC1887630z70 strategy = AbstractC1887630z70.getStrategy();
                            if (strategy != null && strategy.isEnableAnimatedOOMOpt()) {
                                strategy.optMemoryWhenAnimatedOOM();
                            } else {
                                throw e2;
                            }
                        } finally {
                            CloseableReference.closeSafely((CloseableReference<?>) null);
                        }
                        return zLIZIZ;
                    }

                    public final boolean LIZIZ(int i2, CloseableReference<Bitmap> closeableReference, int i3) {
                        if (!CloseableReference.isValid(closeableReference)) {
                            return false;
                        }
                        if (!((C1889890zAe) this.e.LIZIZ).LIZ(i2, closeableReference.get())) {
                            return false;
                        }
                        FLog.v(C1890020zAr.LJFF, "Frame %d ready.", Integer.valueOf(this.c));
                        synchronized (this.e.LJ) {
                            this.a.LIZ(this.c, closeableReference, this.b.getImageFormat(), this.b.isAnimatedHeifIndividualCacheEnabled());
                        }
                        return true;
                    }

                    {
                        this.b = animationBackend;
                        this.a = interfaceC1890070zAw;
                        this.c = i;
                        this.d = iHashCode;
                    }
                };
                this.LJ.put(iHashCode, runnable);
                this.LIZLLL.execute(runnable);
            }
        }
    }

    public C1890020zAr(PlatformBitmapFactory platformBitmapFactory, C1889890zAe c1889890zAe, Bitmap.Config config, ExecutorService executorService) {
        this.LIZ = platformBitmapFactory;
        this.LIZIZ = c1889890zAe;
        this.LIZJ = config;
        this.LIZLLL = executorService;
    }
}
