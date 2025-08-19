package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dif, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1065300dif {
    public static final void LIZ(C0O4A event, Context context) {
        Object obj = null;
        if (context != null) {
            Activity activityLIZ = C1065340dij.LIZ(context);
            Intrinsics.checkNotNull(activityLIZ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            Object obj2 = ((C1065320dih) ViewModelProviders.of((FragmentActivity) activityLIZ).get(C1065320dih.class)).a;
            if (obj2 instanceof C0IR9) {
                obj = obj2;
            }
            C0IR9 c0ir9 = (C0IR9) obj;
            if (c0ir9 != null) {
                Intrinsics.checkNotNullParameter(event, "event");
                event.LIZ(c0ir9.LIZ);
            }
        }
        event.LJI();
    }
}
