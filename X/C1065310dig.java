package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dig, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1065310dig {
    @JvmStatic
    public static void LIZ(Context context, Object obj) {
        Intrinsics.checkNotNullParameter(context, "context");
        Activity activityLIZ = C1065340dij.LIZ(context);
        Intrinsics.checkNotNull(activityLIZ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        ((C1065320dih) ViewModelProviders.of((FragmentActivity) activityLIZ).get(C1065320dih.class)).a = obj;
    }
}
