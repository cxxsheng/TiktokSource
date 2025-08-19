package X;

import android.content.Context;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0swJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1650360swJ implements InterfaceC1650890sxA, C07VH {
    public WeakReference<C21241417xh> a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1650890sxA
    public final C21241417xh LLILZLL(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        C21241417xh c21241417xh = new C21241417xh(context);
        if (!z) {
            this.a = new WeakReference<>(c21241417xh);
        }
        return c21241417xh;
    }
}
