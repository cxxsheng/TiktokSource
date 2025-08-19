package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dii, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1065330dii {
    public static final void LIZ(C0O4A event, Context context) {
        Object obj = null;
        if (context != null) {
            Activity activityLIZ = C1065340dij.LIZ(context);
            Intrinsics.checkNotNull(activityLIZ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            Object obj2 = ((C1065320dih) ViewModelProviders.of((FragmentActivity) activityLIZ).get(C1065320dih.class)).a;
            if (obj2 instanceof C2043807sn) {
                obj = obj2;
            }
            C2043807sn c2043807sn = (C2043807sn) obj;
            if (c2043807sn != null) {
                Intrinsics.checkNotNullParameter(event, "event");
                event.LIZ(c2043807sn.LIZ);
            }
        }
        event.LJI();
    }
}
