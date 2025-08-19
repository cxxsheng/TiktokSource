package cn.ever.cloud.android.persistence.impl;

import cn.ever.cloud.android.entity.Album;
import cn.ever.cloud.android.persistence.SdkDatabase;
import cn.ever.cloud.android.persistence.dao.AlbumDao;
import cn.ever.cloud.android.persistence.table.DbAlbum;
import cn.ever.cloud.android.repo.AlbumRepository;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class AlbumRepositoryImpl implements AlbumRepository {
    public final SdkDatabase db;

    @Override // cn.ever.cloud.android.repo.AlbumRepository
    public List<Album> getAlbums() {
        List<DbAlbum> albums = this.db.albumDao().getAlbums();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(albums, 10));
        Iterator<T> it = albums.iterator();
        while (it.hasNext()) {
            arrayList.add(AlbumRepositoryImplKt.toAlbum((DbAlbum) it.next()));
        }
        return arrayList;
    }

    public AlbumRepositoryImpl(SdkDatabase db) {
        Intrinsics.checkNotNullParameter(db, "db");
        this.db = db;
    }

    @Override // cn.ever.cloud.android.repo.AlbumRepository
    public Album getAlbum(long j) {
        DbAlbum album = this.db.albumDao().getAlbum(j);
        if (album != null) {
            return AlbumRepositoryImplKt.toAlbum(album);
        }
        return null;
    }

    @Override // cn.ever.cloud.android.repo.AlbumRepository
    public void upsertAlbums(List<Album> albums) {
        Intrinsics.checkNotNullParameter(albums, "albums");
        AlbumDao albumDao = this.db.albumDao();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(albums, 10));
        Iterator<T> it = albums.iterator();
        while (it.hasNext()) {
            arrayList.add(AlbumRepositoryImplKt.toDbAlbum((Album) it.next()));
        }
        albumDao.upsertAlbums(arrayList);
    }

    @Override // cn.ever.cloud.android.repo.AlbumRepository
    public int updateAlbumCover(long j, long j2) {
        return this.db.albumDao().updateAlbumCover(j, j2);
    }
}
