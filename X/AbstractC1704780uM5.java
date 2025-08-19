package X;

import X.AbstractViewOnClickListenerC1702500uIP;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uM5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1704780uM5<VH extends AbstractViewOnClickListenerC1702500uIP<?>> extends AbstractC1704790uM6<VH> implements InterfaceC1704800uM7 {
    public boolean LIZ() {
        return !(this instanceof C577530MeC);
    }

    public abstract VH LJFF(View view);

    @Override // X.AbstractC578430Mfe
    public final VH LIZIZ(Context context, ViewGroup parent) {
        View viewLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (LIZ()) {
            viewLIZ = LIZLLL(getLayoutId(), parent);
        } else {
            int layoutId = getLayoutId();
            Map<Integer, Integer> map = C1715440udH.LIZ;
            viewLIZ = C1715440udH.LIZ(layoutId, parent, this.LIZ, false);
        }
        return (VH) LJFF(viewLIZ);
    }
}
