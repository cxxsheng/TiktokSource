package cn.ever.cloud.android.persistence.dao;

import cn.ever.cloud.android.persistence.table.DbKeyValue;

/* loaded from: classes6.dex */
public interface KeyValueDao {
    DbKeyValue query(String str);

    long upsert(DbKeyValue dbKeyValue);
}
