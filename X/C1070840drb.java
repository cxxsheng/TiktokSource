package X;

import android.content.Context;
import com.bytedance.router.SmartRoute;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0drb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1070840drb {
    public static final /* synthetic */ int LIZ = 0;

    public static C1070690drM LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SmartRoute smartRoute = new SmartRoute(context);
        smartRoute.withUrl("//article/detail");
        return new C1070690drM(smartRoute);
    }
}
