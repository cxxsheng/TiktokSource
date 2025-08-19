package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03wM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1046703wM implements InterfaceC1334190kiM {
    @Override // X.InterfaceC1334190kiM
    public final Integer LIZJ() {
        return null;
    }

    @Override // X.InterfaceC1334190kiM
    public final TextView LIZIZ(View view) {
        if (view != null && (view instanceof C1046603wL)) {
            return ((C1046603wL) view).getEmptyText();
        }
        return null;
    }

    @Override // X.InterfaceC1334190kiM
    public final View LIZ(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C1046603wL(context);
    }
}
