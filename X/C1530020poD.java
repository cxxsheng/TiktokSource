package X;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0poD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1530020poD {
    public static Uri LIZ(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        Uri.Builder builderPath = new Uri.Builder().scheme("assets").authority("relative").path(path);
        Intrinsics.checkNotNullExpressionValue(builderPath, "Builder()\n    .scheme(SC…RITY_RELATIVE).path(path)");
        Uri uriBuild = builderPath.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "Builder()\n    .scheme(SC…raPart(sourceUri).build()");
        return uriBuild;
    }

    public static Uri LIZIZ(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        Uri.Builder builderPath = new Uri.Builder().scheme("local_file").authority("relative").path(path);
        Intrinsics.checkNotNullExpressionValue(builderPath, "Builder()\n    .scheme(SC…RITY_RELATIVE).path(path)");
        Uri uriBuild = builderPath.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "Builder()\n    .scheme(SC…raPart(sourceUri).build()");
        return uriBuild;
    }
}
