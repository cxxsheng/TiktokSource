package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.AbstractFuture;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: X.1GG0, reason: invalid class name */
/* loaded from: classes47.dex */
public abstract class C1GG0<InputT, OutputT> extends AbstractC2333461GFp<OutputT> {
    public static final Logger i = Logger.getLogger(C1GG0.class.getName());
    public C1GG0<InputT, OutputT>.a h;

    /* renamed from: X.1GG0$a */
    public abstract class a extends C1A40 implements Runnable {
        public CallbackRunnable _d_p;
        public ImmutableCollection<? extends ListenableFuture<? extends InputT>> e;
        public final boolean f;
        public final boolean g;

        public abstract void LIZIZ();

        public abstract void LIZLLL();

        public void LJI() {
        }

        public void LJII() {
            this.e = null;
        }

        @Override // java.lang.Runnable
        public final void run() {
            LIZJ();
        }

        public final void LIZJ() {
            boolean z;
            int iLIZIZ = C1A40.c.LIZIZ(this);
            int i = 0;
            if (iLIZIZ >= 0) {
                z = true;
            } else {
                z = false;
            }
            Preconditions.checkState(z, "Less than 0 remaining futures");
            if (iLIZIZ == 0) {
                if (this.g & (true ^ this.f)) {
                    AnonymousClass1869<? extends ListenableFuture<? extends InputT>> it = this.e.iterator();
                    while (it.hasNext()) {
                        LJFF(i, it.next());
                        i++;
                    }
                }
                LIZLLL();
            }
        }

        public final void LIZ(Set<Throwable> set) {
            if (!(C1GG0.this.a instanceof C2333501GFt)) {
                Logger logger = C1GG0.i;
                for (Throwable cause = ((AbstractFuture.Failure) C1GG0.this.a).LIZ; cause != null && set.add(cause); cause = cause.getCause()) {
                }
            }
        }

        public final void LJ(Throwable th) {
            boolean zLJIIL;
            String str;
            Preconditions.checkNotNull(th);
            boolean z = false;
            if (this.f) {
                zLJIIL = C1GG0.this.LJIIL(th);
                if (zLJIIL) {
                    LJII();
                    z = zLJIIL;
                    zLJIIL = z;
                    z = true;
                } else {
                    Set<Throwable> set = this.a;
                    if (set == null) {
                        Set<Throwable> setLIZJ = AnonymousClass1851.LIZJ();
                        LIZ(setLIZJ);
                        C1A40.c.LIZ(this, setLIZJ);
                        set = this.a;
                    }
                    for (Throwable cause = th; cause != null; cause = cause.getCause()) {
                        if (!set.add(cause)) {
                            break;
                        }
                    }
                    z = true;
                }
            } else {
                zLJIIL = z;
                z = true;
            }
            boolean z2 = th instanceof Error;
            if (((!zLJIIL) & this.f & z) | z2) {
                if (z2) {
                    str = "Input Future failed with Error";
                } else {
                    str = "Got more than one input Future failure. Logging failures after the first";
                }
                C1GG0.i.log(Level.SEVERE, str, th);
            }
        }

        public a(ImmutableList immutableList) {
            super(immutableList.size());
            Preconditions.checkNotNull(immutableList);
            this.e = immutableList;
            this.f = false;
            this.g = false;
        }

        public final void LJFF(int i, ListenableFuture listenableFuture) {
            boolean z;
            if (!this.f && C1GG0.this.isDone() && !(C1GG0.this.a instanceof C2333501GFt)) {
                z = false;
            } else {
                z = true;
            }
            Preconditions.checkState(z, "Future was done before all dependencies completed");
            try {
                Preconditions.checkState(listenableFuture.isDone(), "Tried to set value from future which is not done");
                if (this.f) {
                    if (listenableFuture.isCancelled()) {
                        C1GG0 c1gg0 = C1GG0.this;
                        c1gg0.h = null;
                        c1gg0.cancel(false);
                        return;
                    } else {
                        Futures.LIZIZ(listenableFuture);
                        if (this.g) {
                            LIZIZ();
                            return;
                        }
                        return;
                    }
                }
                if (this.g && !listenableFuture.isCancelled()) {
                    Futures.LIZIZ(listenableFuture);
                    LIZIZ();
                }
            } catch (ExecutionException e) {
                LJ(e.getCause());
            } catch (Throwable th) {
                LJ(th);
            }
        }
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    public final void LIZIZ() {
        boolean z;
        C1GG0<InputT, OutputT>.a aVar = this.h;
        if (aVar != null) {
            this.h = null;
            ImmutableCollection<? extends ListenableFuture<? extends InputT>> immutableCollection = aVar.e;
            Object obj = this.a;
            boolean z2 = true;
            if ((obj instanceof C2333501GFt) && ((C2333501GFt) obj).LIZ) {
                z = true;
                aVar.LJI();
            } else {
                z = false;
            }
            boolean z3 = this.a instanceof C2333501GFt;
            if (immutableCollection == null) {
                z2 = false;
            }
            if (z3 & z2) {
                AnonymousClass1869<? extends ListenableFuture<? extends InputT>> it = immutableCollection.iterator();
                while (it.hasNext()) {
                    it.next().cancel(z);
                }
            }
        }
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    public final String LJIIIZ() {
        ImmutableCollection<? extends ListenableFuture<? extends InputT>> immutableCollection;
        C1GG0<InputT, OutputT>.a aVar = this.h;
        if (aVar == null || (immutableCollection = aVar.e) == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("futures=[");
        sb.append(immutableCollection);
        sb.append("]");
        return StringBuilderCache.release(sb);
    }
}
