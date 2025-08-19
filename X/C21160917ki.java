package X;

import android.app.Activity;
import android.content.Context;
import java.lang.ref.WeakReference;

/* renamed from: X.17ki, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21160917ki implements C07VH, AnonymousClass0782, InterfaceC21163617l9 {
    public WeakReference<Activity> a = new WeakReference<>(null);

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC21163617l9
    public final void LIZIZ(Context context) {
        if (!(context instanceof Activity)) {
            context = null;
        }
        this.a = new WeakReference<>(context);
    }
}
