package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kLQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1319970kLQ {
    public static C1320030kLW LIZIZ(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (C1320030kLW) ViewModelProviders.of(context).get(C1320030kLW.class);
    }

    public static String LIZJ(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LIZIZ(context).b.getValue();
    }

    public static String LIZLLL(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return LIZIZ(activity).a.getValue();
    }

    public static void LIZ(FragmentActivity context, FragmentActivity owner, final Function1 listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(listener, "listener");
        LIZIZ(context).a.observe(owner, new Observer() { // from class: X.01WS
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                listener.invoke(obj);
            }
        }, true);
    }
}
