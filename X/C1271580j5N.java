package X;

import android.content.Context;
import com.bytedance.router.SmartRoute;
import com.ss.android.ugc.aweme.app.deprecated.services.PushParamsManager;
import com.ss.android.ugc.aweme.push.IPushParamsManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j5N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1271580j5N {
    public static final SmartRoute LIZ(SmartRoute smartRoute, Context context) {
        Intrinsics.checkNotNullParameter(smartRoute, "<this>");
        IPushParamsManager iPushParamsManagerLJI = PushParamsManager.LJI();
        Intrinsics.checkNotNullExpressionValue(iPushParamsManagerLJI, "getService(...)");
        iPushParamsManagerLJI.LJFF(smartRoute, context);
        return smartRoute;
    }
}
