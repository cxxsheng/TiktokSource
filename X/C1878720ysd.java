package X;

import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ysd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1878720ysd {
    public final WeakReference<View> LIZ;
    public final C2266471Dgg LIZIZ;
    public final View.OnAttachStateChangeListener LIZJ;

    public final void LIZ() {
        View view;
        if (this.LIZJ != null && (view = this.LIZ.get()) != null) {
            view.removeOnAttachStateChangeListener(this.LIZJ);
        }
    }

    public C1878720ysd(WeakReference viewRef, C2266471Dgg param, ViewOnAttachStateChangeListenerC1878730yse viewOnAttachStateChangeListenerC1878730yse) {
        Intrinsics.checkNotNullParameter(viewRef, "viewRef");
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZ = viewRef;
        this.LIZIZ = param;
        this.LIZJ = viewOnAttachStateChangeListenerC1878730yse;
    }
}
