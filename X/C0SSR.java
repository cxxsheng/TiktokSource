package X;

import android.content.Context;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SSR, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SSR extends AbstractC726070STi<C0LYV> {
    public final C0LYV d;

    @Override // X.AbstractC726070STi
    public final View LJIIIZ() {
        return this.d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0SSR(Context context, int i) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = new C0LYV(context, i);
    }
}
