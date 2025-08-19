package cn.ever.cloud.android.persistence.impl;

import cn.ever.cloud.android.entity.ToDelAsset;
import cn.ever.cloud.android.persistence.SdkDatabase;
import cn.ever.cloud.android.persistence.dao.TodoAssetDao;
import cn.ever.cloud.android.persistence.table.DbToDelAsset;
import cn.ever.cloud.android.repo.ToDelAssetRepository;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ToDelAssetRepoImpl implements ToDelAssetRepository {
    public final SdkDatabase db;

    public final SdkDatabase getDb() {
        return this.db;
    }

    @Override // cn.ever.cloud.android.repo.ToDelAssetRepository
    public List<ToDelAsset> batchGet() {
        List<DbToDelAsset> list = this.db.todoAssetDao().get();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(ToDelAssetRepoImplKt.to((DbToDelAsset) it.next()));
        }
        return arrayList;
    }

    public ToDelAssetRepoImpl(SdkDatabase db) {
        Intrinsics.checkNotNullParameter(db, "db");
        this.db = db;
    }

    @Override // cn.ever.cloud.android.repo.ToDelAssetRepository
    public void insert(ToDelAsset asset) {
        Intrinsics.checkNotNullParameter(asset, "asset");
        this.db.todoAssetDao().insert(ToDelAssetRepoImplKt.toDb(asset));
    }

    @Override // cn.ever.cloud.android.repo.ToDelAssetRepository
    public void delete(List<ToDelAsset> toDelAssets) {
        Intrinsics.checkNotNullParameter(toDelAssets, "toDelAssets");
        TodoAssetDao todoAssetDao = this.db.todoAssetDao();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(toDelAssets, 10));
        Iterator<T> it = toDelAssets.iterator();
        while (it.hasNext()) {
            arrayList.add(ToDelAssetRepoImplKt.toDb((ToDelAsset) it.next()));
        }
        Object[] array = arrayList.toArray(new DbToDelAsset[0]);
        if (array != null) {
            todoAssetDao.delete((DbToDelAsset[]) array);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }
}
