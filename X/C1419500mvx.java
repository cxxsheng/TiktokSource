package X;

import io.reactivex.disposables.Disposable;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mvx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1419500mvx implements InterfaceC1419470mvu {
    public InterfaceC1419440mvr LIZ;
    public C1419480mvv LIZIZ;
    public Disposable LIZJ;

    @Override // X.InterfaceC1419470mvu
    public final void destroy() {
        Disposable disposable;
        Disposable disposable2 = this.LIZJ;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.LIZJ) != null) {
            disposable.dispose();
        }
        this.LIZ = null;
        this.LIZIZ = null;
    }

    @Override // X.InterfaceC1419470mvu
    public final boolean LIZIZ(C1419480mvv dataContext) {
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{4003029, 4003031, 4003060, 4003061}).contains(Integer.valueOf(dataContext.LIZ));
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x011e  */
    @Override // X.InterfaceC1419470mvu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.ref.WeakReference<android.app.Activity> r7, java.lang.ref.WeakReference<androidx.lifecycle.LifecycleOwner> r8, X.C1419480mvv r9, X.InterfaceC1419440mvr r10) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1419500mvx.LIZ(java.lang.ref.WeakReference, java.lang.ref.WeakReference, X.0mvv, X.0mvr):void");
    }
}
