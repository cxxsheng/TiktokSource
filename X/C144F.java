package X;

import android.view.View;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.144F, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C144F implements View.OnAttachStateChangeListener {
    public final Set<C144I> a;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public C144F() {
        C144E.LIZ = this;
        this.a = new LinkedHashSet();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Iterator<C144I> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LIZJ();
        }
    }
}
