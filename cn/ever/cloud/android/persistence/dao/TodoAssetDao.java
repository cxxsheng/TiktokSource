package cn.ever.cloud.android.persistence.dao;

import cn.ever.cloud.android.persistence.table.DbToDelAsset;
import java.util.List;

/* loaded from: classes6.dex */
public interface TodoAssetDao {
    void delete(DbToDelAsset[] dbToDelAssetArr);

    List<DbToDelAsset> get();

    void insert(DbToDelAsset dbToDelAsset);
}
