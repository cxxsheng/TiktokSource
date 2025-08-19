package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UxK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractC793230UxK {
    public final WeakReference<Context> LIZ;

    public abstract View LIZ(AbstractViewOnClickListenerC19455010xF abstractViewOnClickListenerC19455010xF);

    public AbstractC793230UxK(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = new WeakReference<>(context);
    }

    public void LIZIZ(List items, ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(items, "items");
        Iterator it = items.iterator();
        while (it.hasNext()) {
            container.addView(LIZ((AbstractViewOnClickListenerC19455010xF) it.next()));
        }
    }
}
