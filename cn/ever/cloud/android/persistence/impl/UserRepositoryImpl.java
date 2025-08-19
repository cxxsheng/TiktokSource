package cn.ever.cloud.android.persistence.impl;

import cn.ever.cloud.android.entity.Storage;
import cn.ever.cloud.android.persistence.SdkDatabase;
import cn.ever.cloud.android.persistence.table.DbUserStorage;
import cn.ever.cloud.android.repo.UserRepository;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class UserRepositoryImpl implements UserRepository {
    public final SdkDatabase db;

    @Override // cn.ever.cloud.android.repo.UserRepository
    public Storage getUserStorage() {
        DbUserStorage userStorage = this.db.userDao().getUserStorage();
        if (userStorage != null) {
            return UserRepositoryImplKt.toStorage(userStorage);
        }
        return null;
    }

    public UserRepositoryImpl(SdkDatabase db) {
        Intrinsics.checkNotNullParameter(db, "db");
        this.db = db;
    }

    @Override // cn.ever.cloud.android.repo.UserRepository
    public boolean upsertUserStorage(Storage storage) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        if (this.db.userDao().upsertUserStorage(UserRepositoryImplKt.toDbUserStorage(storage)) != 0) {
            return true;
        }
        return false;
    }
}
