package X;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.0sV8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1633510sV8 {
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002a, code lost:
    
        r3 = r2.LJFF(-r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        if (r3 != 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(X.InterfaceC1632270sT8 r10, io.reactivex.Observer r11, io.reactivex.disposables.Disposable r12, X.InterfaceC1633520sV9 r13) {
        /*
            r3 = 1
        L1:
            r9 = r13
            r0 = r9
            X.0sVM r0 = (X.AbstractC1633650sVM) r0
            boolean r4 = r0.e
            r7 = r10
            boolean r5 = r7.isEmpty()
            r8 = r12
            r6 = r11
            boolean r0 = LIZ(r4, r5, r6, r7, r8, r9)
            if (r0 == 0) goto L15
            return
        L15:
            r2 = r9
            X.0sVM r2 = (X.AbstractC1633650sVM) r2
            boolean r4 = r2.e
            java.lang.Object r1 = r7.poll()
            if (r1 != 0) goto L36
            r5 = 1
        L21:
            boolean r0 = LIZ(r4, r5, r6, r7, r8, r9)
            if (r0 == 0) goto L28
            return
        L28:
            if (r5 == 0) goto L32
            int r0 = -r3
            int r3 = r2.LJFF(r0)
            if (r3 != 0) goto L1
            return
        L32:
            r9.LIZ(r6, r1)
            goto L15
        L36:
            r5 = 0
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1633510sV8.LIZIZ(X.0sT8, io.reactivex.Observer, io.reactivex.disposables.Disposable, X.0sV9):void");
    }

    public static <T> boolean LIZJ(long j, InterfaceC1631510sRu<? super T> interfaceC1631510sRu, Queue<T> queue, AtomicLong atomicLong, InterfaceC1632220sT3 interfaceC1632220sT3) throws Throwable {
        long j2 = j & Long.MIN_VALUE;
        while (true) {
            if (j2 != j) {
                try {
                    if (interfaceC1632220sT3.getAsBoolean()) {
                        break;
                    }
                    T tPoll = queue.poll();
                    if (tPoll == null) {
                        interfaceC1631510sRu.onComplete();
                        return true;
                    }
                    interfaceC1631510sRu.onNext(tPoll);
                    j2++;
                } catch (Throwable th) {
                    C19882812k3.LIZ(th);
                }
            } else {
                try {
                    if (interfaceC1632220sT3.getAsBoolean()) {
                        break;
                    }
                    if (queue.isEmpty()) {
                        interfaceC1631510sRu.onComplete();
                        return true;
                    }
                    j = atomicLong.get();
                    if (j == j2) {
                        j = atomicLong.addAndGet(-(j2 & Long.MAX_VALUE));
                        if ((Long.MAX_VALUE & j) == 0) {
                            return false;
                        }
                        j2 = j & Long.MIN_VALUE;
                    } else {
                        continue;
                    }
                } catch (Throwable th2) {
                    C19882812k3.LIZ(th2);
                }
            }
        }
        return true;
        return true;
    }

    public static boolean LIZ(boolean z, boolean z2, Observer observer, InterfaceC1630070sPa interfaceC1630070sPa, Disposable disposable, InterfaceC1633520sV9 interfaceC1633520sV9) {
        AbstractC1633650sVM abstractC1633650sVM = (AbstractC1633650sVM) interfaceC1633520sV9;
        if (abstractC1633650sVM.d) {
            interfaceC1630070sPa.clear();
            disposable.dispose();
            return true;
        }
        if (z) {
            Throwable th = abstractC1633650sVM.f;
            if (th != null) {
                interfaceC1630070sPa.clear();
                if (disposable != null) {
                    disposable.dispose();
                }
                observer.onError(th);
                return true;
            }
            if (z2) {
                if (disposable != null) {
                    disposable.dispose();
                }
                observer.onComplete();
                return true;
            }
            return false;
        }
        return false;
    }
}
