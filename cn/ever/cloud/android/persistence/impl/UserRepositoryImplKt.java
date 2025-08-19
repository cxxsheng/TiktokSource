package cn.ever.cloud.android.persistence.impl;

import cn.ever.cloud.android.entity.Storage;
import cn.ever.cloud.android.persistence.table.DbUserStorage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class UserRepositoryImplKt {
    public static final DbUserStorage toDbUserStorage(Storage toDbUserStorage) {
        Intrinsics.checkNotNullParameter(toDbUserStorage, "$this$toDbUserStorage");
        return new DbUserStorage(toDbUserStorage.getUserId(), toDbUserStorage.getQuota(), toDbUserStorage.getUsage(), toDbUserStorage.getMediaNum());
    }

    public static final Storage toStorage(DbUserStorage toStorage) {
        Intrinsics.checkNotNullParameter(toStorage, "$this$toStorage");
        return new Storage(toStorage.getUserId(), toStorage.getQuota(), toStorage.getUsage(), toStorage.getMediaNum());
    }
}
