package X;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qfK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562950qfK {
    public static Uri LIZ(String str) {
        Uri.Builder builderPath = new Uri.Builder().scheme("assets").authority("relative").path(str);
        Intrinsics.checkExpressionValueIsNotNull(builderPath, "Uri.Builder()\n    .schem…RITY_RELATIVE).path(path)");
        Uri uriBuild = builderPath.build();
        Intrinsics.checkExpressionValueIsNotNull(uriBuild, "Uri.Builder()\n    .schem…raPart(sourceUri).build()");
        return uriBuild;
    }

    public static Uri LIZIZ(String str) {
        Uri.Builder builderPath = new Uri.Builder().scheme("local_file").authority("relative").path(str);
        Intrinsics.checkExpressionValueIsNotNull(builderPath, "Uri.Builder()\n    .schem…RITY_RELATIVE).path(path)");
        Uri uriBuild = builderPath.build();
        Intrinsics.checkExpressionValueIsNotNull(uriBuild, "Uri.Builder()\n    .schem…raPart(sourceUri).build()");
        return uriBuild;
    }
}
