package com.bytedance.android.ec.hybrid.card.util;

import X.C592350N5a;
import X.C592360N5b;
import X.C592370N5c;
import android.net.Uri;
import com.bytedance.android.ec.hybrid.card.api.ECLynxLoadParam;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECLynxBuildUtilKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(53));

    public static final C592360N5b LIZIZ() {
        return (C592360N5b) LIZ.getValue();
    }

    public static final Uri LIZJ(Uri schema, C592370N5c groupParams) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(groupParams, "groupParams");
        Uri.Builder builderBuildUpon = schema.buildUpon();
        if (schema.getQueryParameter("group") == null) {
            builderBuildUpon.appendQueryParameter("group", groupParams.LIZ);
        }
        if (schema.getQueryParameter("share_group") == null) {
            builderBuildUpon.appendQueryParameter("share_group", String.valueOf(groupParams.LIZIZ));
        }
        Uri uriBuild = builderBuildUpon.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }

    public static final void LIZ(ECLynxLoadParam.Builder builder, C592350N5a config) {
        C592360N5b c592360N5bLIZIZ;
        List<String> listLIZJ;
        C592360N5b c592360N5bLIZIZ2;
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        if (config.LIZ != null && (c592360N5bLIZIZ2 = LIZIZ()) != null && c592360N5bLIZIZ2.LIZ()) {
            C592370N5c c592370N5c = new C592370N5c(config.LIZIZ);
            builder.getClass();
            builder.LJIL = c592370N5c;
        }
        if (config.LIZ != null && (c592360N5bLIZIZ = LIZIZ()) != null && (listLIZJ = c592360N5bLIZIZ.LIZJ()) != null && listLIZJ.contains(config.LIZ)) {
            builder.LJJ = true;
        }
    }
}
