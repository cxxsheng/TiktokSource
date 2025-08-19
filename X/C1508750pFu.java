package X;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pFu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1508750pFu {
    public WeakReference<InterfaceC1508950pGE> callbackWr;
    public boolean onlyDiffCallback;

    public final WeakReference<InterfaceC1508950pGE> LIZ() {
        return this.callbackWr;
    }

    public final boolean LIZIZ() {
        return this.onlyDiffCallback;
    }

    public final void LIZJ(boolean z) {
        this.onlyDiffCallback = z;
    }

    public C1508750pFu(WeakReference<InterfaceC1508950pGE> updateCallback) {
        Intrinsics.checkNotNullParameter(updateCallback, "updateCallback");
        this.callbackWr = updateCallback;
    }
}
