package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DFG, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DFG {
    @JvmStatic
    public static void LIZ(Context context, Object obj) {
        Intrinsics.checkNotNullParameter(context, "context");
        C332270Cta.LIZ.getClass();
        Activity activityLIZ = C332270Cta.LIZ(context);
        Intrinsics.checkNotNull(activityLIZ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        ((C0DGR) ViewModelProviders.of((FragmentActivity) activityLIZ).get(C0DGR.class)).a = obj;
    }
}
