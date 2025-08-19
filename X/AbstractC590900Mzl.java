package X;

import android.content.Context;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mzl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC590900Mzl<T> implements InterfaceC586770Mt6<T> {
    public final C590840Mzf LIZ;
    public final Context LIZIZ;
    public T LIZJ;

    public void LIZJ() {
    }

    public void LIZLLL() {
    }

    public AbstractC590900Mzl(View cardView, C590840Mzf mallContext) {
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        Intrinsics.checkNotNullParameter(mallContext, "mallContext");
        this.LIZ = mallContext;
        Context context = cardView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.LIZIZ = context;
    }
}
