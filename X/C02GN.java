package X;

import android.net.Uri;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02GN, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02GN {
    public static final /* synthetic */ int LIZ = 0;

    public static Uri LIZ(String scheme, String authority, Map map) {
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        Intrinsics.checkNotNullParameter(authority, "authority");
        Uri.Builder builderAuthority = new Uri.Builder().scheme(scheme).authority(authority);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                if (str2 == null) {
                    str2 = "";
                }
                builderAuthority.appendQueryParameter(str, str2);
            }
        }
        Uri uriBuild = builderAuthority.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }
}
