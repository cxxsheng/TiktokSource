package cn.ever.cloud.android.repo;

import cn.ever.cloud.android.entity.KeyValue;

/* loaded from: classes6.dex */
public interface KeyValueRepository {
    KeyValue getKeyValue(String str);

    long upsertKeyValue(KeyValue keyValue);
}
