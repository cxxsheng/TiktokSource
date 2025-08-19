package X;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0J4w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C490390J4w {
    public static C490310J4o LIZ;

    public static InterfaceC490340J4r LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (LIZ == null) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
            LIZ = new C490310J4o(applicationContext);
        }
        C490310J4o c490310J4o = LIZ;
        Intrinsics.checkNotNull(c490310J4o);
        return c490310J4o;
    }
}
