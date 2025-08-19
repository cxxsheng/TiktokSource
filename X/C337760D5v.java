package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.ec.base.router.ECRouterManager;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D5v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C337760D5v {
    public static final Map<String, String> LIZ = MapsKt__MapsKt.emptyMap();

    public static void LIZ(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (str != null && str.length() != 0) {
            ECRouterManager.INSTANCE.open(context, Uri.parse(str), false, false);
        }
    }
}
