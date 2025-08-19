package cn.ever.cloud.android.persistence.impl;

import cn.ever.cloud.android.entity.ToDelAsset;
import cn.ever.cloud.android.persistence.table.DbToDelAsset;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ToDelAssetRepoImplKt {
    public static final ToDelAsset to(DbToDelAsset to) {
        Intrinsics.checkNotNullParameter(to, "$this$to");
        return new ToDelAsset(to.getAssetId(), to.getPath(), to.getUri());
    }

    public static final DbToDelAsset toDb(ToDelAsset toDb) {
        Intrinsics.checkNotNullParameter(toDb, "$this$toDb");
        return new DbToDelAsset(toDb.getAssetId(), toDb.getPath(), toDb.getUri());
    }
}
