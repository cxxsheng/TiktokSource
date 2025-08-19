package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.blender.base.core.util.Logger;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O88, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O88 {
    public static C2282531EFs LIZ(Context context, Uri uri, String str, C0CZV c0czv, C1EGS abilityProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(abilityProvider, "abilityProvider");
        String str2 = Logger.LIZ;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Logger.LIZ = string;
        Logger.LIZIZ = str;
        return new C2282531EFs(context, uri, null, null, str, c0czv, abilityProvider);
    }
}
