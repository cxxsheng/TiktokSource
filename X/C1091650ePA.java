package X;

import android.app.Activity;
import android.content.Context;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.main.IMainActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ePA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1091650ePA {
    public static final InterfaceC1339640kr9 LIZ(C112J c112j) {
        Intrinsics.checkNotNullParameter(c112j, "<this>");
        Context context = c112j.LIZ;
        if ((context instanceof IMainActivity) && C0WV9.LIZ(context) != null && (C0WV9.LIZ(c112j.LIZ) instanceof FragmentActivity)) {
            C565630M0g c565630M0g = AbstractC21647719h2.w;
            Activity activityLIZ = C0WV9.LIZ(c112j.LIZ);
            Intrinsics.checkNotNull(activityLIZ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            c565630M0g.getClass();
            ActivityResultCaller activityResultCallerGl1 = C565630M0g.LIZ((FragmentActivity) activityLIZ).gl1();
            if (activityResultCallerGl1 instanceof InterfaceC1339640kr9) {
                return (InterfaceC1339640kr9) activityResultCallerGl1;
            }
            return null;
        }
        return null;
    }
}
