package cn.ever.cloud.android.persistence.impl;

import cn.ever.cloud.android.entity.KeyValue;
import cn.ever.cloud.android.persistence.table.DbKeyValue;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class KeyValueRepositoryImplKt {
    public static final DbKeyValue toDbKeyValue(KeyValue toDbKeyValue) {
        Intrinsics.checkNotNullParameter(toDbKeyValue, "$this$toDbKeyValue");
        return new DbKeyValue(toDbKeyValue.getKey(), toDbKeyValue.getValue());
    }

    public static final KeyValue toKeyValue(DbKeyValue toKeyValue) {
        Intrinsics.checkNotNullParameter(toKeyValue, "$this$toKeyValue");
        return new KeyValue(toKeyValue.getKey(), toKeyValue.getValue());
    }
}
