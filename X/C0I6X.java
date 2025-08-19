package X;

import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0I6X, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I6X implements InterfaceC465220I6b {
    public final /* synthetic */ Ref.ObjectRef LIZ;
    public final /* synthetic */ CountDownLatch LIZIZ;

    public C0I6X(Ref.ObjectRef objectRef, CountDownLatch countDownLatch) {
        this.LIZ = objectRef;
        this.LIZIZ = countDownLatch;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ() {
        T t2;
        Ref.ObjectRef objectRef = this.LIZ;
        try {
            String strLIZ = C0I6R.LIZ();
            Intrinsics.checkExpressionValueIsNotNull(strLIZ, "Soter.GetDeviceIdByAsk()");
        } catch (Throwable th) {
            try {
                InterfaceC465250I6e interfaceC465250I6e = C465240I6d.LIZ;
                if (interfaceC465250I6e != null) {
                    interfaceC465250I6e.e("SoterProvider", "GetDeviceIdByAsk failed", th);
                }
                this.LIZIZ.countDown();
                t2 = "";
            } finally {
                this.LIZIZ.countDown();
            }
        }
        objectRef.element = t2;
    }
}
