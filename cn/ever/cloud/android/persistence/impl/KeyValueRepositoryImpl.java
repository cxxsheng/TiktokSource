package cn.ever.cloud.android.persistence.impl;

import cn.ever.cloud.android.entity.KeyValue;
import cn.ever.cloud.android.persistence.SdkDatabase;
import cn.ever.cloud.android.persistence.table.DbKeyValue;
import cn.ever.cloud.android.repo.KeyValueRepository;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class KeyValueRepositoryImpl implements KeyValueRepository {
    public final SdkDatabase db;

    public KeyValueRepositoryImpl(SdkDatabase db) {
        Intrinsics.checkNotNullParameter(db, "db");
        this.db = db;
    }

    @Override // cn.ever.cloud.android.repo.KeyValueRepository
    public KeyValue getKeyValue(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        DbKeyValue dbKeyValueQuery = this.db.keyValueDao().query(key);
        if (dbKeyValueQuery != null) {
            return KeyValueRepositoryImplKt.toKeyValue(dbKeyValueQuery);
        }
        return null;
    }

    @Override // cn.ever.cloud.android.repo.KeyValueRepository
    public long upsertKeyValue(KeyValue kv) {
        Intrinsics.checkNotNullParameter(kv, "kv");
        return this.db.keyValueDao().upsert(KeyValueRepositoryImplKt.toDbKeyValue(kv));
    }
}
