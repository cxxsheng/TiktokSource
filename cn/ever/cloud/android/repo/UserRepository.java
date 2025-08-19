package cn.ever.cloud.android.repo;

import cn.ever.cloud.android.entity.Storage;

/* loaded from: classes6.dex */
public interface UserRepository {
    Storage getUserStorage();

    boolean upsertUserStorage(Storage storage);
}
