package X;

import android.net.Uri;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.028G, reason: invalid class name */
/* loaded from: classes.dex */
public final class C028G {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        Uri.Builder builderBuildUpon = Uri.parse("tpsa://bundle?").buildUpon();
        for (String str : map.keySet()) {
            builderBuildUpon.appendQueryParameter(str, (String) map.get(str));
        }
        String string = builderBuildUpon.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
