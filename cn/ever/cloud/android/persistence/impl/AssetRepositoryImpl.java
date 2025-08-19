package cn.ever.cloud.android.persistence.impl;

import cn.ever.cloud.android.entity.AlbumAssetRelation;
import cn.ever.cloud.android.entity.AlbumChange;
import cn.ever.cloud.android.entity.CloudAsset;
import cn.ever.cloud.android.entity.LocalAsset;
import cn.ever.cloud.android.persistence.SdkDatabase;
import cn.ever.cloud.android.persistence.dao.AssetDao;
import cn.ever.cloud.android.persistence.table.DbAlbum;
import cn.ever.cloud.android.persistence.table.DbAlbumAssetRelation;
import cn.ever.cloud.android.persistence.table.DbCloudAsset;
import cn.ever.cloud.android.persistence.table.DbLocalAsset;
import cn.ever.cloud.android.repo.AssetRepository;
import cn.ever.cloud.android.services.AlbumChangeEventBus;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes6.dex */
public final class AssetRepositoryImpl implements AssetRepository {
    public final AlbumChangeEventBus albumChangeEventBus;
    public final SdkDatabase db;

    @Override // cn.ever.cloud.android.repo.AssetRepository
    public AlbumAssetRelation getAlbumAssetRelationByLinkId(long j) {
        return (AlbumAssetRelation) CollectionsKt___CollectionsKt.firstOrNull((List) getAlbumAssetRelationsByLinkId(CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(j))));
    }

    @Override // cn.ever.cloud.android.repo.AssetRepository
    public List<AlbumAssetRelation> getAlbumAssetRelationByAlbumId(long j) {
        List<DbAlbumAssetRelation> albumAssetRelation = this.db.assetDao().getAlbumAssetRelation(j);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(albumAssetRelation, 10));
        Iterator<T> it = albumAssetRelation.iterator();
        while (it.hasNext()) {
            arrayList.add(AssetRepositoryImplKt.toAlbumAssetRelation((DbAlbumAssetRelation) it.next()));
        }
        return arrayList;
    }

    @Override // cn.ever.cloud.android.repo.AssetRepository
    public void upsertCloudAssets(List<CloudAsset> cloudAssets) {
        Intrinsics.checkNotNullParameter(cloudAssets, "cloudAssets");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(cloudAssets, 10));
        Iterator<T> it = cloudAssets.iterator();
        while (it.hasNext()) {
            arrayList.add(AssetRepositoryImplKt.toDbCloudAsset((CloudAsset) it.next()));
        }
        this.db.assetDao().upsertCloudAsset(arrayList);
    }

    @Override // cn.ever.cloud.android.repo.AssetRepository
    public void upsertLocalAssets(List<LocalAsset> localAssets) {
        Intrinsics.checkNotNullParameter(localAssets, "localAssets");
        AssetDao assetDao = this.db.assetDao();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(localAssets, 10));
        Iterator<T> it = localAssets.iterator();
        while (it.hasNext()) {
            arrayList.add(AssetRepositoryImplKt.toDbLocalAsset((LocalAsset) it.next()));
        }
        assetDao.upsertLocalAsset(arrayList);
    }

    @Override // cn.ever.cloud.android.repo.AssetRepository
    public void deleteAlbumAssetRelations(List<AlbumAssetRelation> relations) {
        Intrinsics.checkNotNullParameter(relations, "relations");
        AssetDao assetDao = this.db.assetDao();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(relations, 10));
        Iterator<T> it = relations.iterator();
        while (it.hasNext()) {
            arrayList.add(AssetRepositoryImplKt.toDbAlbumAssetRelation((AlbumAssetRelation) it.next()));
        }
        assetDao.deleteAlbumAssetRelations(arrayList);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(relations, 10));
        Iterator<T> it2 = relations.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Long.valueOf(((AlbumAssetRelation) it2.next()).getAlbumId()));
        }
        if (!arrayList2.isEmpty()) {
            this.albumChangeEventBus.notifyAlbums(new AlbumChange(CollectionsKt__CollectionsKt.emptyList(), arrayList2));
        }
    }

    @Override // cn.ever.cloud.android.repo.AssetRepository
    public List<AlbumAssetRelation> getAlbumAssetRelationsByCloudId(List<Long> cloudIds) {
        Intrinsics.checkNotNullParameter(cloudIds, "cloudIds");
        List listChunked = CollectionsKt___CollectionsKt.chunked(cloudIds, 900);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listChunked, 10));
        Iterator it = listChunked.iterator();
        while (it.hasNext()) {
            arrayList.add(this.db.assetDao().getAlbumAssetRelationsByCloudIds((List) it.next()));
        }
        List listFlatten = CollectionsKt__IterablesKt.flatten(arrayList);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFlatten, 10));
        Iterator it2 = listFlatten.iterator();
        while (it2.hasNext()) {
            arrayList2.add(AssetRepositoryImplKt.toAlbumAssetRelation((DbAlbumAssetRelation) it2.next()));
        }
        return arrayList2;
    }

    @Override // cn.ever.cloud.android.repo.AssetRepository
    public List<AlbumAssetRelation> getAlbumAssetRelationsByLinkId(List<Long> linkIds) {
        Intrinsics.checkNotNullParameter(linkIds, "linkIds");
        List listChunked = CollectionsKt___CollectionsKt.chunked(linkIds, 900);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listChunked, 10));
        Iterator it = listChunked.iterator();
        while (it.hasNext()) {
            arrayList.add(this.db.assetDao().getAlbumAssetRelationsByLinkIds((List) it.next()));
        }
        List listFlatten = CollectionsKt__IterablesKt.flatten(arrayList);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFlatten, 10));
        Iterator it2 = listFlatten.iterator();
        while (it2.hasNext()) {
            arrayList2.add(AssetRepositoryImplKt.toAlbumAssetRelation((DbAlbumAssetRelation) it2.next()));
        }
        return arrayList2;
    }

    @Override // cn.ever.cloud.android.repo.AssetRepository
    public List<CloudAsset> getCloudAssets(List<Long> cloudIds) {
        Intrinsics.checkNotNullParameter(cloudIds, "cloudIds");
        List listChunked = CollectionsKt___CollectionsKt.chunked(cloudIds, 900);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listChunked, 10));
        Iterator it = listChunked.iterator();
        while (it.hasNext()) {
            arrayList.add(this.db.assetDao().getCloudAssets((List) it.next()));
        }
        List listFlatten = CollectionsKt__IterablesKt.flatten(arrayList);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFlatten, 10));
        Iterator it2 = listFlatten.iterator();
        while (it2.hasNext()) {
            arrayList2.add(AssetRepositoryImplKt.toCloudAsset((DbCloudAsset) it2.next()));
        }
        return arrayList2;
    }

    @Override // cn.ever.cloud.android.repo.AssetRepository
    public List<LocalAsset> getLocalAssets(List<Long> mediaIds) {
        Intrinsics.checkNotNullParameter(mediaIds, "mediaIds");
        List listChunked = CollectionsKt___CollectionsKt.chunked(mediaIds, 900);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listChunked, 10));
        Iterator it = listChunked.iterator();
        while (it.hasNext()) {
            arrayList.add(this.db.assetDao().getLocalAssets((List) it.next()));
        }
        List listFlatten = CollectionsKt__IterablesKt.flatten(arrayList);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFlatten, 10));
        Iterator it2 = listFlatten.iterator();
        while (it2.hasNext()) {
            arrayList2.add(AssetRepositoryImplKt.toLocalAsset((DbLocalAsset) it2.next()));
        }
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Iterable, java.lang.Object, java.util.List<cn.ever.cloud.android.entity.AlbumAssetRelation>] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.ArrayList] */
    @Override // cn.ever.cloud.android.repo.AssetRepository
    public void upsertAlbumAssetRelation(List<AlbumAssetRelation> relations) {
        AlbumAssetRelation albumAssetRelationAttachLocal;
        Intrinsics.checkNotNullParameter(relations, "relations");
        Sequence sequenceFlattenSequenceOfIterable = SequencesKt__SequencesKt.flattenSequenceOfIterable(SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.chunked(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(relations), AFLambdaS367S0000000_13.get$arr$(3)), 900), new ALambdaS897S0100000_13(this, 4)));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : sequenceFlattenSequenceOfIterable) {
            linkedHashMap.put(Long.valueOf(((DbAlbumAssetRelation) obj).getLinkId()), obj);
        }
        if (!linkedHashMap.isEmpty()) {
            relations = new ArrayList<>(CollectionsKt__IterablesKt.collectionSizeOrDefault(relations, 10));
            for (AlbumAssetRelation albumAssetRelation : relations) {
                DbAlbumAssetRelation dbAlbumAssetRelation = (DbAlbumAssetRelation) linkedHashMap.get(Long.valueOf(albumAssetRelation.getLinkId()));
                if (dbAlbumAssetRelation != null && (albumAssetRelationAttachLocal = albumAssetRelation.attachLocal(Long.valueOf(dbAlbumAssetRelation.getLocalId()))) != null) {
                    albumAssetRelation = albumAssetRelationAttachLocal;
                }
                relations.add(albumAssetRelation);
            }
        }
        AssetDao assetDao = this.db.assetDao();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(relations, 10));
        Iterator it = relations.iterator();
        while (it.hasNext()) {
            arrayList.add(AssetRepositoryImplKt.toDbAlbumAssetRelation((AlbumAssetRelation) it.next()));
        }
        assetDao.upsertAlbumAssetRelation(arrayList);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(relations, 10));
        Iterator it2 = relations.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Long.valueOf(((AlbumAssetRelation) it2.next()).getAlbumId()));
        }
        List listChunked = CollectionsKt___CollectionsKt.chunked(arrayList2, 900);
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listChunked, 10));
        Iterator it3 = listChunked.iterator();
        while (it3.hasNext()) {
            List<DbAlbum> albums = this.db.albumDao().getAlbums((List) it3.next());
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(albums, 10));
            Iterator it4 = albums.iterator();
            while (it4.hasNext()) {
                arrayList4.add(AlbumRepositoryImplKt.toAlbum((DbAlbum) it4.next()));
            }
            arrayList3.add(arrayList4);
        }
        List listFlatten = CollectionsKt__IterablesKt.flatten(arrayList3);
        if (!listFlatten.isEmpty()) {
            this.albumChangeEventBus.notifyAlbums(new AlbumChange(listFlatten, CollectionsKt__CollectionsKt.emptyList()));
        }
    }

    public AssetRepositoryImpl(SdkDatabase db, AlbumChangeEventBus albumChangeEventBus) {
        Intrinsics.checkNotNullParameter(db, "db");
        Intrinsics.checkNotNullParameter(albumChangeEventBus, "albumChangeEventBus");
        this.db = db;
        this.albumChangeEventBus = albumChangeEventBus;
    }

    @Override // cn.ever.cloud.android.repo.AssetRepository
    public List<AlbumAssetRelation> getAlbumAssetRelation(long j, long j2, long j3, long j4, int i) {
        List<DbAlbumAssetRelation> albumAssetRelations = this.db.assetDao().getAlbumAssetRelations(j, j2, j3, j4, i);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(albumAssetRelations, 10));
        Iterator<T> it = albumAssetRelations.iterator();
        while (it.hasNext()) {
            arrayList.add(AssetRepositoryImplKt.toAlbumAssetRelation((DbAlbumAssetRelation) it.next()));
        }
        return arrayList;
    }
}
