package cn.ever.cloud.android.persistence.dao;

import cn.ever.cloud.android.persistence.table.DbUserStorage;

/* loaded from: classes6.dex */
public interface UserDao {
    DbUserStorage getUserStorage();

    long upsertUserStorage(DbUserStorage dbUserStorage);
}
