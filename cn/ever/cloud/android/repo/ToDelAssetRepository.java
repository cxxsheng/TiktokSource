package cn.ever.cloud.android.repo;

import cn.ever.cloud.android.entity.ToDelAsset;
import java.util.List;

/* loaded from: classes6.dex */
public interface ToDelAssetRepository {
    List<ToDelAsset> batchGet();

    void delete(List<ToDelAsset> list);

    void insert(ToDelAsset toDelAsset);
}
